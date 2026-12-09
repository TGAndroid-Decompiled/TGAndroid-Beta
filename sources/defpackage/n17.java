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
public final class n17 extends mf9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public l17 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final p17 x;

    public n17(p17 p17Var) {
        this.x = p17Var;
        Context context = p17Var.E;
        this.d = LayoutInflater.from(context);
        this.e = y2f.d(context, 2130968868);
        this.f = y2f.d(context, 2130968877);
        this.h = y2f.d(context, 2130968874);
        this.n = y2f.d(context, 2130968873);
        this.s = context.getResources().getInteger(2131361803);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override
    public final void A(ig9 ig9Var) {
        this.x.M.values().remove(ig9Var);
    }

    public final void D(int i, View view) {
        n07 n07Var = new n07(i, view.getLayoutParams().height, view, (byte) 1);
        n07Var.setAnimationListener(new he(this, (byte) 2));
        n07Var.setDuration(this.s);
        n07Var.setInterpolator(this.w);
        view.startAnimation(n07Var);
    }

    public final Drawable E(b27 b27Var) {
        Uri uri = b27Var.f;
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
        int i = b27Var.n;
        if (i != 1) {
            if (i != 2) {
                if (b27Var.e()) {
                    return this.n;
                }
                return this.e;
            }
            return this.h;
        }
        return this.f;
    }

    public final void F() {
        r17 r17Var;
        p17 p17Var = this.x;
        ArrayList arrayList = p17Var.y;
        arrayList.clear();
        ArrayList arrayList2 = p17Var.w;
        ArrayList arrayList3 = new ArrayList();
        a27 a27Var = p17Var.r.a;
        d27.b();
        for (b27 b27Var : DesugarCollections.unmodifiableList(a27Var.b)) {
            tm4 b = p17Var.r.b(b27Var);
            if (b != null && (r17Var = (r17) b.b) != null && r17Var.d) {
                arrayList3.add(b27Var);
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
        p17 p17Var = this.x;
        ArrayList arrayList2 = p17Var.x;
        Context context = p17Var.E;
        ArrayList arrayList3 = p17Var.w;
        this.r = new l17(p17Var.r, 1);
        ArrayList arrayList4 = p17Var.s;
        boolean z = false;
        if (!arrayList4.isEmpty()) {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new l17((b27) obj, 3));
            }
        } else {
            arrayList.add(new l17(p17Var.r, 3));
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                b27 b27Var = (b27) obj2;
                if (!arrayList4.contains(b27Var)) {
                    if (!z2) {
                        p17Var.r.getClass();
                        s17 a = b27.a();
                        if (a != null) {
                            str2 = a.j();
                        } else {
                            str2 = null;
                        }
                        if (TextUtils.isEmpty(str2)) {
                            str2 = context.getString(2131689664);
                        }
                        arrayList.add(new l17(str2, 2));
                        z2 = true;
                    }
                    arrayList.add(new l17(b27Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                b27 b27Var2 = (b27) obj3;
                b27 b27Var3 = p17Var.r;
                if (b27Var3 != b27Var2) {
                    if (!z) {
                        b27Var3.getClass();
                        s17 a2 = b27.a();
                        if (a2 != null) {
                            str = a2.k();
                        } else {
                            str = null;
                        }
                        if (TextUtils.isEmpty(str)) {
                            str = context.getString(2131689665);
                        }
                        arrayList.add(new l17(str, 2));
                        z = true;
                    }
                    arrayList.add(new l17(b27Var2, 4));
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
        l17 l17Var;
        if (i == 0) {
            l17Var = this.r;
        } else {
            l17Var = (l17) this.c.get(i - 1);
        }
        return l17Var.b;
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        l17 l17Var;
        l17 l17Var2;
        boolean z;
        boolean z2;
        float f;
        float f2;
        tm4 b;
        r17 r17Var;
        float f3;
        ArrayList arrayList = this.c;
        if (i == 0) {
            l17Var = this.r;
        } else {
            l17Var = (l17) arrayList.get(i - 1);
        }
        byte b2 = l17Var.b;
        boolean z3 = true;
        if (i == 0) {
            l17Var2 = this.r;
        } else {
            l17Var2 = (l17) arrayList.get(i - 1);
        }
        p17 p17Var = this.x;
        int i2 = 0;
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 == 4) {
                        i17 i17Var = (i17) ig9Var;
                        View view = i17Var.v;
                        b27 b27Var = (b27) l17Var2.a;
                        i17Var.A = b27Var;
                        ImageView imageView = i17Var.w;
                        imageView.setVisibility(0);
                        i17Var.x.setVisibility(4);
                        n17 n17Var = i17Var.B;
                        List unmodifiableList = DesugarCollections.unmodifiableList(n17Var.x.r.v);
                        if (unmodifiableList.size() == 1 && unmodifiableList.get(0) == b27Var) {
                            f3 = i17Var.z;
                        } else {
                            f3 = 1.0f;
                        }
                        view.setAlpha(f3);
                        view.setOnClickListener(new h6(i17Var, (byte) 11));
                        imageView.setImageDrawable(n17Var.E(b27Var));
                        i17Var.y.setText(b27Var.d);
                        return;
                    }
                    bqb.b();
                    return;
                }
                p17Var.M.put(((b27) l17Var2.a).c, (h17) ig9Var);
                m17 m17Var = (m17) ig9Var;
                float f4 = m17Var.F;
                h6 h6Var = m17Var.H;
                ImageView imageView2 = m17Var.A;
                View view2 = m17Var.z;
                CheckBox checkBox = m17Var.E;
                b27 b27Var2 = (b27) l17Var2.a;
                n17 n17Var2 = m17Var.I;
                p17 p17Var2 = n17Var2.x;
                if (b27Var2 == p17Var2.r && DesugarCollections.unmodifiableList(b27Var2.v).size() > 0) {
                    Iterator it = DesugarCollections.unmodifiableList(b27Var2.v).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        b27 b27Var3 = (b27) it.next();
                        if (!p17Var2.w.contains(b27Var3)) {
                            b27Var2 = b27Var3;
                            break;
                        }
                    }
                }
                m17Var.t(b27Var2);
                imageView2.setImageDrawable(n17Var2.E(b27Var2));
                m17Var.C.setText(b27Var2.d);
                checkBox.setVisibility(0);
                boolean v = m17Var.v(b27Var2);
                if (p17Var2.y.contains(b27Var2) || ((m17Var.v(b27Var2) && DesugarCollections.unmodifiableList(p17Var2.r.v).size() < 2) || (m17Var.v(b27Var2) && ((b = p17Var2.r.b(b27Var2)) == null || ((r17Var = (r17) b.b) != null && !r17Var.c))))) {
                    z = false;
                } else {
                    z = true;
                }
                checkBox.setChecked(v);
                m17Var.B.setVisibility(4);
                imageView2.setVisibility(0);
                view2.setEnabled(z);
                checkBox.setEnabled(z);
                ImageButton imageButton = m17Var.w;
                if (!z && !v) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                imageButton.setEnabled(z2);
                MediaRouteVolumeSlider mediaRouteVolumeSlider = m17Var.x;
                if (!z && !v) {
                    z3 = false;
                }
                mediaRouteVolumeSlider.setEnabled(z3);
                view2.setOnClickListener(h6Var);
                checkBox.setOnClickListener(h6Var);
                RelativeLayout relativeLayout = m17Var.D;
                if (v && !m17Var.v.e()) {
                    i2 = m17Var.G;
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
            ((k17) ig9Var).v.setText(l17Var2.a.toString());
            return;
        }
        p17Var.M.put(((b27) l17Var2.a).c, (h17) ig9Var);
        j17 j17Var = (j17) ig9Var;
        View view3 = j17Var.a;
        p17 p17Var3 = j17Var.B.x;
        if (p17Var3.j0 && DesugarCollections.unmodifiableList(p17Var3.r.v).size() > 1) {
            i2 = j17Var.A;
        }
        ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
        layoutParams2.height = i2;
        view3.setLayoutParams(layoutParams2);
        b27 b27Var4 = (b27) l17Var2.a;
        j17Var.t(b27Var4);
        j17Var.z.setText(b27Var4.d);
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return new i17(this, layoutInflater.inflate(2131492923, viewGroup, false));
                    }
                    bqb.b();
                    return null;
                }
                return new m17(this, layoutInflater.inflate(2131492927, viewGroup, false));
            }
            return new k17(layoutInflater.inflate(2131492925, viewGroup, false));
        }
        return new j17(this, layoutInflater.inflate(2131492924, viewGroup, false));
    }
}
