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
public final class b27 extends lg9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public z17 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final d27 x;

    public b27(d27 d27Var) {
        this.x = d27Var;
        Context context = d27Var.E;
        this.d = LayoutInflater.from(context);
        this.e = x4f.d(context, 2130968868);
        this.f = x4f.d(context, 2130968877);
        this.h = x4f.d(context, 2130968874);
        this.n = x4f.d(context, 2130968873);
        this.s = context.getResources().getInteger(2131361803);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override
    public final void A(hh9 hh9Var) {
        this.x.M.values().remove(hh9Var);
    }

    public final void D(int i, View view) {
        b17 b17Var = new b17(i, view.getLayoutParams().height, view, (byte) 1);
        b17Var.setAnimationListener(new he(this, (byte) 2));
        b17Var.setDuration(this.s);
        b17Var.setInterpolator(this.w);
        view.startAnimation(b17Var);
    }

    public final Drawable E(p27 p27Var) {
        Uri uri = p27Var.f;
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
        int i = p27Var.n;
        if (i != 1) {
            if (i != 2) {
                if (p27Var.e()) {
                    return this.n;
                }
                return this.e;
            }
            return this.h;
        }
        return this.f;
    }

    public final void F() {
        f27 f27Var;
        d27 d27Var = this.x;
        ArrayList arrayList = d27Var.y;
        arrayList.clear();
        ArrayList arrayList2 = d27Var.w;
        ArrayList arrayList3 = new ArrayList();
        o27 o27Var = d27Var.r.a;
        r27.b();
        for (p27 p27Var : DesugarCollections.unmodifiableList(o27Var.b)) {
            pd3 b = d27Var.r.b(p27Var);
            if (b != null && (f27Var = (f27) b.b) != null && f27Var.d) {
                arrayList3.add(p27Var);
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
        d27 d27Var = this.x;
        ArrayList arrayList2 = d27Var.x;
        Context context = d27Var.E;
        ArrayList arrayList3 = d27Var.w;
        this.r = new z17(d27Var.r, 1);
        ArrayList arrayList4 = d27Var.s;
        boolean z = false;
        if (!arrayList4.isEmpty()) {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new z17((p27) obj, 3));
            }
        } else {
            arrayList.add(new z17(d27Var.r, 3));
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                p27 p27Var = (p27) obj2;
                if (!arrayList4.contains(p27Var)) {
                    if (!z2) {
                        d27Var.r.getClass();
                        g27 a = p27.a();
                        if (a != null) {
                            str2 = a.j();
                        } else {
                            str2 = null;
                        }
                        if (TextUtils.isEmpty(str2)) {
                            str2 = context.getString(2131689664);
                        }
                        arrayList.add(new z17(str2, 2));
                        z2 = true;
                    }
                    arrayList.add(new z17(p27Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                p27 p27Var2 = (p27) obj3;
                p27 p27Var3 = d27Var.r;
                if (p27Var3 != p27Var2) {
                    if (!z) {
                        p27Var3.getClass();
                        g27 a2 = p27.a();
                        if (a2 != null) {
                            str = a2.k();
                        } else {
                            str = null;
                        }
                        if (TextUtils.isEmpty(str)) {
                            str = context.getString(2131689665);
                        }
                        arrayList.add(new z17(str, 2));
                        z = true;
                    }
                    arrayList.add(new z17(p27Var2, 4));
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
        z17 z17Var;
        if (i == 0) {
            z17Var = this.r;
        } else {
            z17Var = (z17) this.c.get(i - 1);
        }
        return z17Var.b;
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        z17 z17Var;
        z17 z17Var2;
        boolean z;
        boolean z2;
        float f;
        float f2;
        pd3 b;
        f27 f27Var;
        float f3;
        ArrayList arrayList = this.c;
        if (i == 0) {
            z17Var = this.r;
        } else {
            z17Var = (z17) arrayList.get(i - 1);
        }
        byte b2 = z17Var.b;
        boolean z3 = true;
        if (i == 0) {
            z17Var2 = this.r;
        } else {
            z17Var2 = (z17) arrayList.get(i - 1);
        }
        d27 d27Var = this.x;
        int i2 = 0;
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 == 4) {
                        w17 w17Var = (w17) hh9Var;
                        View view = w17Var.v;
                        p27 p27Var = (p27) z17Var2.a;
                        w17Var.A = p27Var;
                        ImageView imageView = w17Var.w;
                        imageView.setVisibility(0);
                        w17Var.x.setVisibility(4);
                        b27 b27Var = w17Var.B;
                        List unmodifiableList = DesugarCollections.unmodifiableList(b27Var.x.r.v);
                        if (unmodifiableList.size() == 1 && unmodifiableList.get(0) == p27Var) {
                            f3 = w17Var.z;
                        } else {
                            f3 = 1.0f;
                        }
                        view.setAlpha(f3);
                        view.setOnClickListener(new h6(w17Var, (byte) 11));
                        imageView.setImageDrawable(b27Var.E(p27Var));
                        w17Var.y.setText(p27Var.d);
                        return;
                    }
                    vrb.a();
                    return;
                }
                d27Var.M.put(((p27) z17Var2.a).c, (v17) hh9Var);
                a27 a27Var = (a27) hh9Var;
                float f4 = a27Var.F;
                h6 h6Var = a27Var.H;
                ImageView imageView2 = a27Var.A;
                View view2 = a27Var.z;
                CheckBox checkBox = a27Var.E;
                p27 p27Var2 = (p27) z17Var2.a;
                b27 b27Var2 = a27Var.I;
                d27 d27Var2 = b27Var2.x;
                if (p27Var2 == d27Var2.r && DesugarCollections.unmodifiableList(p27Var2.v).size() > 0) {
                    Iterator it = DesugarCollections.unmodifiableList(p27Var2.v).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        p27 p27Var3 = (p27) it.next();
                        if (!d27Var2.w.contains(p27Var3)) {
                            p27Var2 = p27Var3;
                            break;
                        }
                    }
                }
                a27Var.t(p27Var2);
                imageView2.setImageDrawable(b27Var2.E(p27Var2));
                a27Var.C.setText(p27Var2.d);
                checkBox.setVisibility(0);
                boolean v = a27Var.v(p27Var2);
                if (d27Var2.y.contains(p27Var2) || ((a27Var.v(p27Var2) && DesugarCollections.unmodifiableList(d27Var2.r.v).size() < 2) || (a27Var.v(p27Var2) && ((b = d27Var2.r.b(p27Var2)) == null || ((f27Var = (f27) b.b) != null && !f27Var.c))))) {
                    z = false;
                } else {
                    z = true;
                }
                checkBox.setChecked(v);
                a27Var.B.setVisibility(4);
                imageView2.setVisibility(0);
                view2.setEnabled(z);
                checkBox.setEnabled(z);
                ImageButton imageButton = a27Var.w;
                if (!z && !v) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                imageButton.setEnabled(z2);
                MediaRouteVolumeSlider mediaRouteVolumeSlider = a27Var.x;
                if (!z && !v) {
                    z3 = false;
                }
                mediaRouteVolumeSlider.setEnabled(z3);
                view2.setOnClickListener(h6Var);
                checkBox.setOnClickListener(h6Var);
                RelativeLayout relativeLayout = a27Var.D;
                if (v && !a27Var.v.e()) {
                    i2 = a27Var.G;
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
            ((y17) hh9Var).v.setText(z17Var2.a.toString());
            return;
        }
        d27Var.M.put(((p27) z17Var2.a).c, (v17) hh9Var);
        x17 x17Var = (x17) hh9Var;
        View view3 = x17Var.a;
        d27 d27Var3 = x17Var.B.x;
        if (d27Var3.j0 && DesugarCollections.unmodifiableList(d27Var3.r.v).size() > 1) {
            i2 = x17Var.A;
        }
        ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
        layoutParams2.height = i2;
        view3.setLayoutParams(layoutParams2);
        p27 p27Var4 = (p27) z17Var2.a;
        x17Var.t(p27Var4);
        x17Var.z.setText(p27Var4.d);
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return new w17(this, layoutInflater.inflate(2131492923, viewGroup, false));
                    }
                    vrb.a();
                    return null;
                }
                return new a27(this, layoutInflater.inflate(2131492927, viewGroup, false));
            }
            return new y17(layoutInflater.inflate(2131492925, viewGroup, false));
        }
        return new x17(this, layoutInflater.inflate(2131492924, viewGroup, false));
    }
}
