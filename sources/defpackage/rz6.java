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
public final class rz6 extends sc9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public pz6 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final tz6 x;

    public rz6(tz6 tz6Var) {
        this.x = tz6Var;
        Context context = tz6Var.E;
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
    public final void A(pd9 pd9Var) {
        this.x.M.values().remove(pd9Var);
    }

    public final void D(int i, View view) {
        ry6 ry6Var = new ry6(i, view.getLayoutParams().height, view, (byte) 1);
        ry6Var.setAnimationListener(new ud(this, (byte) 2));
        ry6Var.setDuration(this.s);
        ry6Var.setInterpolator(this.w);
        view.startAnimation(ry6Var);
    }

    public final Drawable E(g07 g07Var) {
        Uri uri = g07Var.f;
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
        int i = g07Var.n;
        if (i != 1) {
            if (i != 2) {
                if (g07Var.e()) {
                    return this.n;
                }
                return this.e;
            }
            return this.h;
        }
        return this.f;
    }

    public final void F() {
        vz6 vz6Var;
        tz6 tz6Var = this.x;
        ArrayList arrayList = tz6Var.y;
        arrayList.clear();
        ArrayList arrayList2 = tz6Var.w;
        ArrayList arrayList3 = new ArrayList();
        f07 f07Var = tz6Var.r.a;
        i07.b();
        for (g07 g07Var : DesugarCollections.unmodifiableList(f07Var.b)) {
            oz3 b = tz6Var.r.b(g07Var);
            if (b != null && (vz6Var = (vz6) b.b) != null && vz6Var.d) {
                arrayList3.add(g07Var);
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
        tz6 tz6Var = this.x;
        ArrayList arrayList2 = tz6Var.x;
        Context context = tz6Var.E;
        ArrayList arrayList3 = tz6Var.w;
        this.r = new pz6(tz6Var.r, 1);
        ArrayList arrayList4 = tz6Var.s;
        boolean z = false;
        if (!arrayList4.isEmpty()) {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new pz6((g07) obj, 3));
            }
        } else {
            arrayList.add(new pz6(tz6Var.r, 3));
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                g07 g07Var = (g07) obj2;
                if (!arrayList4.contains(g07Var)) {
                    if (!z2) {
                        tz6Var.r.getClass();
                        wz6 a = g07.a();
                        if (a != null) {
                            str2 = a.j();
                        } else {
                            str2 = null;
                        }
                        if (TextUtils.isEmpty(str2)) {
                            str2 = context.getString(2131689664);
                        }
                        arrayList.add(new pz6(str2, 2));
                        z2 = true;
                    }
                    arrayList.add(new pz6(g07Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                g07 g07Var2 = (g07) obj3;
                g07 g07Var3 = tz6Var.r;
                if (g07Var3 != g07Var2) {
                    if (!z) {
                        g07Var3.getClass();
                        wz6 a2 = g07.a();
                        if (a2 != null) {
                            str = a2.k();
                        } else {
                            str = null;
                        }
                        if (TextUtils.isEmpty(str)) {
                            str = context.getString(2131689665);
                        }
                        arrayList.add(new pz6(str, 2));
                        z = true;
                    }
                    arrayList.add(new pz6(g07Var2, 4));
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
        pz6 pz6Var;
        if (i == 0) {
            pz6Var = this.r;
        } else {
            pz6Var = (pz6) this.c.get(i - 1);
        }
        return pz6Var.b;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        pz6 pz6Var;
        pz6 pz6Var2;
        boolean z;
        boolean z2;
        float f;
        float f2;
        oz3 b;
        vz6 vz6Var;
        float f3;
        ArrayList arrayList = this.c;
        if (i == 0) {
            pz6Var = this.r;
        } else {
            pz6Var = (pz6) arrayList.get(i - 1);
        }
        byte b2 = pz6Var.b;
        boolean z3 = true;
        if (i == 0) {
            pz6Var2 = this.r;
        } else {
            pz6Var2 = (pz6) arrayList.get(i - 1);
        }
        tz6 tz6Var = this.x;
        int i2 = 0;
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 == 4) {
                        mz6 mz6Var = (mz6) pd9Var;
                        View view = mz6Var.v;
                        g07 g07Var = (g07) pz6Var2.a;
                        mz6Var.A = g07Var;
                        ImageView imageView = mz6Var.w;
                        imageView.setVisibility(0);
                        mz6Var.x.setVisibility(4);
                        rz6 rz6Var = mz6Var.B;
                        List unmodifiableList = DesugarCollections.unmodifiableList(rz6Var.x.r.v);
                        if (unmodifiableList.size() == 1 && unmodifiableList.get(0) == g07Var) {
                            f3 = mz6Var.z;
                        } else {
                            f3 = 1.0f;
                        }
                        view.setAlpha(f3);
                        view.setOnClickListener(new g6(mz6Var, (byte) 11));
                        imageView.setImageDrawable(rz6Var.E(g07Var));
                        mz6Var.y.setText(g07Var.d);
                        return;
                    }
                    knb.c();
                    return;
                }
                tz6Var.M.put(((g07) pz6Var2.a).c, (lz6) pd9Var);
                qz6 qz6Var = (qz6) pd9Var;
                float f4 = qz6Var.F;
                g6 g6Var = qz6Var.H;
                ImageView imageView2 = qz6Var.A;
                View view2 = qz6Var.z;
                CheckBox checkBox = qz6Var.E;
                g07 g07Var2 = (g07) pz6Var2.a;
                rz6 rz6Var2 = qz6Var.I;
                tz6 tz6Var2 = rz6Var2.x;
                if (g07Var2 == tz6Var2.r && DesugarCollections.unmodifiableList(g07Var2.v).size() > 0) {
                    Iterator it = DesugarCollections.unmodifiableList(g07Var2.v).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        g07 g07Var3 = (g07) it.next();
                        if (!tz6Var2.w.contains(g07Var3)) {
                            g07Var2 = g07Var3;
                            break;
                        }
                    }
                }
                qz6Var.t(g07Var2);
                imageView2.setImageDrawable(rz6Var2.E(g07Var2));
                qz6Var.C.setText(g07Var2.d);
                checkBox.setVisibility(0);
                boolean v = qz6Var.v(g07Var2);
                if (tz6Var2.y.contains(g07Var2) || ((qz6Var.v(g07Var2) && DesugarCollections.unmodifiableList(tz6Var2.r.v).size() < 2) || (qz6Var.v(g07Var2) && ((b = tz6Var2.r.b(g07Var2)) == null || ((vz6Var = (vz6) b.b) != null && !vz6Var.c))))) {
                    z = false;
                } else {
                    z = true;
                }
                checkBox.setChecked(v);
                qz6Var.B.setVisibility(4);
                imageView2.setVisibility(0);
                view2.setEnabled(z);
                checkBox.setEnabled(z);
                ImageButton imageButton = qz6Var.w;
                if (!z && !v) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                imageButton.setEnabled(z2);
                MediaRouteVolumeSlider mediaRouteVolumeSlider = qz6Var.x;
                if (!z && !v) {
                    z3 = false;
                }
                mediaRouteVolumeSlider.setEnabled(z3);
                view2.setOnClickListener(g6Var);
                checkBox.setOnClickListener(g6Var);
                RelativeLayout relativeLayout = qz6Var.D;
                if (v && !qz6Var.v.e()) {
                    i2 = qz6Var.G;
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
            ((oz6) pd9Var).v.setText(pz6Var2.a.toString());
            return;
        }
        tz6Var.M.put(((g07) pz6Var2.a).c, (lz6) pd9Var);
        nz6 nz6Var = (nz6) pd9Var;
        View view3 = nz6Var.a;
        tz6 tz6Var3 = nz6Var.B.x;
        if (tz6Var3.j0 && DesugarCollections.unmodifiableList(tz6Var3.r.v).size() > 1) {
            i2 = nz6Var.A;
        }
        ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
        layoutParams2.height = i2;
        view3.setLayoutParams(layoutParams2);
        g07 g07Var4 = (g07) pz6Var2.a;
        nz6Var.t(g07Var4);
        nz6Var.z.setText(g07Var4.d);
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return new mz6(this, layoutInflater.inflate(2131492923, viewGroup, false));
                    }
                    knb.c();
                    return null;
                }
                return new qz6(this, layoutInflater.inflate(2131492927, viewGroup, false));
            }
            return new oz6(layoutInflater.inflate(2131492925, viewGroup, false));
        }
        return new nz6(this, layoutInflater.inflate(2131492924, viewGroup, false));
    }
}
