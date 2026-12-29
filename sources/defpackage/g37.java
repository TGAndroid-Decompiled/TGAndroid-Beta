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
public final class g37 extends gh9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public e37 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final i37 x;

    public g37(i37 i37Var) {
        this.x = i37Var;
        Context context = i37Var.H;
        this.d = LayoutInflater.from(context);
        this.e = vvh.d(context, 2130968868);
        this.f = vvh.d(context, 2130968877);
        this.h = vvh.d(context, 2130968874);
        this.n = vvh.d(context, 2130968873);
        this.s = context.getResources().getInteger(2131361803);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override
    public final void A(ci9 ci9Var) {
        this.x.P.values().remove(ci9Var);
    }

    public final void D(int i, View view) {
        g27 g27Var = new g27(i, view.getLayoutParams().height, view, (byte) 1);
        g27Var.setAnimationListener(new df(this, (byte) 2));
        g27Var.setDuration(this.s);
        g27Var.setInterpolator(this.w);
        view.startAnimation(g27Var);
    }

    public final Drawable E(v37 v37Var) {
        Uri uri = v37Var.f;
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
        int i = v37Var.n;
        if (i != 1) {
            if (i != 2) {
                if (v37Var.e()) {
                    return this.n;
                }
                return this.e;
            }
            return this.h;
        }
        return this.f;
    }

    public final void F() {
        k37 k37Var;
        i37 i37Var = this.x;
        ArrayList arrayList = i37Var.y;
        arrayList.clear();
        ArrayList arrayList2 = i37Var.w;
        ArrayList arrayList3 = new ArrayList();
        u37 u37Var = i37Var.r.a;
        x37.b();
        for (v37 v37Var : DesugarCollections.unmodifiableList(u37Var.b)) {
            nk4 b = i37Var.r.b(v37Var);
            if (b != null && (k37Var = (k37) b.a) != null && k37Var.d) {
                arrayList3.add(v37Var);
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
        i37 i37Var = this.x;
        ArrayList arrayList2 = i37Var.x;
        Context context = i37Var.H;
        ArrayList arrayList3 = i37Var.w;
        this.r = new e37(i37Var.r, 1);
        ArrayList arrayList4 = i37Var.s;
        boolean z = false;
        if (!arrayList4.isEmpty()) {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new e37((v37) obj, 3));
            }
        } else {
            arrayList.add(new e37(i37Var.r, 3));
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                v37 v37Var = (v37) obj2;
                if (!arrayList4.contains(v37Var)) {
                    if (!z2) {
                        i37Var.r.getClass();
                        l37 a = v37.a();
                        if (a != null) {
                            str2 = a.j();
                        } else {
                            str2 = null;
                        }
                        if (TextUtils.isEmpty(str2)) {
                            str2 = context.getString(2131689664);
                        }
                        arrayList.add(new e37(str2, 2));
                        z2 = true;
                    }
                    arrayList.add(new e37(v37Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                v37 v37Var2 = (v37) obj3;
                v37 v37Var3 = i37Var.r;
                if (v37Var3 != v37Var2) {
                    if (!z) {
                        v37Var3.getClass();
                        l37 a2 = v37.a();
                        if (a2 != null) {
                            str = a2.k();
                        } else {
                            str = null;
                        }
                        if (TextUtils.isEmpty(str)) {
                            str = context.getString(2131689665);
                        }
                        arrayList.add(new e37(str, 2));
                        z = true;
                    }
                    arrayList.add(new e37(v37Var2, 4));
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
        e37 e37Var;
        if (i == 0) {
            e37Var = this.r;
        } else {
            e37Var = (e37) this.c.get(i - 1);
        }
        return e37Var.b;
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        e37 e37Var;
        e37 e37Var2;
        boolean z;
        boolean z2;
        float f;
        float f2;
        nk4 b;
        k37 k37Var;
        float f3;
        ArrayList arrayList = this.c;
        if (i == 0) {
            e37Var = this.r;
        } else {
            e37Var = (e37) arrayList.get(i - 1);
        }
        byte b2 = e37Var.b;
        boolean z3 = true;
        if (i == 0) {
            e37Var2 = this.r;
        } else {
            e37Var2 = (e37) arrayList.get(i - 1);
        }
        i37 i37Var = this.x;
        int i2 = 0;
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 == 4) {
                        b37 b37Var = (b37) ci9Var;
                        View view = b37Var.v;
                        v37 v37Var = (v37) e37Var2.a;
                        b37Var.A = v37Var;
                        ImageView imageView = b37Var.w;
                        imageView.setVisibility(0);
                        b37Var.x.setVisibility(4);
                        g37 g37Var = b37Var.B;
                        List unmodifiableList = DesugarCollections.unmodifiableList(g37Var.x.r.v);
                        if (unmodifiableList.size() == 1 && unmodifiableList.get(0) == v37Var) {
                            f3 = b37Var.z;
                        } else {
                            f3 = 1.0f;
                        }
                        view.setAlpha(f3);
                        view.setOnClickListener(new g6(b37Var, (byte) 12));
                        imageView.setImageDrawable(g37Var.E(v37Var));
                        b37Var.y.setText(v37Var.d);
                        return;
                    }
                    rfe.a();
                    return;
                }
                i37Var.P.put(((v37) e37Var2.a).c, (a37) ci9Var);
                f37 f37Var = (f37) ci9Var;
                float f4 = f37Var.F;
                g6 g6Var = f37Var.H;
                ImageView imageView2 = f37Var.A;
                View view2 = f37Var.z;
                CheckBox checkBox = f37Var.E;
                v37 v37Var2 = (v37) e37Var2.a;
                g37 g37Var2 = f37Var.I;
                i37 i37Var2 = g37Var2.x;
                if (v37Var2 == i37Var2.r && DesugarCollections.unmodifiableList(v37Var2.v).size() > 0) {
                    Iterator it = DesugarCollections.unmodifiableList(v37Var2.v).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        v37 v37Var3 = (v37) it.next();
                        if (!i37Var2.w.contains(v37Var3)) {
                            v37Var2 = v37Var3;
                            break;
                        }
                    }
                }
                f37Var.t(v37Var2);
                imageView2.setImageDrawable(g37Var2.E(v37Var2));
                f37Var.C.setText(v37Var2.d);
                checkBox.setVisibility(0);
                boolean v = f37Var.v(v37Var2);
                if (i37Var2.y.contains(v37Var2) || ((f37Var.v(v37Var2) && DesugarCollections.unmodifiableList(i37Var2.r.v).size() < 2) || (f37Var.v(v37Var2) && ((b = i37Var2.r.b(v37Var2)) == null || ((k37Var = (k37) b.a) != null && !k37Var.c))))) {
                    z = false;
                } else {
                    z = true;
                }
                checkBox.setChecked(v);
                f37Var.B.setVisibility(4);
                imageView2.setVisibility(0);
                view2.setEnabled(z);
                checkBox.setEnabled(z);
                ImageButton imageButton = f37Var.w;
                if (!z && !v) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                imageButton.setEnabled(z2);
                MediaRouteVolumeSlider mediaRouteVolumeSlider = f37Var.x;
                if (!z && !v) {
                    z3 = false;
                }
                mediaRouteVolumeSlider.setEnabled(z3);
                view2.setOnClickListener(g6Var);
                checkBox.setOnClickListener(g6Var);
                RelativeLayout relativeLayout = f37Var.D;
                if (v && !f37Var.v.e()) {
                    i2 = f37Var.G;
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
            ((d37) ci9Var).v.setText(e37Var2.a.toString());
            return;
        }
        i37Var.P.put(((v37) e37Var2.a).c, (a37) ci9Var);
        c37 c37Var = (c37) ci9Var;
        View view3 = c37Var.a;
        i37 i37Var3 = c37Var.B.x;
        if (i37Var3.m0 && DesugarCollections.unmodifiableList(i37Var3.r.v).size() > 1) {
            i2 = c37Var.A;
        }
        ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
        layoutParams2.height = i2;
        view3.setLayoutParams(layoutParams2);
        v37 v37Var4 = (v37) e37Var2.a;
        c37Var.t(v37Var4);
        c37Var.z.setText(v37Var4.d);
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return new b37(this, layoutInflater.inflate(2131492923, viewGroup, false));
                    }
                    rfe.a();
                    return null;
                }
                return new f37(this, layoutInflater.inflate(2131492927, viewGroup, false));
            }
            return new d37(layoutInflater.inflate(2131492925, viewGroup, false));
        }
        return new c37(this, layoutInflater.inflate(2131492924, viewGroup, false));
    }
}
