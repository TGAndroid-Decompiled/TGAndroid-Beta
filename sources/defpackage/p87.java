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
public final class p87 extends zn9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public n87 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final r87 x;

    public p87(r87 r87Var) {
        this.x = r87Var;
        Context context = r87Var.H;
        this.d = LayoutInflater.from(context);
        this.e = vgf.d(context, 2130968868);
        this.f = vgf.d(context, 2130968877);
        this.h = vgf.d(context, 2130968874);
        this.n = vgf.d(context, 2130968873);
        this.s = context.getResources().getInteger(2131361803);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override
    public final void A(vo9 vo9Var) {
        this.x.P.values().remove(vo9Var);
    }

    public final void D(int i, View view) {
        p77 p77Var = new p77(i, view.getLayoutParams().height, view, (byte) 1);
        p77Var.setAnimationListener(new jf(this, (byte) 2));
        p77Var.setDuration(this.s);
        p77Var.setInterpolator(this.w);
        view.startAnimation(p77Var);
    }

    public final Drawable E(e97 e97Var) {
        Uri uri = e97Var.f;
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
        int i = e97Var.n;
        if (i != 1) {
            if (i != 2) {
                if (e97Var.e()) {
                    return this.n;
                }
                return this.e;
            }
            return this.h;
        }
        return this.f;
    }

    public final void F() {
        t87 t87Var;
        r87 r87Var = this.x;
        ArrayList arrayList = r87Var.y;
        arrayList.clear();
        ArrayList arrayList2 = r87Var.w;
        ArrayList arrayList3 = new ArrayList();
        d97 d97Var = r87Var.r.a;
        g97.b();
        for (e97 e97Var : DesugarCollections.unmodifiableList(d97Var.b)) {
            ci3 b = r87Var.r.b(e97Var);
            if (b != null && (t87Var = (t87) b.a) != null && t87Var.d) {
                arrayList3.add(e97Var);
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
        r87 r87Var = this.x;
        ArrayList arrayList2 = r87Var.x;
        Context context = r87Var.H;
        ArrayList arrayList3 = r87Var.w;
        this.r = new n87(r87Var.r, 1);
        ArrayList arrayList4 = r87Var.s;
        boolean z = false;
        if (!arrayList4.isEmpty()) {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new n87((e97) obj, 3));
            }
        } else {
            arrayList.add(new n87(r87Var.r, 3));
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                e97 e97Var = (e97) obj2;
                if (!arrayList4.contains(e97Var)) {
                    if (!z2) {
                        r87Var.r.getClass();
                        u87 a = e97.a();
                        if (a != null) {
                            str2 = a.j();
                        } else {
                            str2 = null;
                        }
                        if (TextUtils.isEmpty(str2)) {
                            str2 = context.getString(2131689664);
                        }
                        arrayList.add(new n87(str2, 2));
                        z2 = true;
                    }
                    arrayList.add(new n87(e97Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                e97 e97Var2 = (e97) obj3;
                e97 e97Var3 = r87Var.r;
                if (e97Var3 != e97Var2) {
                    if (!z) {
                        e97Var3.getClass();
                        u87 a2 = e97.a();
                        if (a2 != null) {
                            str = a2.k();
                        } else {
                            str = null;
                        }
                        if (TextUtils.isEmpty(str)) {
                            str = context.getString(2131689665);
                        }
                        arrayList.add(new n87(str, 2));
                        z = true;
                    }
                    arrayList.add(new n87(e97Var2, 4));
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
        n87 n87Var;
        if (i == 0) {
            n87Var = this.r;
        } else {
            n87Var = (n87) this.c.get(i - 1);
        }
        return n87Var.b;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        n87 n87Var;
        n87 n87Var2;
        boolean z;
        boolean z2;
        float f;
        float f2;
        ci3 b;
        t87 t87Var;
        float f3;
        ArrayList arrayList = this.c;
        if (i == 0) {
            n87Var = this.r;
        } else {
            n87Var = (n87) arrayList.get(i - 1);
        }
        byte b2 = n87Var.b;
        boolean z3 = true;
        if (i == 0) {
            n87Var2 = this.r;
        } else {
            n87Var2 = (n87) arrayList.get(i - 1);
        }
        r87 r87Var = this.x;
        int i2 = 0;
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 == 4) {
                        k87 k87Var = (k87) vo9Var;
                        View view = k87Var.v;
                        e97 e97Var = (e97) n87Var2.a;
                        k87Var.A = e97Var;
                        ImageView imageView = k87Var.w;
                        imageView.setVisibility(0);
                        k87Var.x.setVisibility(4);
                        p87 p87Var = k87Var.B;
                        List unmodifiableList = DesugarCollections.unmodifiableList(p87Var.x.r.v);
                        if (unmodifiableList.size() == 1 && unmodifiableList.get(0) == e97Var) {
                            f3 = k87Var.z;
                        } else {
                            f3 = 1.0f;
                        }
                        view.setAlpha(f3);
                        view.setOnClickListener(new h6(k87Var, (byte) 11));
                        imageView.setImageDrawable(p87Var.E(e97Var));
                        k87Var.y.setText(e97Var.d);
                        return;
                    }
                    qac.e();
                    return;
                }
                r87Var.P.put(((e97) n87Var2.a).c, (j87) vo9Var);
                o87 o87Var = (o87) vo9Var;
                float f4 = o87Var.F;
                h6 h6Var = o87Var.H;
                ImageView imageView2 = o87Var.A;
                View view2 = o87Var.z;
                CheckBox checkBox = o87Var.E;
                e97 e97Var2 = (e97) n87Var2.a;
                p87 p87Var2 = o87Var.I;
                r87 r87Var2 = p87Var2.x;
                if (e97Var2 == r87Var2.r && DesugarCollections.unmodifiableList(e97Var2.v).size() > 0) {
                    Iterator it = DesugarCollections.unmodifiableList(e97Var2.v).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        e97 e97Var3 = (e97) it.next();
                        if (!r87Var2.w.contains(e97Var3)) {
                            e97Var2 = e97Var3;
                            break;
                        }
                    }
                }
                o87Var.t(e97Var2);
                imageView2.setImageDrawable(p87Var2.E(e97Var2));
                o87Var.C.setText(e97Var2.d);
                checkBox.setVisibility(0);
                boolean v = o87Var.v(e97Var2);
                if (r87Var2.y.contains(e97Var2) || ((o87Var.v(e97Var2) && DesugarCollections.unmodifiableList(r87Var2.r.v).size() < 2) || (o87Var.v(e97Var2) && ((b = r87Var2.r.b(e97Var2)) == null || ((t87Var = (t87) b.a) != null && !t87Var.c))))) {
                    z = false;
                } else {
                    z = true;
                }
                checkBox.setChecked(v);
                o87Var.B.setVisibility(4);
                imageView2.setVisibility(0);
                view2.setEnabled(z);
                checkBox.setEnabled(z);
                ImageButton imageButton = o87Var.w;
                if (!z && !v) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                imageButton.setEnabled(z2);
                MediaRouteVolumeSlider mediaRouteVolumeSlider = o87Var.x;
                if (!z && !v) {
                    z3 = false;
                }
                mediaRouteVolumeSlider.setEnabled(z3);
                view2.setOnClickListener(h6Var);
                checkBox.setOnClickListener(h6Var);
                RelativeLayout relativeLayout = o87Var.D;
                if (v && !o87Var.v.e()) {
                    i2 = o87Var.G;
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
            ((m87) vo9Var).v.setText(n87Var2.a.toString());
            return;
        }
        r87Var.P.put(((e97) n87Var2.a).c, (j87) vo9Var);
        l87 l87Var = (l87) vo9Var;
        View view3 = l87Var.a;
        r87 r87Var3 = l87Var.B.x;
        if (r87Var3.m0 && DesugarCollections.unmodifiableList(r87Var3.r.v).size() > 1) {
            i2 = l87Var.A;
        }
        ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
        layoutParams2.height = i2;
        view3.setLayoutParams(layoutParams2);
        e97 e97Var4 = (e97) n87Var2.a;
        l87Var.t(e97Var4);
        l87Var.z.setText(e97Var4.d);
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return new k87(this, layoutInflater.inflate(2131492923, viewGroup, false));
                    }
                    qac.e();
                    return null;
                }
                return new o87(this, layoutInflater.inflate(2131492927, viewGroup, false));
            }
            return new m87(layoutInflater.inflate(2131492925, viewGroup, false));
        }
        return new l87(this, layoutInflater.inflate(2131492924, viewGroup, false));
    }
}
