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
public final class sx6 extends aa9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public qx6 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final ux6 x;

    public sx6(ux6 ux6Var) {
        this.x = ux6Var;
        Context context = ux6Var.E;
        this.d = LayoutInflater.from(context);
        this.e = xwe.d(context, 2130968868);
        this.f = xwe.d(context, 2130968877);
        this.h = xwe.d(context, 2130968874);
        this.n = xwe.d(context, 2130968873);
        this.s = context.getResources().getInteger(2131361803);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override
    public final void A(xa9 xa9Var) {
        this.x.M.values().remove(xa9Var);
    }

    public final void D(int i, View view) {
        sw6 sw6Var = new sw6(i, view.getLayoutParams().height, view, (byte) 1);
        sw6Var.setAnimationListener(new me(this, (byte) 2));
        sw6Var.setDuration(this.s);
        sw6Var.setInterpolator(this.w);
        view.startAnimation(sw6Var);
    }

    public final Drawable E(gy6 gy6Var) {
        Uri uri = gy6Var.f;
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
        int i = gy6Var.n;
        if (i != 1) {
            if (i != 2) {
                if (gy6Var.e()) {
                    return this.n;
                }
                return this.e;
            }
            return this.h;
        }
        return this.f;
    }

    public final void F() {
        wx6 wx6Var;
        ux6 ux6Var = this.x;
        ArrayList arrayList = ux6Var.y;
        arrayList.clear();
        ArrayList arrayList2 = ux6Var.w;
        ArrayList arrayList3 = new ArrayList();
        fy6 fy6Var = ux6Var.r.a;
        iy6.b();
        for (gy6 gy6Var : DesugarCollections.unmodifiableList(fy6Var.b)) {
            ci4 b = ux6Var.r.b(gy6Var);
            if (b != null && (wx6Var = (wx6) b.b) != null && wx6Var.d) {
                arrayList3.add(gy6Var);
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
        ux6 ux6Var = this.x;
        ArrayList arrayList2 = ux6Var.x;
        Context context = ux6Var.E;
        ArrayList arrayList3 = ux6Var.w;
        this.r = new qx6(ux6Var.r, 1);
        ArrayList arrayList4 = ux6Var.s;
        boolean z = false;
        if (!arrayList4.isEmpty()) {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new qx6((gy6) obj, 3));
            }
        } else {
            arrayList.add(new qx6(ux6Var.r, 3));
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                gy6 gy6Var = (gy6) obj2;
                if (!arrayList4.contains(gy6Var)) {
                    if (!z2) {
                        ux6Var.r.getClass();
                        xx6 a = gy6.a();
                        if (a != null) {
                            str2 = a.j();
                        } else {
                            str2 = null;
                        }
                        if (TextUtils.isEmpty(str2)) {
                            str2 = context.getString(2131689664);
                        }
                        arrayList.add(new qx6(str2, 2));
                        z2 = true;
                    }
                    arrayList.add(new qx6(gy6Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                gy6 gy6Var2 = (gy6) obj3;
                gy6 gy6Var3 = ux6Var.r;
                if (gy6Var3 != gy6Var2) {
                    if (!z) {
                        gy6Var3.getClass();
                        xx6 a2 = gy6.a();
                        if (a2 != null) {
                            str = a2.k();
                        } else {
                            str = null;
                        }
                        if (TextUtils.isEmpty(str)) {
                            str = context.getString(2131689665);
                        }
                        arrayList.add(new qx6(str, 2));
                        z = true;
                    }
                    arrayList.add(new qx6(gy6Var2, 4));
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
        qx6 qx6Var;
        if (i == 0) {
            qx6Var = this.r;
        } else {
            qx6Var = (qx6) this.c.get(i - 1);
        }
        return qx6Var.b;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        qx6 qx6Var;
        qx6 qx6Var2;
        boolean z;
        boolean z2;
        float f;
        float f2;
        ci4 b;
        wx6 wx6Var;
        float f3;
        ArrayList arrayList = this.c;
        if (i == 0) {
            qx6Var = this.r;
        } else {
            qx6Var = (qx6) arrayList.get(i - 1);
        }
        byte b2 = qx6Var.b;
        boolean z3 = true;
        if (i == 0) {
            qx6Var2 = this.r;
        } else {
            qx6Var2 = (qx6) arrayList.get(i - 1);
        }
        ux6 ux6Var = this.x;
        int i2 = 0;
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 == 4) {
                        nx6 nx6Var = (nx6) xa9Var;
                        View view = nx6Var.v;
                        gy6 gy6Var = (gy6) qx6Var2.a;
                        nx6Var.A = gy6Var;
                        ImageView imageView = nx6Var.w;
                        imageView.setVisibility(0);
                        nx6Var.x.setVisibility(4);
                        sx6 sx6Var = nx6Var.B;
                        List unmodifiableList = DesugarCollections.unmodifiableList(sx6Var.x.r.v);
                        if (unmodifiableList.size() == 1 && unmodifiableList.get(0) == gy6Var) {
                            f3 = nx6Var.z;
                        } else {
                            f3 = 1.0f;
                        }
                        view.setAlpha(f3);
                        view.setOnClickListener(new g6(nx6Var, (byte) 11));
                        imageView.setImageDrawable(sx6Var.E(gy6Var));
                        nx6Var.y.setText(gy6Var.d);
                        return;
                    }
                    okb.c();
                    return;
                }
                ux6Var.M.put(((gy6) qx6Var2.a).c, (mx6) xa9Var);
                rx6 rx6Var = (rx6) xa9Var;
                float f4 = rx6Var.F;
                g6 g6Var = rx6Var.H;
                ImageView imageView2 = rx6Var.A;
                View view2 = rx6Var.z;
                CheckBox checkBox = rx6Var.E;
                gy6 gy6Var2 = (gy6) qx6Var2.a;
                sx6 sx6Var2 = rx6Var.I;
                ux6 ux6Var2 = sx6Var2.x;
                if (gy6Var2 == ux6Var2.r && DesugarCollections.unmodifiableList(gy6Var2.v).size() > 0) {
                    Iterator it = DesugarCollections.unmodifiableList(gy6Var2.v).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        gy6 gy6Var3 = (gy6) it.next();
                        if (!ux6Var2.w.contains(gy6Var3)) {
                            gy6Var2 = gy6Var3;
                            break;
                        }
                    }
                }
                rx6Var.t(gy6Var2);
                imageView2.setImageDrawable(sx6Var2.E(gy6Var2));
                rx6Var.C.setText(gy6Var2.d);
                checkBox.setVisibility(0);
                boolean v = rx6Var.v(gy6Var2);
                if (ux6Var2.y.contains(gy6Var2) || ((rx6Var.v(gy6Var2) && DesugarCollections.unmodifiableList(ux6Var2.r.v).size() < 2) || (rx6Var.v(gy6Var2) && ((b = ux6Var2.r.b(gy6Var2)) == null || ((wx6Var = (wx6) b.b) != null && !wx6Var.c))))) {
                    z = false;
                } else {
                    z = true;
                }
                checkBox.setChecked(v);
                rx6Var.B.setVisibility(4);
                imageView2.setVisibility(0);
                view2.setEnabled(z);
                checkBox.setEnabled(z);
                ImageButton imageButton = rx6Var.w;
                if (!z && !v) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                imageButton.setEnabled(z2);
                MediaRouteVolumeSlider mediaRouteVolumeSlider = rx6Var.x;
                if (!z && !v) {
                    z3 = false;
                }
                mediaRouteVolumeSlider.setEnabled(z3);
                view2.setOnClickListener(g6Var);
                checkBox.setOnClickListener(g6Var);
                RelativeLayout relativeLayout = rx6Var.D;
                if (v && !rx6Var.v.e()) {
                    i2 = rx6Var.G;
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
            ((px6) xa9Var).v.setText(qx6Var2.a.toString());
            return;
        }
        ux6Var.M.put(((gy6) qx6Var2.a).c, (mx6) xa9Var);
        ox6 ox6Var = (ox6) xa9Var;
        View view3 = ox6Var.a;
        ux6 ux6Var3 = ox6Var.B.x;
        if (ux6Var3.j0 && DesugarCollections.unmodifiableList(ux6Var3.r.v).size() > 1) {
            i2 = ox6Var.A;
        }
        ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
        layoutParams2.height = i2;
        view3.setLayoutParams(layoutParams2);
        gy6 gy6Var4 = (gy6) qx6Var2.a;
        ox6Var.t(gy6Var4);
        ox6Var.z.setText(gy6Var4.d);
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return new nx6(this, layoutInflater.inflate(2131492923, viewGroup, false));
                    }
                    okb.c();
                    return null;
                }
                return new rx6(this, layoutInflater.inflate(2131492927, viewGroup, false));
            }
            return new px6(layoutInflater.inflate(2131492925, viewGroup, false));
        }
        return new ox6(this, layoutInflater.inflate(2131492924, viewGroup, false));
    }
}
