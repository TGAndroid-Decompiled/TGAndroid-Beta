package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.mediarouter.app.MediaRouteVolumeSlider;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
public final class ay6 extends xa9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public yx6 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final cy6 x;

    public ay6(cy6 cy6Var) {
        this.x = cy6Var;
        Context context = cy6Var.E;
        this.d = LayoutInflater.from(context);
        this.e = hye.d(context, 2130968868);
        this.f = hye.d(context, 2130968877);
        this.h = hye.d(context, 2130968874);
        this.n = hye.d(context, 2130968873);
        this.s = context.getResources().getInteger(2131361803);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override
    public final void A(ub9 ub9Var) {
        this.x.M.values().remove(ub9Var);
    }

    public final void D(int i, View view) {
        ax6 ax6Var = new ax6(i, view.getLayoutParams().height, view, (byte) 1);
        ax6Var.setAnimationListener(new md(this, (byte) 2));
        ax6Var.setDuration(this.s);
        ax6Var.setInterpolator(this.w);
        view.startAnimation(ax6Var);
    }

    public final Drawable E(oy6 oy6Var) {
        Uri uri = oy6Var.f;
        if (uri != null) {
            try {
                Drawable createFromStream = Drawable.createFromStream(this.x.E.getContentResolver().openInputStream(uri), null);
                if (createFromStream != null) {
                    return createFromStream;
                }
            } catch (IOException e) {
                Log.w("MediaRouteCtrlDialog", "Failed to load " + uri, e);
            }
        }
        int i = oy6Var.n;
        if (i != 1) {
            if (i != 2) {
                if (oy6Var.e()) {
                    return this.n;
                }
                return this.e;
            }
            return this.h;
        }
        return this.f;
    }

    public final void F() {
        ey6 ey6Var;
        cy6 cy6Var = this.x;
        ArrayList arrayList = cy6Var.y;
        arrayList.clear();
        ArrayList arrayList2 = cy6Var.w;
        ArrayList arrayList3 = new ArrayList();
        ny6 ny6Var = cy6Var.r.a;
        qy6.b();
        for (oy6 oy6Var : DesugarCollections.unmodifiableList(ny6Var.b)) {
            zh4 b = cy6Var.r.b(oy6Var);
            if (b != null && (ey6Var = (ey6) b.b) != null && ey6Var.d) {
                arrayList3.add(oy6Var);
            }
        }
        HashSet hashSet = new HashSet(arrayList2);
        hashSet.removeAll(arrayList3);
        arrayList.addAll(hashSet);
        f();
    }

    public final void G() {
        String str;
        String str2;
        ArrayList arrayList = this.c;
        arrayList.clear();
        cy6 cy6Var = this.x;
        ArrayList arrayList2 = cy6Var.x;
        Context context = cy6Var.E;
        ArrayList arrayList3 = cy6Var.w;
        this.r = new yx6(cy6Var.r, 1);
        ArrayList arrayList4 = cy6Var.s;
        boolean z = false;
        if (!arrayList4.isEmpty()) {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new yx6((oy6) obj, 3));
            }
        } else {
            arrayList.add(new yx6(cy6Var.r, 3));
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                oy6 oy6Var = (oy6) obj2;
                if (!arrayList4.contains(oy6Var)) {
                    if (!z2) {
                        cy6Var.r.getClass();
                        fy6 a = oy6.a();
                        if (a != null) {
                            str2 = a.j();
                        } else {
                            str2 = null;
                        }
                        if (TextUtils.isEmpty(str2)) {
                            str2 = context.getString(2131689664);
                        }
                        arrayList.add(new yx6(str2, 2));
                        z2 = true;
                    }
                    arrayList.add(new yx6(oy6Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                oy6 oy6Var2 = (oy6) obj3;
                oy6 oy6Var3 = cy6Var.r;
                if (oy6Var3 != oy6Var2) {
                    if (!z) {
                        oy6Var3.getClass();
                        fy6 a2 = oy6.a();
                        if (a2 != null) {
                            str = a2.k();
                        } else {
                            str = null;
                        }
                        if (TextUtils.isEmpty(str)) {
                            str = context.getString(2131689665);
                        }
                        arrayList.add(new yx6(str, 2));
                        z = true;
                    }
                    arrayList.add(new yx6(oy6Var2, 4));
                }
            }
        }
        F();
    }

    @Override
    public final int b() {
        return this.c.size() + 1;
    }

    @Override
    public final int d(int i) {
        yx6 yx6Var;
        if (i == 0) {
            yx6Var = this.r;
        } else {
            yx6Var = (yx6) this.c.get(i - 1);
        }
        return yx6Var.b;
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        yx6 yx6Var;
        yx6 yx6Var2;
        boolean z;
        boolean z2;
        float f;
        float f2;
        zh4 b;
        ey6 ey6Var;
        float f3;
        ArrayList arrayList = this.c;
        if (i == 0) {
            yx6Var = this.r;
        } else {
            yx6Var = (yx6) arrayList.get(i - 1);
        }
        byte b2 = yx6Var.b;
        boolean z3 = true;
        if (i == 0) {
            yx6Var2 = this.r;
        } else {
            yx6Var2 = (yx6) arrayList.get(i - 1);
        }
        cy6 cy6Var = this.x;
        int i2 = 0;
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 == 4) {
                        vx6 vx6Var = (vx6) ub9Var;
                        View view = vx6Var.v;
                        oy6 oy6Var = (oy6) yx6Var2.a;
                        vx6Var.A = oy6Var;
                        ImageView imageView = vx6Var.w;
                        imageView.setVisibility(0);
                        vx6Var.x.setVisibility(4);
                        ay6 ay6Var = vx6Var.B;
                        List unmodifiableList = DesugarCollections.unmodifiableList(ay6Var.x.r.v);
                        if (unmodifiableList.size() == 1 && unmodifiableList.get(0) == oy6Var) {
                            f3 = vx6Var.z;
                        } else {
                            f3 = 1.0f;
                        }
                        view.setAlpha(f3);
                        view.setOnClickListener(new g6(vx6Var, (byte) 11));
                        imageView.setImageDrawable(ay6Var.E(oy6Var));
                        vx6Var.y.setText(oy6Var.d);
                        return;
                    }
                    llb.c();
                    return;
                }
                cy6Var.M.put(((oy6) yx6Var2.a).c, (ux6) ub9Var);
                zx6 zx6Var = (zx6) ub9Var;
                float f4 = zx6Var.F;
                g6 g6Var = zx6Var.H;
                ImageView imageView2 = zx6Var.A;
                View view2 = zx6Var.z;
                CheckBox checkBox = zx6Var.E;
                oy6 oy6Var2 = (oy6) yx6Var2.a;
                ay6 ay6Var2 = zx6Var.I;
                cy6 cy6Var2 = ay6Var2.x;
                if (oy6Var2 == cy6Var2.r && DesugarCollections.unmodifiableList(oy6Var2.v).size() > 0) {
                    Iterator it = DesugarCollections.unmodifiableList(oy6Var2.v).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        oy6 oy6Var3 = (oy6) it.next();
                        if (!cy6Var2.w.contains(oy6Var3)) {
                            oy6Var2 = oy6Var3;
                            break;
                        }
                    }
                }
                zx6Var.t(oy6Var2);
                imageView2.setImageDrawable(ay6Var2.E(oy6Var2));
                zx6Var.C.setText(oy6Var2.d);
                checkBox.setVisibility(0);
                boolean v = zx6Var.v(oy6Var2);
                if (cy6Var2.y.contains(oy6Var2) || ((zx6Var.v(oy6Var2) && DesugarCollections.unmodifiableList(cy6Var2.r.v).size() < 2) || (zx6Var.v(oy6Var2) && ((b = cy6Var2.r.b(oy6Var2)) == null || ((ey6Var = (ey6) b.b) != null && !ey6Var.c))))) {
                    z = false;
                } else {
                    z = true;
                }
                checkBox.setChecked(v);
                zx6Var.B.setVisibility(4);
                imageView2.setVisibility(0);
                view2.setEnabled(z);
                checkBox.setEnabled(z);
                ImageButton imageButton = zx6Var.w;
                if (!z && !v) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                imageButton.setEnabled(z2);
                MediaRouteVolumeSlider mediaRouteVolumeSlider = zx6Var.x;
                if (!z && !v) {
                    z3 = false;
                }
                mediaRouteVolumeSlider.setEnabled(z3);
                view2.setOnClickListener(g6Var);
                checkBox.setOnClickListener(g6Var);
                RelativeLayout relativeLayout = zx6Var.D;
                if (v && !zx6Var.v.e()) {
                    i2 = zx6Var.G;
                }
                ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
                layoutParams.height = i2;
                relativeLayout.setLayoutParams(layoutParams);
                if (!z && !v) {
                    f = f4;
                } else {
                    f = 1.0f;
                }
                view2.setAlpha(f);
                if (!z && v) {
                    f2 = f4;
                } else {
                    f2 = 1.0f;
                }
                checkBox.setAlpha(f2);
                return;
            }
            ((xx6) ub9Var).v.setText(yx6Var2.a.toString());
            return;
        }
        cy6Var.M.put(((oy6) yx6Var2.a).c, (ux6) ub9Var);
        wx6 wx6Var = (wx6) ub9Var;
        View view3 = wx6Var.a;
        cy6 cy6Var3 = wx6Var.B.x;
        if (cy6Var3.j0 && DesugarCollections.unmodifiableList(cy6Var3.r.v).size() > 1) {
            i2 = wx6Var.A;
        }
        ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
        layoutParams2.height = i2;
        view3.setLayoutParams(layoutParams2);
        oy6 oy6Var4 = (oy6) yx6Var2.a;
        wx6Var.t(oy6Var4);
        wx6Var.z.setText(oy6Var4.d);
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return new vx6(this, layoutInflater.inflate(2131492923, viewGroup, false));
                    }
                    llb.c();
                    return null;
                }
                return new zx6(this, layoutInflater.inflate(2131492927, viewGroup, false));
            }
            return new xx6(layoutInflater.inflate(2131492925, viewGroup, false));
        }
        return new wx6(this, layoutInflater.inflate(2131492924, viewGroup, false));
    }
}
