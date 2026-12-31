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
public final class jz6 extends vb9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public hz6 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final lz6 x;

    public jz6(lz6 lz6Var) {
        this.x = lz6Var;
        Context context = lz6Var.H;
        this.d = LayoutInflater.from(context);
        this.e = v3i.d(context, 2130968868);
        this.f = v3i.d(context, 2130968877);
        this.h = v3i.d(context, 2130968874);
        this.n = v3i.d(context, 2130968873);
        this.s = context.getResources().getInteger(2131361803);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override
    public final void A(rc9 rc9Var) {
        this.x.P.values().remove(rc9Var);
    }

    public final void D(int i, View view) {
        jy6 jy6Var = new jy6(i, view.getLayoutParams().height, view, (byte) 1);
        jy6Var.setAnimationListener(new ff(this, (byte) 2));
        jy6Var.setDuration(this.s);
        jy6Var.setInterpolator(this.w);
        view.startAnimation(jy6Var);
    }

    public final Drawable E(xz6 xz6Var) {
        Uri uri = xz6Var.f;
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
        int i = xz6Var.n;
        if (i != 1) {
            if (i != 2) {
                if (xz6Var.e()) {
                    return this.n;
                }
                return this.e;
            }
            return this.h;
        }
        return this.f;
    }

    public final void F() {
        nz6 nz6Var;
        lz6 lz6Var = this.x;
        ArrayList arrayList = lz6Var.y;
        arrayList.clear();
        ArrayList arrayList2 = lz6Var.w;
        ArrayList arrayList3 = new ArrayList();
        wz6 wz6Var = lz6Var.r.a;
        zz6.b();
        for (xz6 xz6Var : DesugarCollections.unmodifiableList(wz6Var.b)) {
            ej4 b = lz6Var.r.b(xz6Var);
            if (b != null && (nz6Var = (nz6) b.b) != null && nz6Var.d) {
                arrayList3.add(xz6Var);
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
        lz6 lz6Var = this.x;
        ArrayList arrayList2 = lz6Var.x;
        Context context = lz6Var.H;
        ArrayList arrayList3 = lz6Var.w;
        this.r = new hz6(lz6Var.r, 1);
        ArrayList arrayList4 = lz6Var.s;
        boolean z = false;
        if (!arrayList4.isEmpty()) {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new hz6((xz6) obj, 3));
            }
        } else {
            arrayList.add(new hz6(lz6Var.r, 3));
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                xz6 xz6Var = (xz6) obj2;
                if (!arrayList4.contains(xz6Var)) {
                    if (!z2) {
                        lz6Var.r.getClass();
                        oz6 a = xz6.a();
                        if (a != null) {
                            str2 = a.j();
                        } else {
                            str2 = null;
                        }
                        if (TextUtils.isEmpty(str2)) {
                            str2 = context.getString(2131689664);
                        }
                        arrayList.add(new hz6(str2, 2));
                        z2 = true;
                    }
                    arrayList.add(new hz6(xz6Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                xz6 xz6Var2 = (xz6) obj3;
                xz6 xz6Var3 = lz6Var.r;
                if (xz6Var3 != xz6Var2) {
                    if (!z) {
                        xz6Var3.getClass();
                        oz6 a2 = xz6.a();
                        if (a2 != null) {
                            str = a2.k();
                        } else {
                            str = null;
                        }
                        if (TextUtils.isEmpty(str)) {
                            str = context.getString(2131689665);
                        }
                        arrayList.add(new hz6(str, 2));
                        z = true;
                    }
                    arrayList.add(new hz6(xz6Var2, 4));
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
        hz6 hz6Var;
        if (i == 0) {
            hz6Var = this.r;
        } else {
            hz6Var = (hz6) this.c.get(i - 1);
        }
        return hz6Var.b;
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        hz6 hz6Var;
        hz6 hz6Var2;
        boolean z;
        boolean z2;
        float f;
        float f2;
        ej4 b;
        nz6 nz6Var;
        float f3;
        ArrayList arrayList = this.c;
        if (i == 0) {
            hz6Var = this.r;
        } else {
            hz6Var = (hz6) arrayList.get(i - 1);
        }
        byte b2 = hz6Var.b;
        boolean z3 = true;
        if (i == 0) {
            hz6Var2 = this.r;
        } else {
            hz6Var2 = (hz6) arrayList.get(i - 1);
        }
        lz6 lz6Var = this.x;
        int i2 = 0;
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 == 4) {
                        ez6 ez6Var = (ez6) rc9Var;
                        View view = ez6Var.v;
                        xz6 xz6Var = (xz6) hz6Var2.a;
                        ez6Var.A = xz6Var;
                        ImageView imageView = ez6Var.w;
                        imageView.setVisibility(0);
                        ez6Var.x.setVisibility(4);
                        jz6 jz6Var = ez6Var.B;
                        List unmodifiableList = DesugarCollections.unmodifiableList(jz6Var.x.r.v);
                        if (unmodifiableList.size() == 1 && unmodifiableList.get(0) == xz6Var) {
                            f3 = ez6Var.z;
                        } else {
                            f3 = 1.0f;
                        }
                        view.setAlpha(f3);
                        view.setOnClickListener(new i6(ez6Var, (byte) 12));
                        imageView.setImageDrawable(jz6Var.E(xz6Var));
                        ez6Var.y.setText(xz6Var.d);
                        return;
                    }
                    une.a();
                    return;
                }
                lz6Var.P.put(((xz6) hz6Var2.a).c, (dz6) rc9Var);
                iz6 iz6Var = (iz6) rc9Var;
                float f4 = iz6Var.F;
                i6 i6Var = iz6Var.H;
                ImageView imageView2 = iz6Var.A;
                View view2 = iz6Var.z;
                CheckBox checkBox = iz6Var.E;
                xz6 xz6Var2 = (xz6) hz6Var2.a;
                jz6 jz6Var2 = iz6Var.I;
                lz6 lz6Var2 = jz6Var2.x;
                if (xz6Var2 == lz6Var2.r && DesugarCollections.unmodifiableList(xz6Var2.v).size() > 0) {
                    Iterator it = DesugarCollections.unmodifiableList(xz6Var2.v).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        xz6 xz6Var3 = (xz6) it.next();
                        if (!lz6Var2.w.contains(xz6Var3)) {
                            xz6Var2 = xz6Var3;
                            break;
                        }
                    }
                }
                iz6Var.t(xz6Var2);
                imageView2.setImageDrawable(jz6Var2.E(xz6Var2));
                iz6Var.C.setText(xz6Var2.d);
                checkBox.setVisibility(0);
                boolean v = iz6Var.v(xz6Var2);
                if (lz6Var2.y.contains(xz6Var2) || ((iz6Var.v(xz6Var2) && DesugarCollections.unmodifiableList(lz6Var2.r.v).size() < 2) || (iz6Var.v(xz6Var2) && ((b = lz6Var2.r.b(xz6Var2)) == null || ((nz6Var = (nz6) b.b) != null && !nz6Var.c))))) {
                    z = false;
                } else {
                    z = true;
                }
                checkBox.setChecked(v);
                iz6Var.B.setVisibility(4);
                imageView2.setVisibility(0);
                view2.setEnabled(z);
                checkBox.setEnabled(z);
                ImageButton imageButton = iz6Var.w;
                if (!z && !v) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                imageButton.setEnabled(z2);
                MediaRouteVolumeSlider mediaRouteVolumeSlider = iz6Var.x;
                if (!z && !v) {
                    z3 = false;
                }
                mediaRouteVolumeSlider.setEnabled(z3);
                view2.setOnClickListener(i6Var);
                checkBox.setOnClickListener(i6Var);
                RelativeLayout relativeLayout = iz6Var.D;
                if (v && !iz6Var.v.e()) {
                    i2 = iz6Var.G;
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
            ((gz6) rc9Var).v.setText(hz6Var2.a.toString());
            return;
        }
        lz6Var.P.put(((xz6) hz6Var2.a).c, (dz6) rc9Var);
        fz6 fz6Var = (fz6) rc9Var;
        View view3 = fz6Var.a;
        lz6 lz6Var3 = fz6Var.B.x;
        if (lz6Var3.m0 && DesugarCollections.unmodifiableList(lz6Var3.r.v).size() > 1) {
            i2 = fz6Var.A;
        }
        ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
        layoutParams2.height = i2;
        view3.setLayoutParams(layoutParams2);
        xz6 xz6Var4 = (xz6) hz6Var2.a;
        fz6Var.t(xz6Var4);
        fz6Var.z.setText(xz6Var4.d);
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return new ez6(this, layoutInflater.inflate(2131492923, viewGroup, false));
                    }
                    une.a();
                    return null;
                }
                return new iz6(this, layoutInflater.inflate(2131492927, viewGroup, false));
            }
            return new gz6(layoutInflater.inflate(2131492925, viewGroup, false));
        }
        return new fz6(this, layoutInflater.inflate(2131492924, viewGroup, false));
    }
}
