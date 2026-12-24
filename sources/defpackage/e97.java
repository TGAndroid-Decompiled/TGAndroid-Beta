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
public final class e97 extends zo9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public c97 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final g97 x;

    public e97(g97 g97Var) {
        this.x = g97Var;
        Context context = g97Var.H;
        this.d = LayoutInflater.from(context);
        this.e = aif.d(context, 2130968868);
        this.f = aif.d(context, 2130968877);
        this.h = aif.d(context, 2130968874);
        this.n = aif.d(context, 2130968873);
        this.s = context.getResources().getInteger(2131361803);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override
    public final void A(vp9 vp9Var) {
        this.x.P.values().remove(vp9Var);
    }

    public final void D(int i, View view) {
        e87 e87Var = new e87(i, view.getLayoutParams().height, view, (byte) 1);
        e87Var.setAnimationListener(new jf(this, (byte) 2));
        e87Var.setDuration(this.s);
        e87Var.setInterpolator(this.w);
        view.startAnimation(e87Var);
    }

    public final Drawable E(t97 t97Var) {
        Uri uri = t97Var.f;
        if (uri != null) {
            try {
                Drawable createFromStream = Drawable.createFromStream(this.x.H.getContentResolver().openInputStream(uri), null);
                if (createFromStream != null) {
                    return createFromStream;
                }
            } catch (IOException e) {
                Log.w("MediaRouteCtrlDialog", "Failed to load " + uri, e);
            }
        }
        int i = t97Var.n;
        if (i != 1) {
            if (i != 2) {
                if (t97Var.e()) {
                    return this.n;
                }
                return this.e;
            }
            return this.h;
        }
        return this.f;
    }

    public final void F() {
        i97 i97Var;
        g97 g97Var = this.x;
        ArrayList arrayList = g97Var.y;
        arrayList.clear();
        ArrayList arrayList2 = g97Var.w;
        ArrayList arrayList3 = new ArrayList();
        s97 s97Var = g97Var.r.a;
        v97.b();
        for (t97 t97Var : DesugarCollections.unmodifiableList(s97Var.b)) {
            ei3 b = g97Var.r.b(t97Var);
            if (b != null && (i97Var = (i97) b.a) != null && i97Var.d) {
                arrayList3.add(t97Var);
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
        g97 g97Var = this.x;
        ArrayList arrayList2 = g97Var.x;
        Context context = g97Var.H;
        ArrayList arrayList3 = g97Var.w;
        this.r = new c97(g97Var.r, 1);
        ArrayList arrayList4 = g97Var.s;
        boolean z = false;
        if (!arrayList4.isEmpty()) {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new c97((t97) obj, 3));
            }
        } else {
            arrayList.add(new c97(g97Var.r, 3));
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                t97 t97Var = (t97) obj2;
                if (!arrayList4.contains(t97Var)) {
                    if (!z2) {
                        g97Var.r.getClass();
                        j97 a = t97.a();
                        if (a != null) {
                            str2 = a.j();
                        } else {
                            str2 = null;
                        }
                        if (TextUtils.isEmpty(str2)) {
                            str2 = context.getString(2131689664);
                        }
                        arrayList.add(new c97(str2, 2));
                        z2 = true;
                    }
                    arrayList.add(new c97(t97Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                t97 t97Var2 = (t97) obj3;
                t97 t97Var3 = g97Var.r;
                if (t97Var3 != t97Var2) {
                    if (!z) {
                        t97Var3.getClass();
                        j97 a2 = t97.a();
                        if (a2 != null) {
                            str = a2.k();
                        } else {
                            str = null;
                        }
                        if (TextUtils.isEmpty(str)) {
                            str = context.getString(2131689665);
                        }
                        arrayList.add(new c97(str, 2));
                        z = true;
                    }
                    arrayList.add(new c97(t97Var2, 4));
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
        c97 c97Var;
        if (i == 0) {
            c97Var = this.r;
        } else {
            c97Var = (c97) this.c.get(i - 1);
        }
        return c97Var.b;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        c97 c97Var;
        c97 c97Var2;
        boolean z;
        boolean z2;
        float f;
        float f2;
        ei3 b;
        i97 i97Var;
        float f3;
        ArrayList arrayList = this.c;
        if (i == 0) {
            c97Var = this.r;
        } else {
            c97Var = (c97) arrayList.get(i - 1);
        }
        byte b2 = c97Var.b;
        boolean z3 = true;
        if (i == 0) {
            c97Var2 = this.r;
        } else {
            c97Var2 = (c97) arrayList.get(i - 1);
        }
        g97 g97Var = this.x;
        int i2 = 0;
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 == 4) {
                        z87 z87Var = (z87) vp9Var;
                        View view = z87Var.v;
                        t97 t97Var = (t97) c97Var2.a;
                        z87Var.A = t97Var;
                        ImageView imageView = z87Var.w;
                        imageView.setVisibility(0);
                        z87Var.x.setVisibility(4);
                        e97 e97Var = z87Var.B;
                        List unmodifiableList = DesugarCollections.unmodifiableList(e97Var.x.r.v);
                        if (unmodifiableList.size() == 1 && unmodifiableList.get(0) == t97Var) {
                            f3 = z87Var.z;
                        } else {
                            f3 = 1.0f;
                        }
                        view.setAlpha(f3);
                        view.setOnClickListener(new h6(z87Var, (byte) 11));
                        imageView.setImageDrawable(e97Var.E(t97Var));
                        z87Var.y.setText(t97Var.d);
                        return;
                    }
                    w5c.e();
                    return;
                }
                g97Var.P.put(((t97) c97Var2.a).c, (y87) vp9Var);
                d97 d97Var = (d97) vp9Var;
                float f4 = d97Var.F;
                h6 h6Var = d97Var.H;
                ImageView imageView2 = d97Var.A;
                View view2 = d97Var.z;
                CheckBox checkBox = d97Var.E;
                t97 t97Var2 = (t97) c97Var2.a;
                e97 e97Var2 = d97Var.I;
                g97 g97Var2 = e97Var2.x;
                if (t97Var2 == g97Var2.r && DesugarCollections.unmodifiableList(t97Var2.v).size() > 0) {
                    Iterator it = DesugarCollections.unmodifiableList(t97Var2.v).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        t97 t97Var3 = (t97) it.next();
                        if (!g97Var2.w.contains(t97Var3)) {
                            t97Var2 = t97Var3;
                            break;
                        }
                    }
                }
                d97Var.t(t97Var2);
                imageView2.setImageDrawable(e97Var2.E(t97Var2));
                d97Var.C.setText(t97Var2.d);
                checkBox.setVisibility(0);
                boolean v = d97Var.v(t97Var2);
                if (g97Var2.y.contains(t97Var2) || ((d97Var.v(t97Var2) && DesugarCollections.unmodifiableList(g97Var2.r.v).size() < 2) || (d97Var.v(t97Var2) && ((b = g97Var2.r.b(t97Var2)) == null || ((i97Var = (i97) b.a) != null && !i97Var.c))))) {
                    z = false;
                } else {
                    z = true;
                }
                checkBox.setChecked(v);
                d97Var.B.setVisibility(4);
                imageView2.setVisibility(0);
                view2.setEnabled(z);
                checkBox.setEnabled(z);
                ImageButton imageButton = d97Var.w;
                if (!z && !v) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                imageButton.setEnabled(z2);
                MediaRouteVolumeSlider mediaRouteVolumeSlider = d97Var.x;
                if (!z && !v) {
                    z3 = false;
                }
                mediaRouteVolumeSlider.setEnabled(z3);
                view2.setOnClickListener(h6Var);
                checkBox.setOnClickListener(h6Var);
                RelativeLayout relativeLayout = d97Var.D;
                if (v && !d97Var.v.e()) {
                    i2 = d97Var.G;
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
            ((b97) vp9Var).v.setText(c97Var2.a.toString());
            return;
        }
        g97Var.P.put(((t97) c97Var2.a).c, (y87) vp9Var);
        a97 a97Var = (a97) vp9Var;
        View view3 = a97Var.a;
        g97 g97Var3 = a97Var.B.x;
        if (g97Var3.m0 && DesugarCollections.unmodifiableList(g97Var3.r.v).size() > 1) {
            i2 = a97Var.A;
        }
        ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
        layoutParams2.height = i2;
        view3.setLayoutParams(layoutParams2);
        t97 t97Var4 = (t97) c97Var2.a;
        a97Var.t(t97Var4);
        a97Var.z.setText(t97Var4.d);
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return new z87(this, layoutInflater.inflate(2131492923, viewGroup, false));
                    }
                    w5c.e();
                    return null;
                }
                return new d97(this, layoutInflater.inflate(2131492927, viewGroup, false));
            }
            return new b97(layoutInflater.inflate(2131492925, viewGroup, false));
        }
        return new a97(this, layoutInflater.inflate(2131492924, viewGroup, false));
    }
}
