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
public final class b17 extends df9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public z07 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final d17 x;

    public b17(d17 d17Var) {
        this.x = d17Var;
        Context context = d17Var.E;
        this.d = LayoutInflater.from(context);
        this.e = p2f.d(context, 2130968868);
        this.f = p2f.d(context, 2130968877);
        this.h = p2f.d(context, 2130968874);
        this.n = p2f.d(context, 2130968873);
        this.s = context.getResources().getInteger(2131361803);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override
    public final void A(zf9 zf9Var) {
        this.x.M.values().remove(zf9Var);
    }

    public final void D(int i, View view) {
        b07 b07Var = new b07(i, view.getLayoutParams().height, view, (byte) 1);
        b07Var.setAnimationListener(new ge(this, (byte) 2));
        b07Var.setDuration(this.s);
        b07Var.setInterpolator(this.w);
        view.startAnimation(b07Var);
    }

    public final Drawable E(p17 p17Var) {
        Uri uri = p17Var.f;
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
        int i = p17Var.n;
        if (i != 1) {
            if (i != 2) {
                if (p17Var.e()) {
                    return this.n;
                }
                return this.e;
            }
            return this.h;
        }
        return this.f;
    }

    public final void F() {
        f17 f17Var;
        d17 d17Var = this.x;
        ArrayList arrayList = d17Var.y;
        arrayList.clear();
        ArrayList arrayList2 = d17Var.w;
        ArrayList arrayList3 = new ArrayList();
        o17 o17Var = d17Var.r.a;
        r17.b();
        for (p17 p17Var : DesugarCollections.unmodifiableList(o17Var.b)) {
            w64 b = d17Var.r.b(p17Var);
            if (b != null && (f17Var = (f17) b.b) != null && f17Var.d) {
                arrayList3.add(p17Var);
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
        d17 d17Var = this.x;
        ArrayList arrayList2 = d17Var.x;
        Context context = d17Var.E;
        ArrayList arrayList3 = d17Var.w;
        this.r = new z07(d17Var.r, 1);
        ArrayList arrayList4 = d17Var.s;
        boolean z = false;
        if (!arrayList4.isEmpty()) {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new z07((p17) obj, 3));
            }
        } else {
            arrayList.add(new z07(d17Var.r, 3));
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                p17 p17Var = (p17) obj2;
                if (!arrayList4.contains(p17Var)) {
                    if (!z2) {
                        d17Var.r.getClass();
                        g17 a = p17.a();
                        if (a != null) {
                            str2 = a.j();
                        } else {
                            str2 = null;
                        }
                        if (TextUtils.isEmpty(str2)) {
                            str2 = context.getString(2131689664);
                        }
                        arrayList.add(new z07(str2, 2));
                        z2 = true;
                    }
                    arrayList.add(new z07(p17Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                p17 p17Var2 = (p17) obj3;
                p17 p17Var3 = d17Var.r;
                if (p17Var3 != p17Var2) {
                    if (!z) {
                        p17Var3.getClass();
                        g17 a2 = p17.a();
                        if (a2 != null) {
                            str = a2.k();
                        } else {
                            str = null;
                        }
                        if (TextUtils.isEmpty(str)) {
                            str = context.getString(2131689665);
                        }
                        arrayList.add(new z07(str, 2));
                        z = true;
                    }
                    arrayList.add(new z07(p17Var2, 4));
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
        z07 z07Var;
        if (i == 0) {
            z07Var = this.r;
        } else {
            z07Var = (z07) this.c.get(i - 1);
        }
        return z07Var.b;
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        z07 z07Var;
        z07 z07Var2;
        boolean z;
        boolean z2;
        float f;
        float f2;
        w64 b;
        f17 f17Var;
        float f3;
        ArrayList arrayList = this.c;
        if (i == 0) {
            z07Var = this.r;
        } else {
            z07Var = (z07) arrayList.get(i - 1);
        }
        byte b2 = z07Var.b;
        boolean z3 = true;
        if (i == 0) {
            z07Var2 = this.r;
        } else {
            z07Var2 = (z07) arrayList.get(i - 1);
        }
        d17 d17Var = this.x;
        int i2 = 0;
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 == 4) {
                        w07 w07Var = (w07) zf9Var;
                        View view = w07Var.v;
                        p17 p17Var = (p17) z07Var2.a;
                        w07Var.A = p17Var;
                        ImageView imageView = w07Var.w;
                        imageView.setVisibility(0);
                        w07Var.x.setVisibility(4);
                        b17 b17Var = w07Var.B;
                        List unmodifiableList = DesugarCollections.unmodifiableList(b17Var.x.r.v);
                        if (unmodifiableList.size() == 1 && unmodifiableList.get(0) == p17Var) {
                            f3 = w07Var.z;
                        } else {
                            f3 = 1.0f;
                        }
                        view.setAlpha(f3);
                        view.setOnClickListener(new h6(w07Var, (byte) 11));
                        imageView.setImageDrawable(b17Var.E(p17Var));
                        w07Var.y.setText(p17Var.d);
                        return;
                    }
                    xpb.b();
                    return;
                }
                d17Var.M.put(((p17) z07Var2.a).c, (v07) zf9Var);
                a17 a17Var = (a17) zf9Var;
                float f4 = a17Var.F;
                h6 h6Var = a17Var.H;
                ImageView imageView2 = a17Var.A;
                View view2 = a17Var.z;
                CheckBox checkBox = a17Var.E;
                p17 p17Var2 = (p17) z07Var2.a;
                b17 b17Var2 = a17Var.I;
                d17 d17Var2 = b17Var2.x;
                if (p17Var2 == d17Var2.r && DesugarCollections.unmodifiableList(p17Var2.v).size() > 0) {
                    Iterator it = DesugarCollections.unmodifiableList(p17Var2.v).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        p17 p17Var3 = (p17) it.next();
                        if (!d17Var2.w.contains(p17Var3)) {
                            p17Var2 = p17Var3;
                            break;
                        }
                    }
                }
                a17Var.t(p17Var2);
                imageView2.setImageDrawable(b17Var2.E(p17Var2));
                a17Var.C.setText(p17Var2.d);
                checkBox.setVisibility(0);
                boolean v = a17Var.v(p17Var2);
                if (d17Var2.y.contains(p17Var2) || ((a17Var.v(p17Var2) && DesugarCollections.unmodifiableList(d17Var2.r.v).size() < 2) || (a17Var.v(p17Var2) && ((b = d17Var2.r.b(p17Var2)) == null || ((f17Var = (f17) b.b) != null && !f17Var.c))))) {
                    z = false;
                } else {
                    z = true;
                }
                checkBox.setChecked(v);
                a17Var.B.setVisibility(4);
                imageView2.setVisibility(0);
                view2.setEnabled(z);
                checkBox.setEnabled(z);
                ImageButton imageButton = a17Var.w;
                if (!z && !v) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                imageButton.setEnabled(z2);
                MediaRouteVolumeSlider mediaRouteVolumeSlider = a17Var.x;
                if (!z && !v) {
                    z3 = false;
                }
                mediaRouteVolumeSlider.setEnabled(z3);
                view2.setOnClickListener(h6Var);
                checkBox.setOnClickListener(h6Var);
                RelativeLayout relativeLayout = a17Var.D;
                if (v && !a17Var.v.e()) {
                    i2 = a17Var.G;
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
            ((y07) zf9Var).v.setText(z07Var2.a.toString());
            return;
        }
        d17Var.M.put(((p17) z07Var2.a).c, (v07) zf9Var);
        x07 x07Var = (x07) zf9Var;
        View view3 = x07Var.a;
        d17 d17Var3 = x07Var.B.x;
        if (d17Var3.j0 && DesugarCollections.unmodifiableList(d17Var3.r.v).size() > 1) {
            i2 = x07Var.A;
        }
        ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
        layoutParams2.height = i2;
        view3.setLayoutParams(layoutParams2);
        p17 p17Var4 = (p17) z07Var2.a;
        x07Var.t(p17Var4);
        x07Var.z.setText(p17Var4.d);
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return new w07(this, layoutInflater.inflate(2131492923, viewGroup, false));
                    }
                    xpb.b();
                    return null;
                }
                return new a17(this, layoutInflater.inflate(2131492927, viewGroup, false));
            }
            return new y07(layoutInflater.inflate(2131492925, viewGroup, false));
        }
        return new x07(this, layoutInflater.inflate(2131492924, viewGroup, false));
    }
}
