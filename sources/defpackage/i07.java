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
public final class i07 extends ie9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public g07 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final k07 x;

    public i07(k07 k07Var) {
        this.x = k07Var;
        Context context = k07Var.E;
        this.d = LayoutInflater.from(context);
        this.e = d2f.d(context, 2130968868);
        this.f = d2f.d(context, 2130968877);
        this.h = d2f.d(context, 2130968874);
        this.n = d2f.d(context, 2130968873);
        this.s = context.getResources().getInteger(2131361803);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override
    public final void A(ef9 ef9Var) {
        this.x.M.values().remove(ef9Var);
    }

    public final void D(int i, View view) {
        iz6 iz6Var = new iz6(i, view.getLayoutParams().height, view, (byte) 1);
        iz6Var.setAnimationListener(new ae(this, (byte) 2));
        iz6Var.setDuration(this.s);
        iz6Var.setInterpolator(this.w);
        view.startAnimation(iz6Var);
    }

    public final Drawable E(x07 x07Var) {
        Uri uri = x07Var.f;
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
        int i = x07Var.n;
        if (i != 1) {
            if (i != 2) {
                if (x07Var.e()) {
                    return this.n;
                }
                return this.e;
            }
            return this.h;
        }
        return this.f;
    }

    public final void F() {
        m07 m07Var;
        k07 k07Var = this.x;
        ArrayList arrayList = k07Var.y;
        arrayList.clear();
        ArrayList arrayList2 = k07Var.w;
        ArrayList arrayList3 = new ArrayList();
        w07 w07Var = k07Var.r.a;
        z07.b();
        for (x07 x07Var : DesugarCollections.unmodifiableList(w07Var.b)) {
            ad3 b = k07Var.r.b(x07Var);
            if (b != null && (m07Var = (m07) b.b) != null && m07Var.d) {
                arrayList3.add(x07Var);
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
        k07 k07Var = this.x;
        ArrayList arrayList2 = k07Var.x;
        Context context = k07Var.E;
        ArrayList arrayList3 = k07Var.w;
        this.r = new g07(k07Var.r, 1);
        ArrayList arrayList4 = k07Var.s;
        boolean z = false;
        if (!arrayList4.isEmpty()) {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new g07((x07) obj, 3));
            }
        } else {
            arrayList.add(new g07(k07Var.r, 3));
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                x07 x07Var = (x07) obj2;
                if (!arrayList4.contains(x07Var)) {
                    if (!z2) {
                        k07Var.r.getClass();
                        n07 a = x07.a();
                        if (a != null) {
                            str2 = a.j();
                        } else {
                            str2 = null;
                        }
                        if (TextUtils.isEmpty(str2)) {
                            str2 = context.getString(2131689664);
                        }
                        arrayList.add(new g07(str2, 2));
                        z2 = true;
                    }
                    arrayList.add(new g07(x07Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                x07 x07Var2 = (x07) obj3;
                x07 x07Var3 = k07Var.r;
                if (x07Var3 != x07Var2) {
                    if (!z) {
                        x07Var3.getClass();
                        n07 a2 = x07.a();
                        if (a2 != null) {
                            str = a2.k();
                        } else {
                            str = null;
                        }
                        if (TextUtils.isEmpty(str)) {
                            str = context.getString(2131689665);
                        }
                        arrayList.add(new g07(str, 2));
                        z = true;
                    }
                    arrayList.add(new g07(x07Var2, 4));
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
        g07 g07Var;
        if (i == 0) {
            g07Var = this.r;
        } else {
            g07Var = (g07) this.c.get(i - 1);
        }
        return g07Var.b;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        g07 g07Var;
        g07 g07Var2;
        boolean z;
        boolean z2;
        float f;
        float f2;
        ad3 b;
        m07 m07Var;
        float f3;
        ArrayList arrayList = this.c;
        if (i == 0) {
            g07Var = this.r;
        } else {
            g07Var = (g07) arrayList.get(i - 1);
        }
        byte b2 = g07Var.b;
        boolean z3 = true;
        if (i == 0) {
            g07Var2 = this.r;
        } else {
            g07Var2 = (g07) arrayList.get(i - 1);
        }
        k07 k07Var = this.x;
        int i2 = 0;
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 == 4) {
                        d07 d07Var = (d07) ef9Var;
                        View view = d07Var.v;
                        x07 x07Var = (x07) g07Var2.a;
                        d07Var.A = x07Var;
                        ImageView imageView = d07Var.w;
                        imageView.setVisibility(0);
                        d07Var.x.setVisibility(4);
                        i07 i07Var = d07Var.B;
                        List unmodifiableList = DesugarCollections.unmodifiableList(i07Var.x.r.v);
                        if (unmodifiableList.size() == 1 && unmodifiableList.get(0) == x07Var) {
                            f3 = d07Var.z;
                        } else {
                            f3 = 1.0f;
                        }
                        view.setAlpha(f3);
                        view.setOnClickListener(new h6(d07Var, (byte) 11));
                        imageView.setImageDrawable(i07Var.E(x07Var));
                        d07Var.y.setText(x07Var.d);
                        return;
                    }
                    fpb.b();
                    return;
                }
                k07Var.M.put(((x07) g07Var2.a).c, (c07) ef9Var);
                h07 h07Var = (h07) ef9Var;
                float f4 = h07Var.F;
                h6 h6Var = h07Var.H;
                ImageView imageView2 = h07Var.A;
                View view2 = h07Var.z;
                CheckBox checkBox = h07Var.E;
                x07 x07Var2 = (x07) g07Var2.a;
                i07 i07Var2 = h07Var.I;
                k07 k07Var2 = i07Var2.x;
                if (x07Var2 == k07Var2.r && DesugarCollections.unmodifiableList(x07Var2.v).size() > 0) {
                    Iterator it = DesugarCollections.unmodifiableList(x07Var2.v).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        x07 x07Var3 = (x07) it.next();
                        if (!k07Var2.w.contains(x07Var3)) {
                            x07Var2 = x07Var3;
                            break;
                        }
                    }
                }
                h07Var.t(x07Var2);
                imageView2.setImageDrawable(i07Var2.E(x07Var2));
                h07Var.C.setText(x07Var2.d);
                checkBox.setVisibility(0);
                boolean v = h07Var.v(x07Var2);
                if (k07Var2.y.contains(x07Var2) || ((h07Var.v(x07Var2) && DesugarCollections.unmodifiableList(k07Var2.r.v).size() < 2) || (h07Var.v(x07Var2) && ((b = k07Var2.r.b(x07Var2)) == null || ((m07Var = (m07) b.b) != null && !m07Var.c))))) {
                    z = false;
                } else {
                    z = true;
                }
                checkBox.setChecked(v);
                h07Var.B.setVisibility(4);
                imageView2.setVisibility(0);
                view2.setEnabled(z);
                checkBox.setEnabled(z);
                ImageButton imageButton = h07Var.w;
                if (!z && !v) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                imageButton.setEnabled(z2);
                MediaRouteVolumeSlider mediaRouteVolumeSlider = h07Var.x;
                if (!z && !v) {
                    z3 = false;
                }
                mediaRouteVolumeSlider.setEnabled(z3);
                view2.setOnClickListener(h6Var);
                checkBox.setOnClickListener(h6Var);
                RelativeLayout relativeLayout = h07Var.D;
                if (v && !h07Var.v.e()) {
                    i2 = h07Var.G;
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
            ((f07) ef9Var).v.setText(g07Var2.a.toString());
            return;
        }
        k07Var.M.put(((x07) g07Var2.a).c, (c07) ef9Var);
        e07 e07Var = (e07) ef9Var;
        View view3 = e07Var.a;
        k07 k07Var3 = e07Var.B.x;
        if (k07Var3.j0 && DesugarCollections.unmodifiableList(k07Var3.r.v).size() > 1) {
            i2 = e07Var.A;
        }
        ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
        layoutParams2.height = i2;
        view3.setLayoutParams(layoutParams2);
        x07 x07Var4 = (x07) g07Var2.a;
        e07Var.t(x07Var4);
        e07Var.z.setText(x07Var4.d);
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return new d07(this, layoutInflater.inflate(2131492923, viewGroup, false));
                    }
                    fpb.b();
                    return null;
                }
                return new h07(this, layoutInflater.inflate(2131492927, viewGroup, false));
            }
            return new f07(layoutInflater.inflate(2131492925, viewGroup, false));
        }
        return new e07(this, layoutInflater.inflate(2131492924, viewGroup, false));
    }
}
