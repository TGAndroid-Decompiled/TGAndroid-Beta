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
public final class e37 extends gi9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public c37 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final g37 x;

    public e37(g37 g37Var) {
        this.x = g37Var;
        Context context = g37Var.E;
        this.d = LayoutInflater.from(context);
        this.e = d8f.d(context, 2130968868);
        this.f = d8f.d(context, 2130968877);
        this.h = d8f.d(context, 2130968874);
        this.n = d8f.d(context, 2130968873);
        this.s = context.getResources().getInteger(2131361803);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override
    public final void A(cj9 cj9Var) {
        this.x.M.values().remove(cj9Var);
    }

    public final void D(int i, View view) {
        e27 e27Var = new e27(i, view.getLayoutParams().height, view, (byte) 1);
        e27Var.setAnimationListener(new he(this, (byte) 2));
        e27Var.setDuration(this.s);
        e27Var.setInterpolator(this.w);
        view.startAnimation(e27Var);
    }

    public final Drawable E(s37 s37Var) {
        Uri uri = s37Var.f;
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
        int i = s37Var.n;
        if (i != 1) {
            if (i != 2) {
                if (s37Var.e()) {
                    return this.n;
                }
                return this.e;
            }
            return this.h;
        }
        return this.f;
    }

    public final void F() {
        i37 i37Var;
        g37 g37Var = this.x;
        ArrayList arrayList = g37Var.y;
        arrayList.clear();
        ArrayList arrayList2 = g37Var.w;
        ArrayList arrayList3 = new ArrayList();
        r37 r37Var = g37Var.r.a;
        u37.b();
        for (s37 s37Var : DesugarCollections.unmodifiableList(r37Var.b)) {
            en4 b = g37Var.r.b(s37Var);
            if (b != null && (i37Var = (i37) b.b) != null && i37Var.d) {
                arrayList3.add(s37Var);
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
        g37 g37Var = this.x;
        ArrayList arrayList2 = g37Var.x;
        Context context = g37Var.E;
        ArrayList arrayList3 = g37Var.w;
        this.r = new c37(g37Var.r, 1);
        ArrayList arrayList4 = g37Var.s;
        boolean z = false;
        if (!arrayList4.isEmpty()) {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new c37((s37) obj, 3));
            }
        } else {
            arrayList.add(new c37(g37Var.r, 3));
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                s37 s37Var = (s37) obj2;
                if (!arrayList4.contains(s37Var)) {
                    if (!z2) {
                        g37Var.r.getClass();
                        j37 a = s37.a();
                        if (a != null) {
                            str2 = a.j();
                        } else {
                            str2 = null;
                        }
                        if (TextUtils.isEmpty(str2)) {
                            str2 = context.getString(2131689664);
                        }
                        arrayList.add(new c37(str2, 2));
                        z2 = true;
                    }
                    arrayList.add(new c37(s37Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                s37 s37Var2 = (s37) obj3;
                s37 s37Var3 = g37Var.r;
                if (s37Var3 != s37Var2) {
                    if (!z) {
                        s37Var3.getClass();
                        j37 a2 = s37.a();
                        if (a2 != null) {
                            str = a2.k();
                        } else {
                            str = null;
                        }
                        if (TextUtils.isEmpty(str)) {
                            str = context.getString(2131689665);
                        }
                        arrayList.add(new c37(str, 2));
                        z = true;
                    }
                    arrayList.add(new c37(s37Var2, 4));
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
        c37 c37Var;
        if (i == 0) {
            c37Var = this.r;
        } else {
            c37Var = (c37) this.c.get(i - 1);
        }
        return c37Var.b;
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        c37 c37Var;
        c37 c37Var2;
        boolean z;
        boolean z2;
        float f;
        float f2;
        en4 b;
        i37 i37Var;
        float f3;
        ArrayList arrayList = this.c;
        if (i == 0) {
            c37Var = this.r;
        } else {
            c37Var = (c37) arrayList.get(i - 1);
        }
        byte b2 = c37Var.b;
        boolean z3 = true;
        if (i == 0) {
            c37Var2 = this.r;
        } else {
            c37Var2 = (c37) arrayList.get(i - 1);
        }
        g37 g37Var = this.x;
        int i2 = 0;
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 == 4) {
                        z27 z27Var = (z27) cj9Var;
                        View view = z27Var.v;
                        s37 s37Var = (s37) c37Var2.a;
                        z27Var.A = s37Var;
                        ImageView imageView = z27Var.w;
                        imageView.setVisibility(0);
                        z27Var.x.setVisibility(4);
                        e37 e37Var = z27Var.B;
                        List unmodifiableList = DesugarCollections.unmodifiableList(e37Var.x.r.v);
                        if (unmodifiableList.size() == 1 && unmodifiableList.get(0) == s37Var) {
                            f3 = z27Var.z;
                        } else {
                            f3 = 1.0f;
                        }
                        view.setAlpha(f3);
                        view.setOnClickListener(new h6(z27Var, (byte) 11));
                        imageView.setImageDrawable(e37Var.E(s37Var));
                        z27Var.y.setText(s37Var.d);
                        return;
                    }
                    cub.a();
                    return;
                }
                g37Var.M.put(((s37) c37Var2.a).c, (y27) cj9Var);
                d37 d37Var = (d37) cj9Var;
                float f4 = d37Var.F;
                h6 h6Var = d37Var.H;
                ImageView imageView2 = d37Var.A;
                View view2 = d37Var.z;
                CheckBox checkBox = d37Var.E;
                s37 s37Var2 = (s37) c37Var2.a;
                e37 e37Var2 = d37Var.I;
                g37 g37Var2 = e37Var2.x;
                if (s37Var2 == g37Var2.r && DesugarCollections.unmodifiableList(s37Var2.v).size() > 0) {
                    Iterator it = DesugarCollections.unmodifiableList(s37Var2.v).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        s37 s37Var3 = (s37) it.next();
                        if (!g37Var2.w.contains(s37Var3)) {
                            s37Var2 = s37Var3;
                            break;
                        }
                    }
                }
                d37Var.t(s37Var2);
                imageView2.setImageDrawable(e37Var2.E(s37Var2));
                d37Var.C.setText(s37Var2.d);
                checkBox.setVisibility(0);
                boolean v = d37Var.v(s37Var2);
                if (g37Var2.y.contains(s37Var2) || ((d37Var.v(s37Var2) && DesugarCollections.unmodifiableList(g37Var2.r.v).size() < 2) || (d37Var.v(s37Var2) && ((b = g37Var2.r.b(s37Var2)) == null || ((i37Var = (i37) b.b) != null && !i37Var.c))))) {
                    z = false;
                } else {
                    z = true;
                }
                checkBox.setChecked(v);
                d37Var.B.setVisibility(4);
                imageView2.setVisibility(0);
                view2.setEnabled(z);
                checkBox.setEnabled(z);
                ImageButton imageButton = d37Var.w;
                if (!z && !v) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                imageButton.setEnabled(z2);
                MediaRouteVolumeSlider mediaRouteVolumeSlider = d37Var.x;
                if (!z && !v) {
                    z3 = false;
                }
                mediaRouteVolumeSlider.setEnabled(z3);
                view2.setOnClickListener(h6Var);
                checkBox.setOnClickListener(h6Var);
                RelativeLayout relativeLayout = d37Var.D;
                if (v && !d37Var.v.e()) {
                    i2 = d37Var.G;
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
            ((b37) cj9Var).v.setText(c37Var2.a.toString());
            return;
        }
        g37Var.M.put(((s37) c37Var2.a).c, (y27) cj9Var);
        a37 a37Var = (a37) cj9Var;
        View view3 = a37Var.a;
        g37 g37Var3 = a37Var.B.x;
        if (g37Var3.j0 && DesugarCollections.unmodifiableList(g37Var3.r.v).size() > 1) {
            i2 = a37Var.A;
        }
        ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
        layoutParams2.height = i2;
        view3.setLayoutParams(layoutParams2);
        s37 s37Var4 = (s37) c37Var2.a;
        a37Var.t(s37Var4);
        a37Var.z.setText(s37Var4.d);
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return new z27(this, layoutInflater.inflate(2131492923, viewGroup, false));
                    }
                    cub.a();
                    return null;
                }
                return new d37(this, layoutInflater.inflate(2131492927, viewGroup, false));
            }
            return new b37(layoutInflater.inflate(2131492925, viewGroup, false));
        }
        return new a37(this, layoutInflater.inflate(2131492924, viewGroup, false));
    }
}
