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
public final class c07 extends yd9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public a07 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final e07 x;

    public c07(e07 e07Var) {
        this.x = e07Var;
        Context context = e07Var.E;
        this.d = LayoutInflater.from(context);
        this.e = z1f.d(context, 2130968868);
        this.f = z1f.d(context, 2130968877);
        this.h = z1f.d(context, 2130968874);
        this.n = z1f.d(context, 2130968873);
        this.s = context.getResources().getInteger(2131361803);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override
    public final void A(ue9 ue9Var) {
        this.x.M.values().remove(ue9Var);
    }

    public final void D(int i, View view) {
        cz6 cz6Var = new cz6(i, view.getLayoutParams().height, view, (byte) 1);
        cz6Var.setAnimationListener(new ud(this, (byte) 2));
        cz6Var.setDuration(this.s);
        cz6Var.setInterpolator(this.w);
        view.startAnimation(cz6Var);
    }

    public final Drawable E(r07 r07Var) {
        Uri uri = r07Var.f;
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
        int i = r07Var.n;
        if (i != 1) {
            if (i != 2) {
                if (r07Var.e()) {
                    return this.n;
                }
                return this.e;
            }
            return this.h;
        }
        return this.f;
    }

    public final void F() {
        g07 g07Var;
        e07 e07Var = this.x;
        ArrayList arrayList = e07Var.y;
        arrayList.clear();
        ArrayList arrayList2 = e07Var.w;
        ArrayList arrayList3 = new ArrayList();
        q07 q07Var = e07Var.r.a;
        t07.b();
        for (r07 r07Var : DesugarCollections.unmodifiableList(q07Var.b)) {
            or3 b = e07Var.r.b(r07Var);
            if (b != null && (g07Var = (g07) b.a) != null && g07Var.d) {
                arrayList3.add(r07Var);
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
        e07 e07Var = this.x;
        ArrayList arrayList2 = e07Var.x;
        Context context = e07Var.E;
        ArrayList arrayList3 = e07Var.w;
        this.r = new a07(e07Var.r, 1);
        ArrayList arrayList4 = e07Var.s;
        boolean z = false;
        if (!arrayList4.isEmpty()) {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new a07((r07) obj, 3));
            }
        } else {
            arrayList.add(new a07(e07Var.r, 3));
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                r07 r07Var = (r07) obj2;
                if (!arrayList4.contains(r07Var)) {
                    if (!z2) {
                        e07Var.r.getClass();
                        h07 a = r07.a();
                        if (a != null) {
                            str2 = a.j();
                        } else {
                            str2 = null;
                        }
                        if (TextUtils.isEmpty(str2)) {
                            str2 = context.getString(2131689664);
                        }
                        arrayList.add(new a07(str2, 2));
                        z2 = true;
                    }
                    arrayList.add(new a07(r07Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                r07 r07Var2 = (r07) obj3;
                r07 r07Var3 = e07Var.r;
                if (r07Var3 != r07Var2) {
                    if (!z) {
                        r07Var3.getClass();
                        h07 a2 = r07.a();
                        if (a2 != null) {
                            str = a2.k();
                        } else {
                            str = null;
                        }
                        if (TextUtils.isEmpty(str)) {
                            str = context.getString(2131689665);
                        }
                        arrayList.add(new a07(str, 2));
                        z = true;
                    }
                    arrayList.add(new a07(r07Var2, 4));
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
        a07 a07Var;
        if (i == 0) {
            a07Var = this.r;
        } else {
            a07Var = (a07) this.c.get(i - 1);
        }
        return a07Var.b;
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        a07 a07Var;
        a07 a07Var2;
        boolean z;
        boolean z2;
        float f;
        float f2;
        or3 b;
        g07 g07Var;
        float f3;
        ArrayList arrayList = this.c;
        if (i == 0) {
            a07Var = this.r;
        } else {
            a07Var = (a07) arrayList.get(i - 1);
        }
        byte b2 = a07Var.b;
        boolean z3 = true;
        if (i == 0) {
            a07Var2 = this.r;
        } else {
            a07Var2 = (a07) arrayList.get(i - 1);
        }
        e07 e07Var = this.x;
        int i2 = 0;
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 == 4) {
                        xz6 xz6Var = (xz6) ue9Var;
                        View view = xz6Var.v;
                        r07 r07Var = (r07) a07Var2.a;
                        xz6Var.A = r07Var;
                        ImageView imageView = xz6Var.w;
                        imageView.setVisibility(0);
                        xz6Var.x.setVisibility(4);
                        c07 c07Var = xz6Var.B;
                        List unmodifiableList = DesugarCollections.unmodifiableList(c07Var.x.r.v);
                        if (unmodifiableList.size() == 1 && unmodifiableList.get(0) == r07Var) {
                            f3 = xz6Var.z;
                        } else {
                            f3 = 1.0f;
                        }
                        view.setAlpha(f3);
                        view.setOnClickListener(new g6(xz6Var, (byte) 11));
                        imageView.setImageDrawable(c07Var.E(r07Var));
                        xz6Var.y.setText(r07Var.d);
                        return;
                    }
                    xob.b();
                    return;
                }
                e07Var.M.put(((r07) a07Var2.a).c, (wz6) ue9Var);
                b07 b07Var = (b07) ue9Var;
                float f4 = b07Var.F;
                g6 g6Var = b07Var.H;
                ImageView imageView2 = b07Var.A;
                View view2 = b07Var.z;
                CheckBox checkBox = b07Var.E;
                r07 r07Var2 = (r07) a07Var2.a;
                c07 c07Var2 = b07Var.I;
                e07 e07Var2 = c07Var2.x;
                if (r07Var2 == e07Var2.r && DesugarCollections.unmodifiableList(r07Var2.v).size() > 0) {
                    Iterator it = DesugarCollections.unmodifiableList(r07Var2.v).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        r07 r07Var3 = (r07) it.next();
                        if (!e07Var2.w.contains(r07Var3)) {
                            r07Var2 = r07Var3;
                            break;
                        }
                    }
                }
                b07Var.t(r07Var2);
                imageView2.setImageDrawable(c07Var2.E(r07Var2));
                b07Var.C.setText(r07Var2.d);
                checkBox.setVisibility(0);
                boolean v = b07Var.v(r07Var2);
                if (e07Var2.y.contains(r07Var2) || ((b07Var.v(r07Var2) && DesugarCollections.unmodifiableList(e07Var2.r.v).size() < 2) || (b07Var.v(r07Var2) && ((b = e07Var2.r.b(r07Var2)) == null || ((g07Var = (g07) b.a) != null && !g07Var.c))))) {
                    z = false;
                } else {
                    z = true;
                }
                checkBox.setChecked(v);
                b07Var.B.setVisibility(4);
                imageView2.setVisibility(0);
                view2.setEnabled(z);
                checkBox.setEnabled(z);
                ImageButton imageButton = b07Var.w;
                if (!z && !v) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                imageButton.setEnabled(z2);
                MediaRouteVolumeSlider mediaRouteVolumeSlider = b07Var.x;
                if (!z && !v) {
                    z3 = false;
                }
                mediaRouteVolumeSlider.setEnabled(z3);
                view2.setOnClickListener(g6Var);
                checkBox.setOnClickListener(g6Var);
                RelativeLayout relativeLayout = b07Var.D;
                if (v && !b07Var.v.e()) {
                    i2 = b07Var.G;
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
            ((zz6) ue9Var).v.setText(a07Var2.a.toString());
            return;
        }
        e07Var.M.put(((r07) a07Var2.a).c, (wz6) ue9Var);
        yz6 yz6Var = (yz6) ue9Var;
        View view3 = yz6Var.a;
        e07 e07Var3 = yz6Var.B.x;
        if (e07Var3.j0 && DesugarCollections.unmodifiableList(e07Var3.r.v).size() > 1) {
            i2 = yz6Var.A;
        }
        ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
        layoutParams2.height = i2;
        view3.setLayoutParams(layoutParams2);
        r07 r07Var4 = (r07) a07Var2.a;
        yz6Var.t(r07Var4);
        yz6Var.z.setText(r07Var4.d);
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return new xz6(this, layoutInflater.inflate(2131492923, viewGroup, false));
                    }
                    xob.b();
                    return null;
                }
                return new b07(this, layoutInflater.inflate(2131492927, viewGroup, false));
            }
            return new zz6(layoutInflater.inflate(2131492925, viewGroup, false));
        }
        return new yz6(this, layoutInflater.inflate(2131492924, viewGroup, false));
    }
}
