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
public final class qz6 extends rc9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public oz6 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final sz6 x;

    public qz6(sz6 sz6Var) {
        this.x = sz6Var;
        Context context = sz6Var.E;
        this.d = LayoutInflater.from(context);
        this.e = i0f.d(context, 2130968868);
        this.f = i0f.d(context, 2130968877);
        this.h = i0f.d(context, 2130968874);
        this.n = i0f.d(context, 2130968873);
        this.s = context.getResources().getInteger(2131361803);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override
    public final void A(od9 od9Var) {
        this.x.M.values().remove(od9Var);
    }

    public final void D(int i, View view) {
        qy6 qy6Var = new qy6(i, view.getLayoutParams().height, view, (byte) 1);
        qy6Var.setAnimationListener(new td(this, (byte) 2));
        qy6Var.setDuration(this.s);
        qy6Var.setInterpolator(this.w);
        view.startAnimation(qy6Var);
    }

    public final Drawable E(f07 f07Var) {
        Uri uri = f07Var.f;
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
        int i = f07Var.n;
        if (i != 1) {
            if (i != 2) {
                if (f07Var.e()) {
                    return this.n;
                }
                return this.e;
            }
            return this.h;
        }
        return this.f;
    }

    public final void F() {
        uz6 uz6Var;
        sz6 sz6Var = this.x;
        ArrayList arrayList = sz6Var.y;
        arrayList.clear();
        ArrayList arrayList2 = sz6Var.w;
        ArrayList arrayList3 = new ArrayList();
        e07 e07Var = sz6Var.r.a;
        h07.b();
        for (f07 f07Var : DesugarCollections.unmodifiableList(e07Var.b)) {
            nz3 b = sz6Var.r.b(f07Var);
            if (b != null && (uz6Var = (uz6) b.b) != null && uz6Var.d) {
                arrayList3.add(f07Var);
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
        sz6 sz6Var = this.x;
        ArrayList arrayList2 = sz6Var.x;
        Context context = sz6Var.E;
        ArrayList arrayList3 = sz6Var.w;
        this.r = new oz6(sz6Var.r, 1);
        ArrayList arrayList4 = sz6Var.s;
        boolean z = false;
        if (!arrayList4.isEmpty()) {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new oz6((f07) obj, 3));
            }
        } else {
            arrayList.add(new oz6(sz6Var.r, 3));
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                f07 f07Var = (f07) obj2;
                if (!arrayList4.contains(f07Var)) {
                    if (!z2) {
                        sz6Var.r.getClass();
                        vz6 a = f07.a();
                        if (a != null) {
                            str2 = a.j();
                        } else {
                            str2 = null;
                        }
                        if (TextUtils.isEmpty(str2)) {
                            str2 = context.getString(2131689664);
                        }
                        arrayList.add(new oz6(str2, 2));
                        z2 = true;
                    }
                    arrayList.add(new oz6(f07Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                f07 f07Var2 = (f07) obj3;
                f07 f07Var3 = sz6Var.r;
                if (f07Var3 != f07Var2) {
                    if (!z) {
                        f07Var3.getClass();
                        vz6 a2 = f07.a();
                        if (a2 != null) {
                            str = a2.k();
                        } else {
                            str = null;
                        }
                        if (TextUtils.isEmpty(str)) {
                            str = context.getString(2131689665);
                        }
                        arrayList.add(new oz6(str, 2));
                        z = true;
                    }
                    arrayList.add(new oz6(f07Var2, 4));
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
        oz6 oz6Var;
        if (i == 0) {
            oz6Var = this.r;
        } else {
            oz6Var = (oz6) this.c.get(i - 1);
        }
        return oz6Var.b;
    }

    @Override
    public final void t(od9 od9Var, int i) {
        oz6 oz6Var;
        oz6 oz6Var2;
        boolean z;
        boolean z2;
        float f;
        float f2;
        nz3 b;
        uz6 uz6Var;
        float f3;
        ArrayList arrayList = this.c;
        if (i == 0) {
            oz6Var = this.r;
        } else {
            oz6Var = (oz6) arrayList.get(i - 1);
        }
        byte b2 = oz6Var.b;
        boolean z3 = true;
        if (i == 0) {
            oz6Var2 = this.r;
        } else {
            oz6Var2 = (oz6) arrayList.get(i - 1);
        }
        sz6 sz6Var = this.x;
        int i2 = 0;
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 == 4) {
                        lz6 lz6Var = (lz6) od9Var;
                        View view = lz6Var.v;
                        f07 f07Var = (f07) oz6Var2.a;
                        lz6Var.A = f07Var;
                        ImageView imageView = lz6Var.w;
                        imageView.setVisibility(0);
                        lz6Var.x.setVisibility(4);
                        qz6 qz6Var = lz6Var.B;
                        List unmodifiableList = DesugarCollections.unmodifiableList(qz6Var.x.r.v);
                        if (unmodifiableList.size() == 1 && unmodifiableList.get(0) == f07Var) {
                            f3 = lz6Var.z;
                        } else {
                            f3 = 1.0f;
                        }
                        view.setAlpha(f3);
                        view.setOnClickListener(new g6(lz6Var, (byte) 11));
                        imageView.setImageDrawable(qz6Var.E(f07Var));
                        lz6Var.y.setText(f07Var.d);
                        return;
                    }
                    jnb.c();
                    return;
                }
                sz6Var.M.put(((f07) oz6Var2.a).c, (kz6) od9Var);
                pz6 pz6Var = (pz6) od9Var;
                float f4 = pz6Var.F;
                g6 g6Var = pz6Var.H;
                ImageView imageView2 = pz6Var.A;
                View view2 = pz6Var.z;
                CheckBox checkBox = pz6Var.E;
                f07 f07Var2 = (f07) oz6Var2.a;
                qz6 qz6Var2 = pz6Var.I;
                sz6 sz6Var2 = qz6Var2.x;
                if (f07Var2 == sz6Var2.r && DesugarCollections.unmodifiableList(f07Var2.v).size() > 0) {
                    Iterator it = DesugarCollections.unmodifiableList(f07Var2.v).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        f07 f07Var3 = (f07) it.next();
                        if (!sz6Var2.w.contains(f07Var3)) {
                            f07Var2 = f07Var3;
                            break;
                        }
                    }
                }
                pz6Var.t(f07Var2);
                imageView2.setImageDrawable(qz6Var2.E(f07Var2));
                pz6Var.C.setText(f07Var2.d);
                checkBox.setVisibility(0);
                boolean v = pz6Var.v(f07Var2);
                if (sz6Var2.y.contains(f07Var2) || ((pz6Var.v(f07Var2) && DesugarCollections.unmodifiableList(sz6Var2.r.v).size() < 2) || (pz6Var.v(f07Var2) && ((b = sz6Var2.r.b(f07Var2)) == null || ((uz6Var = (uz6) b.b) != null && !uz6Var.c))))) {
                    z = false;
                } else {
                    z = true;
                }
                checkBox.setChecked(v);
                pz6Var.B.setVisibility(4);
                imageView2.setVisibility(0);
                view2.setEnabled(z);
                checkBox.setEnabled(z);
                ImageButton imageButton = pz6Var.w;
                if (!z && !v) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                imageButton.setEnabled(z2);
                MediaRouteVolumeSlider mediaRouteVolumeSlider = pz6Var.x;
                if (!z && !v) {
                    z3 = false;
                }
                mediaRouteVolumeSlider.setEnabled(z3);
                view2.setOnClickListener(g6Var);
                checkBox.setOnClickListener(g6Var);
                RelativeLayout relativeLayout = pz6Var.D;
                if (v && !pz6Var.v.e()) {
                    i2 = pz6Var.G;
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
            ((nz6) od9Var).v.setText(oz6Var2.a.toString());
            return;
        }
        sz6Var.M.put(((f07) oz6Var2.a).c, (kz6) od9Var);
        mz6 mz6Var = (mz6) od9Var;
        View view3 = mz6Var.a;
        sz6 sz6Var3 = mz6Var.B.x;
        if (sz6Var3.j0 && DesugarCollections.unmodifiableList(sz6Var3.r.v).size() > 1) {
            i2 = mz6Var.A;
        }
        ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
        layoutParams2.height = i2;
        view3.setLayoutParams(layoutParams2);
        f07 f07Var4 = (f07) oz6Var2.a;
        mz6Var.t(f07Var4);
        mz6Var.z.setText(f07Var4.d);
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return new lz6(this, layoutInflater.inflate(2131492923, viewGroup, false));
                    }
                    jnb.c();
                    return null;
                }
                return new pz6(this, layoutInflater.inflate(2131492927, viewGroup, false));
            }
            return new nz6(layoutInflater.inflate(2131492925, viewGroup, false));
        }
        return new mz6(this, layoutInflater.inflate(2131492924, viewGroup, false));
    }
}
