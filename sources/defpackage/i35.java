package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
public abstract class i35 extends FrameLayout implements f38 {
    public static final q17 p0 = new q17();
    public final TextView H;
    public final Drawable I;
    public final c92 J;
    public final t7 K;
    public final ImageView L;
    public final LinearLayout M;
    public final f81 N;
    public boolean O;
    public final boolean P;
    public final boolean Q;
    public int R;
    public final float S;
    public final boolean T;
    public boolean U;
    public int V;
    public final io W;
    public final int a;
    public boolean a0;
    public final cb3 b;
    public boolean b0;
    public final Paint c;
    public Runnable c0;
    public final ew d;
    public dyc d0;
    public final w52 e;
    public fyc e0;
    public final c35 f;
    public final ArrayList f0;
    public boolean g0;
    public final FrameLayout h;
    public boolean h0;
    public q17 i0;
    public List j0;
    public final fr k0;
    public final u35 l0;
    public ArrayList m0;
    public final uo9 n;
    public final ArrayList n0;
    public b6 o0;
    public final a35 r;
    public final omb s;
    public final sa6 w;
    public boolean x;
    public final a y;

    public i35(int i, Context context, cb3 cb3Var, q17 q17Var, boolean z, float f, boolean z2, boolean z3) {
        super(context);
        float f2;
        t35 t35Var;
        q17 q17Var2 = q17Var;
        Paint paint = new Paint(1);
        this.c = paint;
        this.R = -2;
        this.W = new io(this, 0L, 350L, m93.h);
        this.b0 = true;
        ArrayList arrayList = new ArrayList();
        this.f0 = arrayList;
        this.k0 = new fr((byte) 5);
        this.l0 = new u35(new WeakReference(this), new jr4((byte) 22));
        this.n0 = new ArrayList();
        this.S = f;
        this.a = i;
        this.b = cb3Var;
        this.P = z;
        this.Q = z2;
        this.T = z3;
        paint.setColor(-14737633);
        paint.setShadowLayer(cn.M(2.33f), 0.0f, cn.M(-0.4f), 134217728);
        ew ewVar = new ew(this, context, cb3Var, (byte) 22);
        this.d = ewVar;
        ewVar.setItemSelectorColorProvider(new jr4((byte) 24));
        c35 c35Var = new c35(this);
        this.f = c35Var;
        ewVar.setAdapter(c35Var);
        w52 w52Var = new w52(this);
        this.e = w52Var;
        ewVar.setLayoutManager(w52Var);
        ewVar.setFastScrollEnabled(1);
        ewVar.setFastScrollVisible(true);
        ewVar.getFastScroll().setAlpha(0.0f);
        w52Var.O = new wt0(this, (byte) 7);
        ewVar.i(new ym3((byte) 5));
        ewVar.setClipToPadding(false);
        addView(ewVar, mgf.e(-1, -1, 119));
        ewVar.setOnItemClickListener(new io9(this) {
            public final i35 b;

            {
                this.b = this;
            }

            @Override
            public final void d(int i2, View view) {
                dyc dycVar;
                byte b = r2;
                Bitmap bitmap = null;
                i35 i35Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = i35Var.n0;
                        ArrayList arrayList3 = i35Var.f0;
                        if (i2 >= 2 && i35Var.d0 != null && (view instanceof e35)) {
                            e35 e35Var = (e35) view;
                            int i3 = i2 - 2;
                            if (i35Var.g0) {
                                if (i3 == 0) {
                                    i35Var.f(i35.p0, true);
                                    return;
                                }
                                i3 = i2 - 3;
                            } else if (i35Var.h0) {
                                if (i3 >= 0 && i3 < arrayList3.size()) {
                                    bsb bsbVar = (bsb) arrayList3.get(i3);
                                    dyc dycVar2 = i35Var.d0;
                                    if (bsbVar.K) {
                                        bitmap = i35.e(e35Var);
                                    }
                                    dycVar2.a(bsbVar, bitmap);
                                    return;
                                }
                                i3 -= arrayList3.size();
                            }
                            if (i3 >= 0 && i3 < i35Var.j0.size()) {
                                a27 a27Var = (a27) i35Var.j0.get(i3);
                                if (arrayList2.isEmpty() && !i35Var.U) {
                                    dyc dycVar3 = i35Var.d0;
                                    if (a27Var.b && !a27Var.d()) {
                                        bitmap = i35.e(e35Var);
                                    }
                                    dycVar3.a(a27Var, bitmap);
                                    return;
                                }
                                if (arrayList2.contains(a27Var)) {
                                    arrayList2.remove(a27Var);
                                } else if (arrayList2.size() + 1 > i35Var.V) {
                                    int i4 = -i35Var.R;
                                    i35Var.R = i4;
                                    cn.E3(i4, e35Var, null);
                                    tz0.APP_ERROR.a();
                                    return;
                                } else {
                                    arrayList2.add(a27Var);
                                }
                                cn.Z3(i35Var.d);
                                i35Var.k();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        a35 a35Var = i35Var.r;
                        t7 t7Var = i35Var.K;
                        if (t7Var != null) {
                            cn.x1(t7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < a35Var.c.size() && (dycVar = i35Var.d0) != null) {
                            dycVar.a(a35Var.c.get(i2), null);
                            return;
                        }
                        return;
                }
            }
        });
        ewVar.setOnItemLongClickListener(new ay3(this, (byte) 28));
        ewVar.setOnScrollListener(new z25(this, (byte) 0));
        a aVar = new a(context, cb3Var);
        this.y = aVar;
        aVar.setBackgroundColor(-14737633);
        aVar.setTitleColor(-1);
        aVar.setAlpha(0.0f);
        aVar.setVisibility(8);
        aVar.setBackButtonImage(2131231249);
        aVar.K(436207615, false);
        aVar.L(-1, false);
        aVar.L(-1, true);
        addView(aVar, mgf.e(-1, -2, 55));
        aVar.setActionBarMenuOnItemClick(new bl2(this, (byte) 19));
        s6 y = aVar.y();
        c92 c92Var = new c92(this, context, y, cb3Var, (byte) 1);
        this.J = c92Var;
        c92Var.setSubMenuOpenSide(1);
        if (cn.S1()) {
            f2 = 64.0f;
        } else {
            f2 = 56.0f;
        }
        aVar.addView(c92Var, 0, mgf.d(-2, -1.0f, 51, f2, 0.0f, 40.0f, 0.0f));
        c92Var.setOnClickListener(new View.OnClickListener(this) {
            public final i35 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                i35 i35Var = this.b;
                switch (b) {
                    case 0:
                        if (i35Var.M.getAlpha() >= 0.25f) {
                            i35Var.g(true);
                            return;
                        }
                        return;
                    case 1:
                        i35Var.g(false);
                        return;
                    case 2:
                        i35Var.J.U(null, null);
                        return;
                    default:
                        if (i35Var.M.getAlpha() >= 0.25f) {
                            i35Var.g(false);
                            return;
                        }
                        return;
                }
            }
        });
        TextView textView = new TextView(context);
        this.H = textView;
        textView.setImportantForAccessibility(2);
        textView.setGravity(3);
        textView.setSingleLine(true);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(-1);
        textView.setTypeface(cn.o());
        Drawable mutate = context.getResources().getDrawable(2131231262).mutate();
        this.I = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        textView.setCompoundDrawablePadding(cn.M(4.0f));
        textView.setPadding(0, cn.m, cn.M(10.0f), 0);
        c92Var.addView(textView, mgf.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        addView(frameLayout, mgf.e(-1, -1, 119));
        uo9 uo9Var = new uo9(context, cb3Var);
        this.n = uo9Var;
        float f3 = 10.0f;
        uo9Var.setLayoutManager(new ai5(3));
        a35 a35Var = new a35(this);
        this.r = a35Var;
        uo9Var.setAdapter(a35Var);
        uo9Var.setOnScrollListener(new z25(this, (byte) 1));
        uo9Var.setClipToPadding(true);
        uo9Var.i(new ym3((byte) 4));
        frameLayout.addView(uo9Var, mgf.e(-1, -1, 119));
        iq2 iq2Var = new iq2(context, cb3Var, (byte) 1);
        iq2Var.setViewType(2);
        iq2Var.setAlpha(0.0f);
        iq2Var.setVisibility(8);
        frameLayout.addView(iq2Var, mgf.e(-1, -1, 119));
        omb ombVar = new omb(context, iq2Var, 11, cb3Var);
        this.s = ombVar;
        ombVar.d.setTextSize(1, 16.0f);
        n9c.X(ombVar.d, l8c.s6, cb3Var);
        ombVar.d.setTypeface(null);
        ombVar.d.setText(xo6.M0(2131745319, null));
        this.w = new sa6(this, false, new lq3(this, (byte) 10));
        frameLayout.addView(ombVar, mgf.e(-1, -1, 119));
        uo9Var.setEmptyView(ombVar);
        t7 a = y.a(0, 2131232517);
        a.N();
        a.L = new cp0(this);
        this.K = a;
        a.setVisibility(8);
        a.setSearchFieldHint(xo6.M0(2131745320, null));
        uo9Var.setOnItemClickListener(new io9(this) {
            public final i35 b;

            {
                this.b = this;
            }

            @Override
            public final void d(int i2, View view) {
                dyc dycVar;
                byte b = r2;
                Bitmap bitmap = null;
                i35 i35Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = i35Var.n0;
                        ArrayList arrayList3 = i35Var.f0;
                        if (i2 >= 2 && i35Var.d0 != null && (view instanceof e35)) {
                            e35 e35Var = (e35) view;
                            int i3 = i2 - 2;
                            if (i35Var.g0) {
                                if (i3 == 0) {
                                    i35Var.f(i35.p0, true);
                                    return;
                                }
                                i3 = i2 - 3;
                            } else if (i35Var.h0) {
                                if (i3 >= 0 && i3 < arrayList3.size()) {
                                    bsb bsbVar = (bsb) arrayList3.get(i3);
                                    dyc dycVar2 = i35Var.d0;
                                    if (bsbVar.K) {
                                        bitmap = i35.e(e35Var);
                                    }
                                    dycVar2.a(bsbVar, bitmap);
                                    return;
                                }
                                i3 -= arrayList3.size();
                            }
                            if (i3 >= 0 && i3 < i35Var.j0.size()) {
                                a27 a27Var = (a27) i35Var.j0.get(i3);
                                if (arrayList2.isEmpty() && !i35Var.U) {
                                    dyc dycVar3 = i35Var.d0;
                                    if (a27Var.b && !a27Var.d()) {
                                        bitmap = i35.e(e35Var);
                                    }
                                    dycVar3.a(a27Var, bitmap);
                                    return;
                                }
                                if (arrayList2.contains(a27Var)) {
                                    arrayList2.remove(a27Var);
                                } else if (arrayList2.size() + 1 > i35Var.V) {
                                    int i4 = -i35Var.R;
                                    i35Var.R = i4;
                                    cn.E3(i4, e35Var, null);
                                    tz0.APP_ERROR.a();
                                    return;
                                } else {
                                    arrayList2.add(a27Var);
                                }
                                cn.Z3(i35Var.d);
                                i35Var.k();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        a35 a35Var2 = i35Var.r;
                        t7 t7Var = i35Var.K;
                        if (t7Var != null) {
                            cn.x1(t7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < a35Var2.c.size() && (dycVar = i35Var.d0) != null) {
                            dycVar.a(a35Var2.c.get(i2), null);
                            return;
                        }
                        return;
                }
            }
        });
        arrayList.clear();
        if (!z) {
            ArrayList arrayList2 = pq7.v1(i).R1().w.b;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                bsb bsbVar = (bsb) obj;
                if (!bsbVar.g && !bsbVar.w) {
                    this.f0.add(bsbVar);
                }
            }
        }
        if (z2) {
            this.L = null;
            LinearLayout linearLayout = new LinearLayout(context);
            this.M = linearLayout;
            linearLayout.setOrientation(1);
            n9c.h(l8c.b5, cb3Var, linearLayout);
            linearLayout.setPadding(cn.M(10.0f), cn.M(10.0f), cn.M(10.0f), cn.M(cn.n > 0 ? 0.0f : f3) + cn.n);
            addView(linearLayout, mgf.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
            linearLayout.setAlpha(0.0f);
            linearLayout.setTranslationY(cn.M(32.0f));
            linearLayout.setVisibility(8);
            f81 f81Var = new f81(cb3Var, context, true);
            f81Var.setRoundRadius(24);
            this.N = f81Var;
            f81Var.i(xo6.H(',', "StoriesCreate", 1), false, true);
            if (!z3) {
                linearLayout.addView(f81Var, mgf.k(0.0f, 0.0f, 0.0f, 8.0f, -1, 48));
                f81Var.setOnClickListener(new View.OnClickListener(this) {
                    public final i35 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        i35 i35Var = this.b;
                        switch (b) {
                            case 0:
                                if (i35Var.M.getAlpha() >= 0.25f) {
                                    i35Var.g(true);
                                    return;
                                }
                                return;
                            case 1:
                                i35Var.g(false);
                                return;
                            case 2:
                                i35Var.J.U(null, null);
                                return;
                            default:
                                if (i35Var.M.getAlpha() >= 0.25f) {
                                    i35Var.g(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            f81 f81Var2 = new f81(cb3Var, context, z3);
            f81Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v");
            pr2 pr2Var = new pr2(2131231954, 0);
            pr2Var.r = -cn.M(1.33f);
            pr2Var.s = cn.M(0.66f);
            spannableStringBuilder.setSpan(pr2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) xo6.M0(2131744229, null));
            f81Var2.i(spannableStringBuilder, false, true);
            linearLayout.addView(f81Var2, mgf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
            f81Var2.setOnClickListener(new View.OnClickListener(this) {
                public final i35 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    i35 i35Var = this.b;
                    switch (b) {
                        case 0:
                            if (i35Var.M.getAlpha() >= 0.25f) {
                                i35Var.g(true);
                                return;
                            }
                            return;
                        case 1:
                            i35Var.g(false);
                            return;
                        case 2:
                            i35Var.J.U(null, null);
                            return;
                        default:
                            if (i35Var.M.getAlpha() >= 0.25f) {
                                i35Var.g(false);
                                return;
                            }
                            return;
                    }
                }
            });
        } else {
            this.M = null;
            this.N = null;
            ImageView imageView = new ImageView(context);
            this.L = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231204);
            int M = cn.M(56.0f);
            int i3 = l8c.xi;
            ShapeDrawable I = l8c.I(M, l8c.u0(i3, cb3Var));
            j9c M2 = n9c.M(i3);
            imageView.setBackground(I);
            n9c.j(imageView, I, M2, null, cb3Var);
            anf.b(imageView, 0.1f, 1.5f);
            addView(imageView, mgf.d(-2, -2.0f, 85, 0.0f, 0.0f, 14.0f, 14.0f));
            imageView.setOnClickListener(new View.OnClickListener(this) {
                public final i35 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    i35 i35Var = this.b;
                    switch (b) {
                        case 0:
                            if (i35Var.M.getAlpha() >= 0.25f) {
                                i35Var.g(true);
                                return;
                            }
                            return;
                        case 1:
                            i35Var.g(false);
                            return;
                        case 2:
                            i35Var.J.U(null, null);
                            return;
                        default:
                            if (i35Var.M.getAlpha() >= 0.25f) {
                                i35Var.g(false);
                                return;
                            }
                            return;
                    }
                }
            });
            imageView.setAlpha(0.0f);
            imageView.setScaleX(0.7f);
            imageView.setScaleY(0.7f);
        }
        fr frVar = this.k0;
        if (x35.n != null) {
            t35Var = x35.n.d;
        } else {
            t35Var = null;
        }
        frVar.q(t35Var, new jr4((byte) 23));
        if (q17Var2 != null && q17Var2 != p0) {
            q17Var2 = this.k0.f(q17Var2);
        }
        i();
        if (q17Var2 != null && (q17Var2 != p0 || this.f0.size() > 0)) {
            this.i0 = q17Var2;
        } else {
            ArrayList arrayList3 = this.m0;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                q17Var2 = (q17) this.m0.get(0);
                this.i0 = q17Var2;
            } else {
                q17Var2 = (q17) this.k0.f;
                this.i0 = q17Var2;
            }
        }
        this.j0 = b(q17Var2);
        j();
        q17 q17Var3 = this.i0;
        if (q17Var3 == ((q17) this.k0.f)) {
            this.H.setText(xo6.M0(2131752162, null));
            return;
        }
        q17 q17Var4 = p0;
        TextView textView2 = this.H;
        if (q17Var3 == q17Var4) {
            textView2.setText(xo6.M0(2131744126, null));
        } else {
            textView2.setText(q17Var3.c);
        }
    }

    public static void d(i35 i35Var, t35 t35Var) {
        fr frVar = i35Var.k0;
        ArrayList arrayList = i35Var.n0;
        if (frVar.q(t35Var, new jr4((byte) 21))) {
            i35Var.i();
            q17 q17Var = i35Var.i0;
            if (q17Var == null) {
                ArrayList arrayList2 = i35Var.m0;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    q17Var = (q17) i35Var.m0.get(0);
                    i35Var.i0 = q17Var;
                } else {
                    q17Var = (q17) frVar.f;
                    i35Var.i0 = q17Var;
                }
            } else if (q17Var != p0) {
                q17Var = frVar.f(q17Var);
                if (q17Var == null) {
                    q17Var = (q17) frVar.f;
                }
                i35Var.i0 = q17Var;
            }
            i35Var.j0 = i35Var.b(q17Var);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if ((obj instanceof a27) && ((up4) frVar.a).D((a27) obj) == null) {
                    arrayList.remove(size);
                }
            }
            i35Var.j();
            c35 c35Var = i35Var.f;
            if (c35Var != null) {
                c35Var.f();
            }
        }
    }

    public static Bitmap e(e35 e35Var) {
        Bitmap bitmap;
        if (e35Var != null && (bitmap = e35Var.a) != null && !bitmap.isRecycled()) {
            return Utilities.E(6.0f, bitmap);
        }
        return null;
    }

    public final List b(q17 q17Var) {
        if (q17Var == null) {
            return new ArrayList();
        }
        AbstractList abstractList = q17Var.e;
        r25 r25Var = q17Var.f;
        boolean z = this.P;
        int i = 0;
        if (r25Var != null) {
            if (!z) {
                return abstractList;
            }
            u25[] u25VarArr = r25Var.e;
            u25[] u25VarArr2 = new u25[u25VarArr.length];
            int length = u25VarArr.length;
            int i2 = 0;
            while (i < length) {
                u25 u25Var = u25VarArr[i];
                if (!u25Var.c) {
                    u25VarArr2[i2] = u25Var;
                    i2++;
                }
                i++;
            }
            up4 up4Var = (up4) this.k0.a;
            if (i2 != u25VarArr.length) {
                u25VarArr = (u25[]) Arrays.copyOf(u25VarArr2, i2);
            }
            return new k35(u25VarArr, up4Var);
        }
        ArrayList arrayList = new ArrayList();
        while (i < abstractList.size()) {
            a27 a27Var = (a27) abstractList.get(i);
            if (!z || !a27Var.b) {
                arrayList.add(a27Var);
            }
            i++;
        }
        return arrayList;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.H5) {
            ArrayList arrayList = this.f0;
            arrayList.clear();
            if (!this.P) {
                ArrayList arrayList2 = pq7.v1(this.a).R1().w.b;
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    bsb bsbVar = (bsb) obj;
                    if (!bsbVar.g && !bsbVar.w) {
                        arrayList.add(bsbVar);
                    }
                }
            }
            i();
            j();
            c35 c35Var = this.f;
            if (c35Var != null) {
                c35Var.f();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float f;
        float h = h();
        int i = 0;
        if (h <= y50.d(32.0f, a.getCurrentActionBarHeight() + cn.m, 0)) {
            z = true;
        } else {
            z = false;
        }
        float e = this.W.e(z);
        float V1 = cn.V1(h, 0.0f, e);
        if (z != this.x) {
            this.x = z;
            c(z);
            ViewPropertyAnimator animate = this.d.getFastScroll().animate();
            if (this.x) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animate.alpha(f).start();
        }
        a aVar = this.y;
        if (aVar != null) {
            aVar.setAlpha(e);
            if (e <= 0.0f) {
                i = 8;
            }
            if (aVar.getVisibility() != i) {
                aVar.setVisibility(i);
            }
        }
        b6 b6Var = this.o0;
        if (b6Var != null) {
            b6Var.setAlpha(1.0f - e);
        }
        RectF rectF = cn.P;
        rectF.set(0.0f, V1, getWidth(), cn.M(14.0f) + getHeight());
        canvas.drawRoundRect(rectF, cn.M(14.0f), cn.M(14.0f), this.c);
        canvas.save();
        canvas.clipRect(0.0f, V1, getWidth(), getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void f(q17 q17Var, boolean z) {
        this.i0 = q17Var;
        this.j0 = b(q17Var);
        this.n0.clear();
        j();
        q17 q17Var2 = this.i0;
        q17 q17Var3 = (q17) this.k0.f;
        TextView textView = this.H;
        if (q17Var2 == q17Var3) {
            textView.setText(xo6.M0(2131752162, null));
        } else if (q17Var2 == p0) {
            textView.setText(xo6.M0(2131744126, null));
        } else {
            textView.setText(q17Var2.c);
        }
        this.f.f();
        w52 w52Var = this.e;
        if (z) {
            fi6 fi6Var = new fi6(getContext(), 2);
            fi6Var.a = 1;
            fi6Var.p = cn.M(16.0f) + (-a.getCurrentActionBarHeight());
            w52Var.v0(fi6Var);
            return;
        }
        w52Var.g1(1, cn.M(16.0f) + (-a.getCurrentActionBarHeight()));
    }

    public final void g(boolean z) {
        Bitmap bitmap;
        e35 e35Var;
        if (this.e0 != null) {
            ArrayList arrayList = this.n0;
            if (!arrayList.isEmpty()) {
                if (arrayList.size() == 1) {
                    this.d0.a((a27) arrayList.get(0), null);
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    ew ewVar = this.d;
                    if (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        a27 a27Var = (a27) obj;
                        if (a27Var.b && !a27Var.d()) {
                            int i2 = 0;
                            while (true) {
                                if (i2 < ewVar.getChildCount()) {
                                    View childAt = ewVar.getChildAt(i2);
                                    if (childAt instanceof e35) {
                                        e35Var = (e35) childAt;
                                        if (e35Var.W == a27Var) {
                                            break;
                                        }
                                    }
                                    i2++;
                                } else {
                                    e35Var = null;
                                    break;
                                }
                            }
                            bitmap = e(e35Var);
                        } else {
                            bitmap = null;
                        }
                        arrayList2.add(bitmap);
                    } else {
                        this.e0.a(Boolean.valueOf(z), new ArrayList(arrayList), arrayList2);
                        arrayList.clear();
                        cn.Z3(ewVar);
                        k();
                        return;
                    }
                }
            }
        }
    }

    public int getPadding() {
        return (int) (cn.q.y * 0.35f);
    }

    public q17 getSelectedAlbum() {
        return this.i0;
    }

    public String getTitle() {
        int i;
        if (this.P) {
            i = 2131754421;
        } else {
            i = 2131752044;
        }
        return xo6.M0(i, null);
    }

    public final int h() {
        int padding;
        ew ewVar = this.d;
        if (ewVar != null && ewVar.getChildCount() > 0) {
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < ewVar.getChildCount(); i2++) {
                View childAt = ewVar.getChildAt(i2);
                if (RecyclerView.U(childAt) > 0) {
                    i = Math.min(i, (int) childAt.getY());
                }
            }
            padding = Math.max(0, Math.min(i, getHeight()));
        } else {
            padding = getPadding();
        }
        if (ewVar == null) {
            return padding;
        }
        return cn.Y1(ewVar.getAlpha(), 0, padding);
    }

    public final void i() {
        xd xdVar;
        c92 c92Var = this.J;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = c92Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        ArrayList arrayList = (ArrayList) this.k0.d;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.m0 = arrayList2;
        Collections.sort(arrayList2, new w25(arrayList, (byte) 0));
        ArrayList arrayList3 = this.f0;
        boolean isEmpty = arrayList3.isEmpty();
        q17 q17Var = p0;
        if (!isEmpty) {
            ArrayList arrayList4 = this.m0;
            arrayList4.add(!arrayList4.isEmpty(), q17Var);
        }
        boolean isEmpty2 = this.m0.isEmpty();
        TextView textView = this.H;
        if (isEmpty2) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            return;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, this.I, (Drawable) null);
        int size = this.m0.size();
        for (int i = 0; i < size; i++) {
            q17 q17Var2 = (q17) this.m0.get(i);
            cb3 cb3Var = this.b;
            if (q17Var2 == q17Var) {
                xdVar = new xd(getContext(), q17Var2.d, xo6.N0("StoryDraftsAlbum"), arrayList3.size(), cb3Var);
            } else {
                List b = b(q17Var2);
                if (!b.isEmpty()) {
                    xdVar = new xd(getContext(), q17Var2.d, q17Var2.c, b.size(), cb3Var);
                }
            }
            c92Var.getPopupLayout().addView(xdVar);
            xdVar.setOnClickListener(new yk3(this, q17Var2, (byte) 19));
        }
    }

    public final void j() {
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2 = this.m0;
        boolean z2 = true;
        if (arrayList2 != null && !arrayList2.isEmpty() && this.m0.get(0) == this.i0 && this.f0.size() > 2) {
            z = true;
        } else {
            z = false;
        }
        this.g0 = z;
        if (z || (this.i0 != p0 && ((arrayList = this.m0) == null || arrayList.isEmpty() || this.m0.get(0) != this.i0))) {
            z2 = false;
        }
        this.h0 = z2;
    }

    public final void k() {
        float f;
        float f2;
        int M;
        ArrayList arrayList = this.n0;
        boolean isEmpty = arrayList.isEmpty();
        boolean z = !isEmpty;
        float f3 = 0.0f;
        float f4 = 1.0f;
        ImageView imageView = this.L;
        if (imageView != null) {
            ViewPropertyAnimator animate = imageView.animate();
            if (!isEmpty) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f);
            float f5 = 0.7f;
            if (!isEmpty) {
                f2 = 1.0f;
            } else {
                f2 = 0.7f;
            }
            ViewPropertyAnimator scaleX = alpha.scaleX(f2);
            if (!isEmpty) {
                f5 = 1.0f;
            }
            ViewPropertyAnimator scaleY = scaleX.scaleY(f5);
            if (!isEmpty) {
                M = -cn.n;
            } else {
                M = cn.M(8.0f);
            }
            j19.u(scaleY.translationY(M), m93.h, 320L);
        }
        LinearLayout linearLayout = this.M;
        if (linearLayout != null) {
            f81 f81Var = this.N;
            if (f81Var != null) {
                f81Var.i(xo6.H(',', "StoriesCreate", Math.max(1, arrayList.size())), true, true);
            }
            float f6 = 10.0f;
            int M2 = cn.M(10.0f);
            int M3 = cn.M(10.0f);
            int M4 = cn.M(10.0f);
            if (cn.n > 0) {
                f6 = 0.0f;
            }
            linearLayout.setPadding(M2, M3, M4, cn.M(f6) + cn.n);
            if (this.a0 != z) {
                this.a0 = z;
                linearLayout.setVisibility(0);
                ViewPropertyAnimator animate2 = linearLayout.animate();
                if (isEmpty) {
                    f4 = 0.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f4);
                if (isEmpty) {
                    f3 = cn.M(32.0f);
                }
                alpha2.translationY(f3).setInterpolator(m93.h).setDuration(320L).setListener(new yp4((byte) 2, this, z)).start();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        x35 a = x35.a();
        ArrayList arrayList = a.c;
        u35 u35Var = this.l0;
        if (!arrayList.contains(u35Var)) {
            arrayList.add(u35Var);
        }
        t35 t35Var = a.d;
        if (t35Var != null) {
            d(this, t35Var);
        }
        j38.f(this.a).b(this, j38.H5);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        x35.a().c(this.l0);
        j38.f(this.a).n(this, j38.H5);
        e35.i0.clear();
        e35.j0.evictAll();
        int i = 0;
        while (true) {
            ArrayList arrayList = e35.g0;
            if (i < arrayList.size()) {
                ((qv3) arrayList.get(i)).cleanupQueue();
                ((qv3) arrayList.get(i)).recycle();
                i++;
            } else {
                arrayList.clear();
                return;
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int M;
        float f;
        float f2;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + cn.m;
        ew ewVar = this.d;
        ewVar.setPinnedSectionOffsetY(currentActionBarHeight);
        int M2 = cn.M(6.0f);
        int currentActionBarHeight2 = a.getCurrentActionBarHeight() + cn.m;
        int M3 = cn.M(1.0f);
        LinearLayout linearLayout = this.M;
        if (linearLayout == null) {
            M = 0;
        } else {
            if (cn.n > 0) {
                i3 = 0;
            } else {
                i3 = 10;
            }
            M = cn.M(i3 + 114);
        }
        ewVar.setPadding(M2, currentActionBarHeight2, M3, M + cn.n);
        ImageView imageView = this.L;
        if (imageView != null) {
            imageView.setTranslationY(-cn.n);
        }
        if (linearLayout != null) {
            int M4 = cn.M(10.0f);
            int M5 = cn.M(10.0f);
            int M6 = cn.M(10.0f);
            if (cn.n > 0) {
                f2 = 0.0f;
            } else {
                f2 = 10.0f;
            }
            linearLayout.setPadding(M4, M5, M6, cn.M(f2) + cn.n);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        layoutParams.leftMargin = 0;
        layoutParams.topMargin = a.getCurrentActionBarHeight() + cn.m;
        layoutParams.rightMargin = 0;
        layoutParams.bottomMargin = cn.n;
        int i4 = cn.m;
        int M7 = cn.M(10.0f);
        TextView textView = this.H;
        textView.setPadding(0, i4, M7, 0);
        if (!cn.S1()) {
            Point point = cn.q;
            if (point.x > point.y) {
                f = 18.0f;
                textView.setTextSize(f);
                super.onMeasure(i, i2);
            }
        }
        f = 20.0f;
        textView.setTextSize(f);
        super.onMeasure(i, i2);
    }

    public void setMaxCount(int i) {
        this.V = i;
    }

    public void setMultipleOnClick(boolean z) {
        if (this.U != z) {
            this.U = z;
            cn.Z3(this.d);
        }
    }

    public void setOnBackClickListener(Runnable runnable) {
        this.c0 = runnable;
    }

    public void setOnSelectListener(dyc dycVar) {
        this.d0 = dycVar;
    }

    public void setOnSelectMultipleListener(fyc fycVar) {
        this.e0 = fycVar;
    }

    public void a() {
    }

    public void c(boolean z) {
    }
}
