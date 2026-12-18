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
public final class t77 extends gn9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public r77 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final v77 x;

    public t77(v77 v77Var) {
        this.x = v77Var;
        Context context = v77Var.H;
        this.d = LayoutInflater.from(context);
        this.e = nff.d(context, 2130968868);
        this.f = nff.d(context, 2130968877);
        this.h = nff.d(context, 2130968874);
        this.n = nff.d(context, 2130968873);
        this.s = context.getResources().getInteger(2131361803);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override
    public final void A(co9 co9Var) {
        this.x.P.values().remove(co9Var);
    }

    public final void D(int i, View view) {
        t67 t67Var = new t67(i, view.getLayoutParams().height, view, (byte) 1);
        t67Var.setAnimationListener(new ie(this, (byte) 2));
        t67Var.setDuration(this.s);
        t67Var.setInterpolator(this.w);
        view.startAnimation(t67Var);
    }

    public final Drawable E(h87 h87Var) {
        Uri uri = h87Var.f;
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
        int i = h87Var.n;
        if (i != 1) {
            if (i != 2) {
                if (h87Var.e()) {
                    return this.n;
                }
                return this.e;
            }
            return this.h;
        }
        return this.f;
    }

    public final void F() {
        x77 x77Var;
        v77 v77Var = this.x;
        ArrayList arrayList = v77Var.y;
        arrayList.clear();
        ArrayList arrayList2 = v77Var.w;
        ArrayList arrayList3 = new ArrayList();
        g87 g87Var = v77Var.r.a;
        j87.b();
        for (h87 h87Var : DesugarCollections.unmodifiableList(g87Var.b)) {
            ah3 b = v77Var.r.b(h87Var);
            if (b != null && (x77Var = (x77) b.a) != null && x77Var.d) {
                arrayList3.add(h87Var);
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
        v77 v77Var = this.x;
        ArrayList arrayList2 = v77Var.x;
        Context context = v77Var.H;
        ArrayList arrayList3 = v77Var.w;
        this.r = new r77(v77Var.r, 1);
        ArrayList arrayList4 = v77Var.s;
        boolean z = false;
        if (!arrayList4.isEmpty()) {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new r77((h87) obj, 3));
            }
        } else {
            arrayList.add(new r77(v77Var.r, 3));
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                h87 h87Var = (h87) obj2;
                if (!arrayList4.contains(h87Var)) {
                    if (!z2) {
                        v77Var.r.getClass();
                        y77 a = h87.a();
                        if (a != null) {
                            str2 = a.j();
                        } else {
                            str2 = null;
                        }
                        if (TextUtils.isEmpty(str2)) {
                            str2 = context.getString(2131689664);
                        }
                        arrayList.add(new r77(str2, 2));
                        z2 = true;
                    }
                    arrayList.add(new r77(h87Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                h87 h87Var2 = (h87) obj3;
                h87 h87Var3 = v77Var.r;
                if (h87Var3 != h87Var2) {
                    if (!z) {
                        h87Var3.getClass();
                        y77 a2 = h87.a();
                        if (a2 != null) {
                            str = a2.k();
                        } else {
                            str = null;
                        }
                        if (TextUtils.isEmpty(str)) {
                            str = context.getString(2131689665);
                        }
                        arrayList.add(new r77(str, 2));
                        z = true;
                    }
                    arrayList.add(new r77(h87Var2, 4));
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
        r77 r77Var;
        if (i == 0) {
            r77Var = this.r;
        } else {
            r77Var = (r77) this.c.get(i - 1);
        }
        return r77Var.b;
    }

    @Override
    public final void t(co9 co9Var, int i) {
        r77 r77Var;
        r77 r77Var2;
        boolean z;
        boolean z2;
        float f;
        float f2;
        ah3 b;
        x77 x77Var;
        float f3;
        ArrayList arrayList = this.c;
        if (i == 0) {
            r77Var = this.r;
        } else {
            r77Var = (r77) arrayList.get(i - 1);
        }
        byte b2 = r77Var.b;
        boolean z3 = true;
        if (i == 0) {
            r77Var2 = this.r;
        } else {
            r77Var2 = (r77) arrayList.get(i - 1);
        }
        v77 v77Var = this.x;
        int i2 = 0;
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 == 4) {
                        o77 o77Var = (o77) co9Var;
                        View view = o77Var.v;
                        h87 h87Var = (h87) r77Var2.a;
                        o77Var.A = h87Var;
                        ImageView imageView = o77Var.w;
                        imageView.setVisibility(0);
                        o77Var.x.setVisibility(4);
                        t77 t77Var = o77Var.B;
                        List unmodifiableList = DesugarCollections.unmodifiableList(t77Var.x.r.v);
                        if (unmodifiableList.size() == 1 && unmodifiableList.get(0) == h87Var) {
                            f3 = o77Var.z;
                        } else {
                            f3 = 1.0f;
                        }
                        view.setAlpha(f3);
                        view.setOnClickListener(new h6(o77Var, (byte) 11));
                        imageView.setImageDrawable(t77Var.E(h87Var));
                        o77Var.y.setText(h87Var.d);
                        return;
                    }
                    wzb.a();
                    return;
                }
                v77Var.P.put(((h87) r77Var2.a).c, (n77) co9Var);
                s77 s77Var = (s77) co9Var;
                float f4 = s77Var.F;
                h6 h6Var = s77Var.H;
                ImageView imageView2 = s77Var.A;
                View view2 = s77Var.z;
                CheckBox checkBox = s77Var.E;
                h87 h87Var2 = (h87) r77Var2.a;
                t77 t77Var2 = s77Var.I;
                v77 v77Var2 = t77Var2.x;
                if (h87Var2 == v77Var2.r && DesugarCollections.unmodifiableList(h87Var2.v).size() > 0) {
                    Iterator it = DesugarCollections.unmodifiableList(h87Var2.v).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        h87 h87Var3 = (h87) it.next();
                        if (!v77Var2.w.contains(h87Var3)) {
                            h87Var2 = h87Var3;
                            break;
                        }
                    }
                }
                s77Var.t(h87Var2);
                imageView2.setImageDrawable(t77Var2.E(h87Var2));
                s77Var.C.setText(h87Var2.d);
                checkBox.setVisibility(0);
                boolean v = s77Var.v(h87Var2);
                if (v77Var2.y.contains(h87Var2) || ((s77Var.v(h87Var2) && DesugarCollections.unmodifiableList(v77Var2.r.v).size() < 2) || (s77Var.v(h87Var2) && ((b = v77Var2.r.b(h87Var2)) == null || ((x77Var = (x77) b.a) != null && !x77Var.c))))) {
                    z = false;
                } else {
                    z = true;
                }
                checkBox.setChecked(v);
                s77Var.B.setVisibility(4);
                imageView2.setVisibility(0);
                view2.setEnabled(z);
                checkBox.setEnabled(z);
                ImageButton imageButton = s77Var.w;
                if (!z && !v) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                imageButton.setEnabled(z2);
                MediaRouteVolumeSlider mediaRouteVolumeSlider = s77Var.x;
                if (!z && !v) {
                    z3 = false;
                }
                mediaRouteVolumeSlider.setEnabled(z3);
                view2.setOnClickListener(h6Var);
                checkBox.setOnClickListener(h6Var);
                RelativeLayout relativeLayout = s77Var.D;
                if (v && !s77Var.v.e()) {
                    i2 = s77Var.G;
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
            ((q77) co9Var).v.setText(r77Var2.a.toString());
            return;
        }
        v77Var.P.put(((h87) r77Var2.a).c, (n77) co9Var);
        p77 p77Var = (p77) co9Var;
        View view3 = p77Var.a;
        v77 v77Var3 = p77Var.B.x;
        if (v77Var3.m0 && DesugarCollections.unmodifiableList(v77Var3.r.v).size() > 1) {
            i2 = p77Var.A;
        }
        ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
        layoutParams2.height = i2;
        view3.setLayoutParams(layoutParams2);
        h87 h87Var4 = (h87) r77Var2.a;
        p77Var.t(h87Var4);
        p77Var.z.setText(h87Var4.d);
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return new o77(this, layoutInflater.inflate(2131492923, viewGroup, false));
                    }
                    wzb.a();
                    return null;
                }
                return new s77(this, layoutInflater.inflate(2131492927, viewGroup, false));
            }
            return new q77(layoutInflater.inflate(2131492925, viewGroup, false));
        }
        return new p77(this, layoutInflater.inflate(2131492924, viewGroup, false));
    }
}
