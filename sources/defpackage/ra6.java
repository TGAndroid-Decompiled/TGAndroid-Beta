package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.io.File;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Dictation.DictationAsr;
public abstract class ra6 extends m4b implements sa8, aa4, na8, k4b, r18 {
    public final ja6 A0;
    public boolean A1;
    public final wb B0;
    public float B1;
    public final b6 C0;
    public boolean C1;
    public final ka6 D0;
    public final ke1 D1;
    public r5c E0;
    public ea6 E1;
    public final FrameLayout F0;
    public final hn4 F1;
    public final na6 G0;
    public boolean G1;
    public final la6 H0;
    public final hn H1;
    public final FrameLayout I0;
    public final Paint I1;
    public h7 J0;
    public final Paint J1;
    public int K0;
    public hn0 K1;
    public int L0;
    public final float[] L1;
    public float M0;
    public final int[] M1;
    public ValueAnimator N0;
    public i84 N1;
    public boolean O0;
    public boolean O1;
    public final lc8 P0;
    public boolean P1;
    public final kn4 Q0;
    public boolean Q1;
    public ArrayList R0;
    public int R1;
    public final int S0;
    public int S1;
    public BigInteger T0;
    public int T1;
    public TextView U0;
    public int U1;
    public TextView V0;
    public boolean V1;
    public TextView W0;
    public final ta8 X0;
    public final pa8 Y0;
    public final bb8 Z0;
    public final ImageView a1;
    public final LinearLayout b1;
    public final TextView c1;
    public final TextView d1;
    public final fa8 e0;
    public final TextView e1;
    public final ka8 f0;
    public final Paint f1;
    public float g0;
    public final Paint g1;
    public final Bitmap h0;
    public float h1;
    public final Bitmap i0;
    public boolean i1;
    public final zrc j0;
    public j7b j1;
    public final ju3 k0;
    public final ma6 k1;
    public final h07 l0;
    public final Paint l1;
    public float m0;
    public final Paint m1;
    public float n0;
    public final Paint n1;
    public float o0;
    public final qyb o1;
    public float p0;
    public boolean p1;
    public float q0;
    public j7b q1;
    public float r0;
    public float r1;
    public float s0;
    public final Paint s1;
    public boolean t0;
    public final int t1;
    public float u0;
    public final r96 u1;
    public g4b v0;
    public o8 v1;
    public ca4 w0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout w1;
    public boolean x0;
    public Rect x1;
    public int y0;
    public Runnable y1;
    public final boolean z0;
    public final jm8 z1;

    public ra6(Context context, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, h07 h07Var, hp8 hp8Var, final f6c f6cVar) {
        super(context, activity);
        ke1 ke1Var;
        boolean z;
        int i3;
        j14[] j14VarArr;
        pe1 pe1Var;
        ArrayList arrayList2 = arrayList;
        boolean z2 = false;
        this.K0 = 0;
        this.L0 = -1;
        final sr8 sr8Var = (sr8) this;
        this.Q0 = new kn4(sr8Var);
        byte b = 1;
        this.f1 = new Paint(1);
        this.g1 = new Paint(1);
        this.l1 = new Paint(1);
        this.m1 = new Paint(1);
        this.n1 = new Paint(1);
        qyb qybVar = new qyb(1.0f, 0.016773745f, -1);
        this.o1 = qybVar;
        this.s1 = new Paint(1);
        hn4 hn4Var = new hn4(sr8Var, (byte) 12);
        this.F1 = hn4Var;
        this.G1 = false;
        this.H1 = new hn(350L, (View) this, i83.h);
        this.I1 = new Paint(1);
        Paint paint = new Paint(1);
        this.J1 = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.L1 = new float[2];
        this.M1 = new int[2];
        new rz3(sr8Var, (byte) 20);
        setDelegate(this);
        this.t1 = i;
        File captionsVideoFile = getCaptionsVideoFile();
        if (captionsVideoFile != null && captionsVideoFile.exists() && DictationAsr.K(i)) {
            ke1Var = new ke1(captionsVideoFile, hn4Var);
        } else {
            ke1Var = null;
        }
        this.D1 = ke1Var;
        if (ke1Var != null) {
            ke1Var.d = new ff5(sr8Var, (byte) 28);
        }
        this.u1 = new f6c() {
            @Override
            public final boolean a() {
                return j6c.I.o();
            }

            @Override
            public final ColorFilter b() {
                return j6c.p3;
            }

            @Override
            public final Paint c(String str) {
                return j6c.U0(str);
            }

            @Override
            public final vpa d() {
                return j6c.X;
            }

            @Override
            public final boolean e() {
                return hwa.C0;
            }

            @Override
            public final int f(int i4) {
                return i(i4);
            }

            @Override
            public final boolean g() {
                return false;
            }

            @Override
            public final Drawable getDrawable(String str) {
                return null;
            }

            @Override
            public final int i(int i4) {
                if (i4 == j6c.A8) {
                    return -14145495;
                }
                if (i4 != j6c.y8) {
                    if (i4 == j6c.b5) {
                        return -14737633;
                    }
                    if (i4 == j6c.d5) {
                        return -592138;
                    }
                    if (i4 == j6c.l5) {
                        return -8553091;
                    }
                    if (i4 != j6c.tf) {
                        if (i4 == j6c.wf) {
                            return -1610612736;
                        }
                        if (i4 == j6c.zf || i4 == j6c.Df || i4 == j6c.yf) {
                            return -9539985;
                        }
                        if (i4 != j6c.A6) {
                            int i5 = j6c.vi;
                            if (i4 == i5) {
                                return -11754001;
                            }
                            if (i4 == j6c.c6) {
                                return 536870911;
                            }
                            if (i4 != j6c.oi && i4 != j6c.ni && i4 != j6c.pi) {
                                if (i4 == j6c.qi) {
                                    return 352321535;
                                }
                                if (i4 != j6c.vf && i4 != i5) {
                                    if (i4 == j6c.uf) {
                                        return 780633991;
                                    }
                                    if (i4 == j6c.U6) {
                                        return -15921907;
                                    }
                                    if (i4 == j6c.g7) {
                                        return -12500671;
                                    }
                                    if (i4 == j6c.f7) {
                                        return -13133079;
                                    }
                                    if (i4 == j6c.h7) {
                                        return -1;
                                    }
                                    if (i4 == j6c.X5) {
                                        return -15198183;
                                    }
                                    if (i4 == j6c.X6) {
                                        return -16777216;
                                    }
                                    f6c f6cVar2 = f6c.this;
                                    if (f6cVar2 != null) {
                                        return f6cVar2.i(i4);
                                    }
                                    return j6c.v0(null, i4, false);
                                }
                                return -7895161;
                            }
                            return -1;
                        }
                        return -1;
                    }
                    return -16777216;
                }
                return -1;
            }

            @Override
            public final int k(int i4) {
                return i(i4);
            }

            @Override
            public final f6c h() {
                return this;
            }

            @Override
            public final void j(int i4, int i5) {
            }
        };
        this.l0 = h07Var;
        this.z0 = context instanceof BubbleActivity;
        jm8 e = jm8.e(i);
        this.z1 = e;
        e.i(0, true);
        qybVar.a = e.c();
        qybVar.c = e.i;
        ju3 ju3Var = new ju3("Paint", true);
        this.k0 = ju3Var;
        this.h0 = bitmap;
        this.i0 = bitmap2;
        this.S0 = i2;
        zrc zrcVar = new zrc();
        this.j0 = zrcVar;
        byte b2 = 2;
        zrcVar.a = new qa5(sr8Var, (byte) 16);
        ja6 ja6Var = new ja6(sr8Var, context, new sc8(getPaintingSize(), bitmap2, i2, null), bitmap, bitmap2);
        this.A0 = ja6Var;
        ja6Var.setDelegate(new bb4(sr8Var, hp8Var, false, (byte) 10));
        ja6Var.setUndoStore(zrcVar);
        ja6Var.setQueue(ju3Var);
        ja6Var.setVisibility(4);
        addView(ja6Var, zdf.e(-1, -1, 51));
        wb wbVar = new wb((byte) 19, context, sr8Var);
        this.B0 = wbVar;
        wbVar.setVisibility(4);
        addView(wbVar, zdf.e(-1, -1, 51));
        ka6 ka6Var = new ka6(sr8Var, context, new ah3(sr8Var));
        this.D0 = ka6Var;
        addView(ka6Var);
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size = arrayList2.size();
            int i4 = 0;
            pe1 pe1Var2 = null;
            while (i4 < size) {
                zxc zxcVar = (zxc) arrayList2.get(i4);
                byte b3 = zxcVar.a;
                if (b3 == 0) {
                    ?? Y = Y(zxcVar.C, zxcVar.B, z2);
                    if ((zxcVar.b & 2) != 0) {
                        Y.r(z2);
                    }
                    ViewGroup.LayoutParams layoutParams = Y.getLayoutParams();
                    layoutParams.width = zxcVar.q;
                    layoutParams.height = zxcVar.r;
                    i3 = size;
                    pe1Var = Y;
                } else {
                    i3 = size;
                    if (b3 == 11) {
                        if (pe1Var2 != null) {
                            pe1Var2.u(zxcVar.V, zxcVar.W, zxcVar.j, zxcVar.X);
                            i4++;
                            arrayList2 = arrayList;
                            size = i3;
                            z2 = false;
                            b = 1;
                            b2 = 2;
                        } else {
                            pe1 W = W();
                            W.setType(zxcVar.b);
                            W.setTypeface(zxcVar.n);
                            W.setBaseFontSize(zxcVar.m);
                            q0(W, zxcVar.p);
                            qyb swatch = W.getSwatch();
                            swatch.a = zxcVar.l;
                            W.setSwatch(swatch);
                            W.u(zxcVar.V, zxcVar.W, zxcVar.j, zxcVar.X);
                            pe1Var2 = W;
                            pe1Var = W;
                        }
                    } else if (b3 == b) {
                        ?? Z = Z(false);
                        Z.setType(zxcVar.b);
                        Z.setTypeface(zxcVar.n);
                        Z.setBaseFontSize(zxcVar.m);
                        SpannableString spannableString = new SpannableString(zxcVar.j);
                        ArrayList arrayList3 = zxcVar.k;
                        int i5 = 0;
                        for (int size2 = arrayList3.size(); i5 < size2; size2 = size2) {
                            Object obj = arrayList3.get(i5);
                            i5++;
                            yxc yxcVar = (yxc) obj;
                            cn cnVar = new cn(yxcVar.document_id, Z.getFontMetricsInt());
                            int i6 = yxcVar.offset;
                            spannableString.setSpan(cnVar, i6, yxcVar.length + i6, 33);
                        }
                        CharSequence m = m14.m(spannableString, Z.getFontMetricsInt(), false, null, 0);
                        if ((m instanceof Spanned) && (j14VarArr = (j14[]) ((Spanned) m).getSpans(0, m.length(), j14.class)) != null) {
                            for (j14 j14Var : j14VarArr) {
                                j14Var.b = 0.85f;
                            }
                        }
                        Z.setText(m);
                        q0(Z, zxcVar.p);
                        qyb swatch2 = Z.getSwatch();
                        swatch2.a = zxcVar.l;
                        Z.setSwatch(swatch2);
                        pe1Var = Z;
                    } else {
                        byte b4 = b2;
                        if (b3 == b4) {
                            ?? X = X(zxcVar.j, false);
                            X.G0 = false;
                            if ((zxcVar.b & b4) != 0) {
                                X.r(false);
                            }
                            if ((zxcVar.b & 16) != 0) {
                                X.t(false);
                            }
                            ViewGroup.LayoutParams layoutParams2 = X.getLayoutParams();
                            layoutParams2.width = zxcVar.q;
                            layoutParams2.height = zxcVar.r;
                            pe1Var = X;
                        } else {
                            i4++;
                            arrayList2 = arrayList;
                            size = i3;
                            z2 = false;
                            b = 1;
                            b2 = 2;
                        }
                    }
                }
                pe1Var.setX((zxcVar.c * this.v0.a) - (((1.0f - zxcVar.v) * zxcVar.q) / 2.0f));
                pe1Var.setY((zxcVar.d * this.v0.b) - (((1.0f - zxcVar.v) * zxcVar.r) / 2.0f));
                pe1Var.setPosition(new PointF((zxcVar.q / 2.0f) + pe1Var.getX(), (zxcVar.r / 2.0f) + pe1Var.getY()));
                pe1Var.setScale(zxcVar.v);
                pe1Var.setRotation((float) (((-zxcVar.e) / 3.141592653589793d) * 180.0d));
                i4++;
                arrayList2 = arrayList;
                size = i3;
                z2 = false;
                b = 1;
                b2 = 2;
            }
        }
        this.D0.setVisibility(4);
        b6 b6Var = new b6(context, (byte) 18);
        this.C0 = b6Var;
        addView(b6Var);
        ?? frameLayout = new FrameLayout(context);
        this.F0 = frameLayout;
        frameLayout.setPadding(cm.M(12.0f), cm.M(12.0f), cm.M(12.0f), cm.M(12.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        frameLayout.setBackground(new GradientDrawable(orientation, new int[]{-16777216, 0}));
        addView(frameLayout, zdf.e(-1, -2, 48));
        ImageView imageView = new ImageView(context);
        this.a1 = imageView;
        imageView.setImageResource(2131232561);
        imageView.setPadding(cm.M(3.0f), cm.M(3.0f), cm.M(3.0f), cm.M(3.0f));
        imageView.setBackground(j6c.c0(1090519039, 1, -1));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b5 = r2;
                sr8 sr8Var2 = sr8Var;
                switch (b5) {
                    case 0:
                        ja6 ja6Var2 = sr8Var2.A0;
                        if (ja6Var2 != null && (ja6Var2.getCurrentBrush() instanceof u21)) {
                            ja6Var2.b();
                            sr8Var2.X0.setSelectedIndex(1);
                            sr8Var2.s((v21) v21.a.get(0));
                            return;
                        }
                        sr8Var2.j0.c();
                        return;
                    case 1:
                        ja6 ja6Var3 = sr8Var2.A0;
                        zrc zrcVar2 = sr8Var2.j0;
                        if (zrcVar2.a()) {
                            if (ja6Var3 != null && (ja6Var3.getCurrentBrush() instanceof u21)) {
                                ja6Var3.b();
                                sr8Var2.X0.setSelectedIndex(1);
                                sr8Var2.s((v21) v21.a.get(0));
                            }
                            ja6Var3.a();
                            zrcVar2.c.clear();
                            zrcVar2.b.clear();
                            cm.f3(new noc(zrcVar2, (byte) 2));
                            sr8Var2.D0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        ca4 ca4Var = sr8Var2.w0;
                        if (ca4Var instanceof b4c) {
                            cm.w1(((b4c) ca4Var).getFocusedView());
                        }
                        if (sr8Var2.O1) {
                            sr8Var2.c0(false);
                        }
                        sr8Var2.m0(sr8Var2.w0);
                        sr8Var2.n0(null, true);
                        return;
                    default:
                        sr8Var2.n0(null, true);
                        return;
                }
            }
        });
        imageView.setAlpha(0.6f);
        imageView.setClickable(false);
        frameLayout.addView(imageView, zdf.d(32, 32.0f, 51, 12.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b1 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setBackground(j6c.c0(822083583, 7, -1));
        linearLayout.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setTypeface(cm.o());
        textView.setTextSize(1, 16.0f);
        textView.setText(on6.M0(2131746873, null));
        linearLayout.addView(nk4.l(context, 2131232562), zdf.t(24, 24, 16, 0, 0, 8, 0));
        linearLayout.addView(textView, zdf.r(-2, -2, 16));
        linearLayout.setAlpha(0.0f);
        linearLayout.setOnClickListener(new p20((byte) 8));
        frameLayout.addView(linearLayout, zdf.e(-2, 32, 17));
        TextView textView2 = new TextView(context);
        this.c1 = textView2;
        textView2.setBackground(j6c.c0(822083583, 7, -1));
        textView2.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
        textView2.setText(on6.M0(2131746885, null));
        textView2.setGravity(16);
        textView2.setTextColor(-1);
        textView2.setTypeface(cm.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b5 = r2;
                sr8 sr8Var2 = sr8Var;
                switch (b5) {
                    case 0:
                        ja6 ja6Var2 = sr8Var2.A0;
                        if (ja6Var2 != null && (ja6Var2.getCurrentBrush() instanceof u21)) {
                            ja6Var2.b();
                            sr8Var2.X0.setSelectedIndex(1);
                            sr8Var2.s((v21) v21.a.get(0));
                            return;
                        }
                        sr8Var2.j0.c();
                        return;
                    case 1:
                        ja6 ja6Var3 = sr8Var2.A0;
                        zrc zrcVar2 = sr8Var2.j0;
                        if (zrcVar2.a()) {
                            if (ja6Var3 != null && (ja6Var3.getCurrentBrush() instanceof u21)) {
                                ja6Var3.b();
                                sr8Var2.X0.setSelectedIndex(1);
                                sr8Var2.s((v21) v21.a.get(0));
                            }
                            ja6Var3.a();
                            zrcVar2.c.clear();
                            zrcVar2.b.clear();
                            cm.f3(new noc(zrcVar2, (byte) 2));
                            sr8Var2.D0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        ca4 ca4Var = sr8Var2.w0;
                        if (ca4Var instanceof b4c) {
                            cm.w1(((b4c) ca4Var).getFocusedView());
                        }
                        if (sr8Var2.O1) {
                            sr8Var2.c0(false);
                        }
                        sr8Var2.m0(sr8Var2.w0);
                        sr8Var2.n0(null, true);
                        return;
                    default:
                        sr8Var2.n0(null, true);
                        return;
                }
            }
        });
        textView2.setAlpha(0.6f);
        TextView l = wz8.l(frameLayout, textView2, zdf.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f), context);
        this.d1 = l;
        l.setBackground(j6c.c0(822083583, 7, -1));
        l.setText(on6.M0(2131752060, null));
        l.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
        l.setGravity(16);
        l.setTextColor(-1);
        l.setTypeface(cm.o());
        l.setTextSize(1, 16.0f);
        l.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b5 = r2;
                sr8 sr8Var2 = sr8Var;
                switch (b5) {
                    case 0:
                        ja6 ja6Var2 = sr8Var2.A0;
                        if (ja6Var2 != null && (ja6Var2.getCurrentBrush() instanceof u21)) {
                            ja6Var2.b();
                            sr8Var2.X0.setSelectedIndex(1);
                            sr8Var2.s((v21) v21.a.get(0));
                            return;
                        }
                        sr8Var2.j0.c();
                        return;
                    case 1:
                        ja6 ja6Var3 = sr8Var2.A0;
                        zrc zrcVar2 = sr8Var2.j0;
                        if (zrcVar2.a()) {
                            if (ja6Var3 != null && (ja6Var3.getCurrentBrush() instanceof u21)) {
                                ja6Var3.b();
                                sr8Var2.X0.setSelectedIndex(1);
                                sr8Var2.s((v21) v21.a.get(0));
                            }
                            ja6Var3.a();
                            zrcVar2.c.clear();
                            zrcVar2.b.clear();
                            cm.f3(new noc(zrcVar2, (byte) 2));
                            sr8Var2.D0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        ca4 ca4Var = sr8Var2.w0;
                        if (ca4Var instanceof b4c) {
                            cm.w1(((b4c) ca4Var).getFocusedView());
                        }
                        if (sr8Var2.O1) {
                            sr8Var2.c0(false);
                        }
                        sr8Var2.m0(sr8Var2.w0);
                        sr8Var2.n0(null, true);
                        return;
                    default:
                        sr8Var2.n0(null, true);
                        return;
                }
            }
        });
        l.setAlpha(0.0f);
        l.setVisibility(8);
        TextView l2 = wz8.l(frameLayout, l, zdf.d(-2, 32.0f, 51, 4.0f, 0.0f, 0.0f, 0.0f), context);
        this.e1 = l2;
        l2.setBackground(j6c.c0(822083583, 7, -1));
        l2.setText(on6.M0(2131751313, null));
        l2.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
        l2.setGravity(16);
        l2.setTextColor(-1);
        l2.setTypeface(cm.o());
        l2.setTextSize(1, 16.0f);
        l2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b5 = r2;
                sr8 sr8Var2 = sr8Var;
                switch (b5) {
                    case 0:
                        ja6 ja6Var2 = sr8Var2.A0;
                        if (ja6Var2 != null && (ja6Var2.getCurrentBrush() instanceof u21)) {
                            ja6Var2.b();
                            sr8Var2.X0.setSelectedIndex(1);
                            sr8Var2.s((v21) v21.a.get(0));
                            return;
                        }
                        sr8Var2.j0.c();
                        return;
                    case 1:
                        ja6 ja6Var3 = sr8Var2.A0;
                        zrc zrcVar2 = sr8Var2.j0;
                        if (zrcVar2.a()) {
                            if (ja6Var3 != null && (ja6Var3.getCurrentBrush() instanceof u21)) {
                                ja6Var3.b();
                                sr8Var2.X0.setSelectedIndex(1);
                                sr8Var2.s((v21) v21.a.get(0));
                            }
                            ja6Var3.a();
                            zrcVar2.c.clear();
                            zrcVar2.b.clear();
                            cm.f3(new noc(zrcVar2, (byte) 2));
                            sr8Var2.D0.removeAllViews();
                            return;
                        }
                        return;
                    case 2:
                        ca4 ca4Var = sr8Var2.w0;
                        if (ca4Var instanceof b4c) {
                            cm.w1(((b4c) ca4Var).getFocusedView());
                        }
                        if (sr8Var2.O1) {
                            sr8Var2.c0(false);
                        }
                        sr8Var2.m0(sr8Var2.w0);
                        sr8Var2.n0(null, true);
                        return;
                    default:
                        sr8Var2.n0(null, true);
                        return;
                }
            }
        });
        l2.setAlpha(0.0f);
        l2.setVisibility(8);
        frameLayout.addView(l2, zdf.d(-2, 32.0f, 5, 0.0f, 0.0f, 4.0f, 0.0f));
        na6 na6Var = new na6(sr8Var, context);
        this.G0 = na6Var;
        na6Var.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), 0);
        na6Var.setBackground(new GradientDrawable(orientation, new int[]{0, Integer.MIN_VALUE}));
        addView(na6Var, zdf.e(-1, 104, 80));
        if (bitmap2 != null) {
            z = true;
        } else {
            z = false;
        }
        ta8 ta8Var = new ta8(context, z);
        this.X0 = ta8Var;
        ta8Var.setPadding(cm.M(16.0f), 0, cm.M(16.0f), 0);
        ta8Var.setDelegate(this);
        ta8Var.setSelectedIndex(1);
        na6Var.addView(ta8Var, zdf.c(48.0f, -1));
        pa8 pa8Var = new pa8(context);
        this.Y0 = pa8Var;
        pa8Var.setPadding(cm.M(16.0f), 0, cm.M(16.0f), 0);
        pa8Var.setVisibility(8);
        pa8Var.setDelegate(this);
        pa8Var.setAlignment(jm8.e(i).g);
        na6Var.addView(pa8Var, zdf.c(48.0f, -1));
        la6 la6Var = new la6(sr8Var, context);
        this.H0 = la6Var;
        addView(la6Var, zdf.c(-1.0f, -1));
        bb8 bb8Var = new bb8(context);
        this.Z0 = bb8Var;
        bb8Var.setVisibility(8);
        bb8Var.setOnItemClickListener(new qo4(sr8Var, (byte) 8));
        pa8Var.setTypefaceListView(bb8Var);
        la6Var.addView(bb8Var, zdf.d(-2, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
        Paint paint2 = this.f1;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.f1.setColor(1728053247);
        this.f1.setStrokeWidth(Math.max(2, cm.M(1.0f)));
        this.g1.setColor(j6c.u0(j6c.A8, this.u1));
        ma6 ma6Var = new ma6(sr8Var, context);
        this.k1 = ma6Var;
        ma6Var.setVisibility(8);
        ma6Var.setColorPalette(jm8.e(i));
        ma6Var.setColorListener(new t96(sr8Var, (byte) 0));
        na6Var.addView(ma6Var, zdf.d(-1, 84.0f, 48, 56.0f, 0.0f, 56.0f, 6.0f));
        setupTabsLayout(context);
        fa8 fa8Var = new fa8(context);
        this.e0 = fa8Var;
        fa8Var.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
        fa8Var.setBackground(j6c.c0(1090519039, 1, -1));
        na6Var.addView(fa8Var, zdf.d(32, 32.0f, 83, 12.0f, 0.0f, 0.0f, 4.0f));
        ka8 ka8Var = new ka8(context);
        this.f0 = ka8Var;
        ka8Var.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
        ka8Var.setBackground(j6c.c0(1090519039, 1, -1));
        ka8Var.setOnClickListener(new i65(sr8Var, context, bitmap2, (byte) 5));
        na6Var.addView(ka8Var, zdf.d(32, 32.0f, 85, 0.0f, 0.0f, 12.0f, 4.0f));
        lc8 lc8Var = new lc8(context);
        this.P0 = lc8Var;
        lc8Var.setColorSwatch(this.o1);
        lc8Var.setRenderView(this.A0);
        lc8Var.setValueOverride(this.Q0);
        this.o1.c = this.Q0.get();
        lc8Var.setOnUpdate(new k43(sr8Var, i, (byte) 19));
        addView(lc8Var, zdf.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.I0 = frameLayout2;
        addView(frameLayout2, zdf.c(-1.0f, -1));
        this.n1.setStyle(style);
        this.n1.setStrokeWidth(cm.M(2.0f));
        o0(this.o1, null);
        s((v21) v21.a.get(0));
        updateColors();
        if (Build.VERSION.SDK_INT >= 29) {
            Point point = cm.q;
            setSystemGestureExclusionRects(Arrays.asList(new Rect(0, (int) (point.y * 0.35f), cm.M(100.0f), (int) (point.y * 0.65d))));
        }
    }

    public ViewGroup getBarView() {
        if (this.K0 == 2) {
            return this.Y0;
        }
        return this.X0;
    }

    private int getFrameRotation() {
        int i = this.S0;
        if (i != 90) {
            if (i != 180) {
                if (i != 270) {
                    return 0;
                }
                return 3;
            }
            return 2;
        }
        return 1;
    }

    private g4b getPaintingSize() {
        int i;
        g4b g4bVar = this.v0;
        if (g4bVar != null) {
            return g4bVar;
        }
        Bitmap bitmap = this.h0;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        int o = hwa.o();
        if (o != 0) {
            if (o != 2) {
                i = 2560;
            } else {
                i = 3840;
            }
        } else {
            i = 1280;
        }
        g4b g4bVar2 = new g4b(width, height);
        float f = i;
        g4bVar2.a = f;
        float floor = (float) Math.floor((f * height) / width);
        g4bVar2.b = floor;
        if (floor > f) {
            g4bVar2.b = f;
            g4bVar2.a = (float) Math.floor((f * width) / height);
        }
        this.v0 = g4bVar2;
        return g4bVar2;
    }

    public static void q0(b4c b4cVar, int i) {
        int i2;
        b4cVar.setAlign(i);
        int i3 = 2;
        if (i != 1) {
            if (i != 2) {
                i2 = 19;
            } else {
                i2 = 21;
            }
        } else {
            i2 = 17;
        }
        b4cVar.getEditText().setGravity(i2);
        if (i != 1) {
            boolean z = on6.a0;
            if (i == 2 ? !z : z) {
                i3 = 3;
            }
        } else {
            i3 = 4;
        }
        b4cVar.getEditText().setTextAlignment(i3);
    }

    public void setNewColor(int i) {
        qyb qybVar = this.o1;
        int i2 = qybVar.a;
        qybVar.a = i;
        o0(qybVar, null);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
        duration.addUpdateListener(new eo(this, i2, i, (byte) 2));
        duration.start();
    }

    private void setTextType(int i) {
        this.y0 = i;
        ca4 ca4Var = this.w0;
        if (ca4Var instanceof b4c) {
            ((b4c) ca4Var).setType(i);
        }
        jm8 e = jm8.e(this.t1);
        e.h = i;
        e.a.edit().putInt("text_type", i).apply();
        this.Y0.setOutlineType(i);
    }

    public void setTextWeightRange(ca4 ca4Var) {
        boolean z = ca4Var instanceof pe1;
        lc8 lc8Var = this.P0;
        if (z) {
            lc8Var.b(0.3f, 1.1f);
        } else {
            lc8Var.b(0.5f, 2.0f);
        }
    }

    private void setupTabsLayout(Context context) {
        h7 h7Var = new h7(this, context);
        this.J0 = h7Var;
        h7Var.setClipToPadding(false);
        this.J0.setOrientation(0);
        this.G0.addView(this.J0, zdf.d(-1, 40.0f, 80, 52.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.U0 = textView;
        textView.setText(on6.M0(2131746883, null).toUpperCase());
        TextView textView2 = this.U0;
        int i = j6c.c6;
        r96 r96Var = this.u1;
        m7c.R(textView2, j6c.c0(j6c.u0(i, r96Var), 7, -1), null, m7c.M(i), r96Var);
        this.U0.setPadding(0, cm.M(8.0f), 0, cm.M(8.0f));
        this.U0.setTextColor(-1);
        this.U0.setTextSize(1, 14.0f);
        this.U0.setGravity(1);
        this.U0.setTypeface(cm.o());
        this.U0.setSingleLine();
        this.U0.setOnClickListener(new q96(this, (byte) 0));
        this.J0.addView(this.U0, zdf.l(1.0f, 0, -2));
        TextView textView3 = new TextView(context);
        this.V0 = textView3;
        textView3.setText(on6.M0(2131746882, null).toUpperCase());
        m7c.R(this.V0, j6c.c0(j6c.u0(i, r96Var), 7, -1), null, m7c.M(i), r96Var);
        this.V0.setPadding(0, cm.M(8.0f), 0, cm.M(8.0f));
        this.V0.setOnClickListener(new q96(this, (byte) 1));
        this.V0.setTextColor(-1);
        this.V0.setTextSize(1, 14.0f);
        this.V0.setGravity(1);
        this.V0.setTypeface(cm.o());
        this.V0.setAlpha(0.6f);
        this.V0.setSingleLine();
        this.J0.addView(this.V0, zdf.l(1.0f, 0, -2));
        TextView textView4 = new TextView(context);
        this.W0 = textView4;
        textView4.setText(on6.M0(2131746881, null).toUpperCase());
        m7c.R(this.W0, j6c.c0(j6c.u0(i, r96Var), 7, -1), null, m7c.M(i), r96Var);
        this.W0.setPadding(0, cm.M(8.0f), 0, cm.M(8.0f));
        this.W0.setTextColor(-1);
        this.W0.setTextSize(1, 14.0f);
        this.W0.setGravity(1);
        this.W0.setTypeface(cm.o());
        this.W0.setAlpha(0.6f);
        this.W0.setSingleLine();
        this.W0.setOnClickListener(new q96(this, (byte) 4));
        this.J0.addView(this.W0, zdf.l(1.0f, 0, -2));
    }

    @Override
    public final void A(ca4 ca4Var) {
        int[] b0 = b0(ca4Var);
        u0(new ba6(this, ca4Var, (byte) 2), this, 51, b0[0], b0[1] - cm.M(32.0f));
    }

    @Override
    public final void D() {
        v0(true);
    }

    @Override
    public final void Q(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        if (i > cm.M(50.0f) && this.P1 && !cm.E && !cm.R1()) {
            if (z) {
                this.T1 = i;
                ep7.d1().edit().putInt("kbd_height_land3", this.T1).commit();
            } else {
                this.S1 = i;
                ep7.d1().edit().putInt("kbd_height", this.S1).commit();
            }
        }
        if (this.O1) {
            if (z) {
                i2 = this.T1;
            } else {
                i2 = this.S1;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.N1.getLayoutParams();
            int i3 = layoutParams.width;
            int i4 = cm.q.x;
            if (i3 != i4 || layoutParams.height != i2) {
                layoutParams.width = i4;
                layoutParams.height = i2;
                this.N1.setLayoutParams(layoutParams);
                this.R1 = layoutParams.height;
                requestLayout();
                k96 k96Var = ((sr8) this).X1.O1;
                if (k96Var != null) {
                    k96Var.a();
                }
                getHeight();
            }
        }
        if (this.U1 == i && this.V1 == z) {
            getHeight();
            return;
        }
        this.U1 = i;
        this.V1 = z;
        boolean z4 = this.P1;
        ca4 ca4Var = this.w0;
        if (ca4Var instanceof b4c) {
            if (((b4c) ca4Var).getEditText().isFocused() && i > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.P1 = z2;
        } else {
            this.P1 = false;
            z2 = false;
        }
        if (z2 && this.O1) {
            t0(0);
        }
        if (this.R1 != 0 && !(z3 = this.P1) && z3 != z4 && !this.O1) {
            this.R1 = 0;
            requestLayout();
            k96 k96Var2 = ((sr8) this).X1.O1;
            if (k96Var2 != null) {
                k96Var2.a();
            }
        }
        getHeight();
    }

    public final void U(View view) {
        float scaleX = view.getScaleX();
        float scaleY = view.getScaleY();
        view.setScaleX(scaleX * 0.5f);
        view.setScaleY(0.5f * scaleY);
        view.setAlpha(0.0f);
        view.animate().scaleX(scaleX).scaleY(scaleY).alpha(1.0f).setInterpolator(new OvershootInterpolator(3.0f)).setDuration(240L).withEndAction(new ba6(this, (ca4) view, (byte) 1)).start();
    }

    public final PointF V() {
        h07 h07Var;
        g4b paintingSize = getPaintingSize();
        float f = paintingSize.a / 2.0f;
        float f2 = paintingSize.b / 2.0f;
        if (this.l0 != null) {
            double radians = (float) Math.toRadians(-(h07Var.k + h07Var.d));
            float cos = (float) ((Math.cos(radians) * h07Var.a) - (Math.sin(radians) * h07Var.b));
            float d = (float) wz8.d(radians, h07Var.b, Math.sin(radians) * h07Var.a);
            f -= cos * paintingSize.a;
            f2 -= d * paintingSize.b;
        }
        return new PointF(f, f2);
    }

    public final pe1 W() {
        ((sr8) this).X1.k0.isFocusable();
        g4b paintingSize = getPaintingSize();
        PointF V = V();
        V.y *= 1.5f;
        pe1 pe1Var = new pe1(getContext(), V, (int) ((paintingSize.a / 9.0f) * 0.5f), new qyb(1.0f, this.o1.c, -1));
        float f = paintingSize.a / 9.0f;
        u96 u96Var = new u96(this, (byte) 2);
        pe1Var.B0 = (int) (0.5f * f);
        pe1Var.C0 = (int) (f * 2.0f);
        pe1Var.D0 = u96Var;
        pe1Var.E0 = true;
        pe1Var.setStickyX(2);
        pe1Var.setDelegate(this);
        pe1Var.setMaxWidth((int) (paintingSize.a - 20.0f));
        pe1Var.setTypeface(jm8.e(this.t1).j);
        pe1Var.setType(3);
        ke1 ke1Var = this.D1;
        if (ke1Var != null) {
            ke1Var.b(pe1Var);
        } else {
            final hn4 hn4Var = this.F1;
            Objects.requireNonNull(hn4Var);
            pe1Var.setPositionProvider(new qa5(hn4Var, (byte) 18));
            pe1Var.setOnEditing(new yvc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            hn4Var.o(((Boolean) obj).booleanValue());
                            return;
                        default:
                            hn4Var.v0(((Long) obj).longValue());
                            return;
                    }
                }
            });
            pe1Var.setOnSeek(new yvc() {
                @Override
                public final void a(Object obj) {
                    switch (r2) {
                        case 0:
                            hn4Var.o(((Boolean) obj).booleanValue());
                            return;
                        default:
                            hn4Var.v0(((Long) obj).longValue());
                            return;
                    }
                }
            });
        }
        this.D0.addView(pe1Var, zdf.c(-2.0f, -2));
        q0(pe1Var, 1);
        h07 h07Var = this.l0;
        if (h07Var != null) {
            pe1Var.j(1.0f / h07Var.c);
            pe1Var.f(-(h07Var.k + h07Var.d));
        }
        return pe1Var;
    }

    public final ep8 X(String str, boolean z) {
        float f;
        g4b g4bVar;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            f = options.outWidth / options.outHeight;
        } catch (Exception e) {
            pj4.g(e, true);
            f = 1.0f;
        }
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        ka6 ka6Var = this.D0;
        if (i > 0) {
            float floor = (float) Math.floor(ka6Var.getMeasuredWidth() * 0.5d);
            g4bVar = new g4b(floor, floor / f);
        } else {
            float floor2 = (float) Math.floor(ka6Var.getMeasuredHeight() * 0.5d);
            g4bVar = new g4b(f * floor2, floor2);
        }
        g4b g4bVar2 = g4bVar;
        Pair O0 = cm.O0(str);
        if ((((Integer) O0.first).intValue() / 90) % 2 == 1) {
            float f2 = g4bVar2.a;
            g4bVar2.a = g4bVar2.b;
            g4bVar2.b = f2;
        }
        Context context = getContext();
        PointF V = V();
        int intValue = ((Integer) O0.first).intValue();
        ((Integer) O0.second).getClass();
        ep8 ep8Var = new ep8(context, V, g4bVar2, str, intValue);
        ep8Var.setDelegate(this);
        ka6Var.addView(ep8Var);
        if (z) {
            l0(ep8Var);
            n0(ep8Var, true);
        }
        return ep8Var;
    }

    public final defpackage.ga6 Y(java.lang.Object r24, org.telegram.tgnet.TLRPC.Document r25, boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ra6.Y(java.lang.Object, org.telegram.tgnet.TLRPC$Document, boolean):ga6");
    }

    public final b4c Z(boolean z) {
        ((sr8) this).X1.k0.isFocusable();
        g4b paintingSize = getPaintingSize();
        PointF x0 = x0(null);
        b4c b4cVar = new b4c(getContext(), x0, (int) (paintingSize.a / 9.0f), "", this.o1, this.y0);
        float f = paintingSize.a / 9.0f;
        u96 u96Var = new u96(this, (byte) 3);
        b4cVar.B0 = (int) (0.5f * f);
        b4cVar.C0 = (int) (f * 2.0f);
        b4cVar.D0 = u96Var;
        float f2 = x0.x;
        ka6 ka6Var = this.D0;
        if (f2 == ka6Var.getMeasuredWidth() / 2.0f) {
            b4cVar.setStickyX(2);
        }
        if (x0.y == ka6Var.getMeasuredHeight() / 2.0f) {
            b4cVar.setStickyY(2);
        }
        b4cVar.setDelegate(this);
        b4cVar.setMaxWidth((int) (paintingSize.a - 20.0f));
        int i = this.t1;
        b4cVar.setTypeface(jm8.e(i).j);
        b4cVar.setType(jm8.e(i).h);
        ka6Var.addView(b4cVar, zdf.c(-2.0f, -2));
        h07 h07Var = this.l0;
        if (h07Var != null) {
            b4cVar.j(1.0f / h07Var.c);
            b4cVar.f(-(h07Var.k + h07Var.d));
        }
        if (z) {
            l0(b4cVar);
            b4cVar.q();
            n0(b4cVar, false);
            b4cVar.getFocusedView().requestFocus();
            cm.H3(b4cVar.getFocusedView());
            this.x0 = true;
            int i2 = jm8.e(i).g;
            pa8 pa8Var = this.Y0;
            pa8Var.d(i2, true);
            pa8Var.setOutlineType(jm8.e(i).h);
        }
        return b4cVar;
    }

    @Override
    public final void a() {
        s0(true);
    }

    public final void a0() {
        ca4 ca4Var = this.w0;
        if ((ca4Var instanceof b4c) && !this.x0) {
            b4c b4cVar = (b4c) ca4Var;
            if (b4cVar instanceof pe1) {
                pe1 pe1Var = (pe1) b4cVar;
                pe1Var.z();
                if (pe1Var.H0 == null) {
                    return;
                }
            }
            this.x0 = true;
            b4cVar.q();
            View focusedView = b4cVar.getFocusedView();
            focusedView.requestFocus();
            cm.H3(focusedView);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.A8));
        hashSet.add(Integer.valueOf(j6c.b5));
        hashSet.add(Integer.valueOf(j6c.d5));
        hashSet.add(Integer.valueOf(j6c.l5));
        hashSet.add(Integer.valueOf(j6c.tf));
        hashSet.add(Integer.valueOf(j6c.wf));
        hashSet.add(Integer.valueOf(j6c.zf));
        hashSet.add(Integer.valueOf(j6c.Df));
        hashSet.add(Integer.valueOf(j6c.yf));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.vi));
        hashSet.add(Integer.valueOf(j6c.oi));
        hashSet.add(Integer.valueOf(j6c.ni));
        hashSet.add(Integer.valueOf(j6c.pi));
        hashSet.add(Integer.valueOf(j6c.qi));
        hashSet.add(Integer.valueOf(j6c.vf));
        hashSet.add(Integer.valueOf(j6c.uf));
        hashSet.add(Integer.valueOf(j6c.U6));
        hashSet.add(Integer.valueOf(j6c.g7));
        hashSet.add(Integer.valueOf(j6c.f7));
        hashSet.add(Integer.valueOf(j6c.h7));
        hashSet.add(Integer.valueOf(j6c.X5));
        hashSet.add(Integer.valueOf(j6c.X6));
    }

    @Override
    public final void b() {
        setTextType((this.y0 + 1) % 4);
    }

    public final int[] b0(ca4 ca4Var) {
        float[] fArr = this.L1;
        fArr[0] = ca4Var.getWidth() / 2.0f;
        fArr[1] = ca4Var.getHeight() / 2.0f;
        ca4Var.getMatrix().mapPoints(fArr);
        fArr[0] = fArr[0] + ca4Var.getLeft();
        fArr[1] = fArr[1] + ca4Var.getTop();
        ViewParent parent = ca4Var.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            fArr[0] = fArr[0] - view.getScrollX();
            fArr[1] = fArr[1] - view.getScrollY();
            view.getMatrix().mapPoints(fArr);
            fArr[0] = fArr[0] + view.getLeft();
            fArr[1] = fArr[1] + view.getTop();
            parent = view.getParent();
        }
        int round = Math.round(fArr[0]);
        int[] iArr = this.M1;
        iArr[0] = round;
        int round2 = Math.round(fArr[1]);
        iArr[1] = round2;
        Point point = cm.q;
        double d = iArr[0] - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.D0.getRotation());
        double d2 = round2 - (point.y / 2.0f);
        iArr[0] = (point.x / 2) + ((int) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        iArr[1] = (point.y / 2) + ((int) wz8.d(radians, d2, Math.sin(radians) * d));
        return iArr;
    }

    @Override
    public final void c(int i) {
        ca4 ca4Var = this.w0;
        if (ca4Var instanceof b4c) {
            q0((b4c) ca4Var, i);
            jm8 e = jm8.e(this.t1);
            e.g = i;
            e.a.edit().putInt("text_alignment", i).apply();
        }
    }

    public final void c0(boolean z) {
        if (this.O1) {
            t0(0);
        }
        if (z) {
            i84 i84Var = this.N1;
            if (i84Var != null && i84Var.getVisibility() == 0) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.N1.getMeasuredHeight());
                ofFloat.addUpdateListener(new v96(this, (byte) 0));
                this.Q1 = true;
                ofFloat.addListener(new ha6(this, (byte) 1));
                ofFloat.setDuration(250L);
                ofFloat.setInterpolator(kb.w);
                ofFloat.start();
                return;
            }
            d0();
        }
    }

    public final void d0() {
        i84 i84Var;
        k96 k96Var;
        if (this.R1 > 0 && (k96Var = ((sr8) this).X1.O1) != null) {
            k96Var.a();
        }
        if (!this.O1 && (i84Var = this.N1) != null && i84Var.getVisibility() != 8) {
            this.N1.setVisibility(8);
        }
        this.R1 = 0;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ka6 ka6Var;
        b4c b4cVar;
        String str;
        if (i == v18.H5 && (ka6Var = this.D0) != null) {
            for (int i3 = 0; i3 < ka6Var.getChildCount(); i3++) {
                View childAt = ka6Var.getChildAt(i3);
                if ((childAt instanceof b4c) && (str = (b4cVar = (b4c) childAt).F0) != null) {
                    b4cVar.setTypeface(str);
                }
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!super.dispatchTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        h07 h07Var;
        b6 b6Var;
        int i = 0;
        ka6 ka6Var = this.D0;
        if (view == ka6Var) {
            float d = this.H1.d(this.A1);
            if (d > 0.0f) {
                int p1 = j6c.p1(d, 1090519039);
                Paint paint = this.I1;
                paint.setShadowLayer(cm.M(24.0f * d), 0.0f, 0.0f, p1);
                paint.setColor(0);
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
                canvas.translate(ka6Var.getX(), ka6Var.getY());
                canvas.scale(ka6Var.getScaleX(), ka6Var.getScaleY(), ka6Var.getWidth() / 2.0f, ka6Var.getHeight() / 2.0f);
                canvas.drawRect(0.0f, 0.0f, ka6Var.getWidth(), ka6Var.getHeight(), paint);
                canvas.drawRect(0.0f, 0.0f, ka6Var.getWidth(), ka6Var.getHeight(), this.J1);
                canvas.restore();
            }
        }
        if ((view == this.A0 || view == this.B0 || ((view == ka6Var && ka6Var.getClipChildren()) || (view == (b6Var = this.C0) && b6Var.getClipChildren()))) && (h07Var = this.l0) != null) {
            canvas.save();
            if (!this.z0) {
                i = cm.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = h07Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * h07Var.e)) / h07Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * h07Var.f)) / h07Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + this.p0;
            float additionalBottom = (((getAdditionalBottom() + (((getMeasuredHeight() - this.R1) - currentActionBarHeight) - cm.M(48.0f))) - scaleY) / 2.0f) + cm.M(8.0f) + i + this.q0;
            canvas.clipRect(Math.max(0.0f, ceil), Math.max(0.0f, additionalBottom), Math.min(ceil + scaleX, getMeasuredWidth()), Math.min(getMeasuredHeight(), additionalBottom + scaleY));
            i = 1;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (i != 0) {
            canvas.restore();
        }
        return drawChild;
    }

    public final void e0() {
        boolean z;
        boolean z2;
        Bitmap bitmap = this.i0;
        b63 b63Var = null;
        try {
            try {
                ue4 ue4Var = new ue4(getContext());
                ue4Var.g(1);
                ue4Var.f(1);
                ue4Var.b = false;
                ve4 a = ue4Var.a();
                if (!a.c.k()) {
                    if (g31.a) {
                        pj4.d("face detection is not operational");
                    }
                } else {
                    re3 re3Var = new re3((byte) 8);
                    le0 le0Var = (le0) re3Var.b;
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    re3Var.d = bitmap;
                    le0Var.a = width;
                    le0Var.b = height;
                    le0Var.c = getFrameRotation();
                    if (((ByteBuffer) re3Var.c) == null && ((Bitmap) re3Var.d) == null) {
                        throw new IllegalStateException("Missing image data.  Call either setBitmap or setImageData to specify the image");
                    }
                    try {
                        SparseArray h = a.h(re3Var);
                        ArrayList arrayList = new ArrayList();
                        g4b paintingSize = getPaintingSize();
                        for (int i = 0; i < h.size(); i++) {
                            te4 te4Var = (te4) h.get(h.keyAt(i));
                            int i2 = this.S0;
                            if (i2 % 360 != 90 && i2 % 360 != 270) {
                                z = false;
                            } else {
                                z = true;
                            }
                            yn8 yn8Var = new yn8(te4Var, bitmap, paintingSize, z);
                            if (yn8Var.d != null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                arrayList.add(yn8Var);
                            }
                        }
                        this.R0 = arrayList;
                    } catch (Throwable th) {
                        pj4.g(th, true);
                    }
                }
                a.d();
            } catch (Exception e) {
                pj4.g(e, true);
                if (0 != 0) {
                    b63Var.d();
                }
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                b63Var.d();
            }
            throw th2;
        }
    }

    public final void f0(Integer num) {
        int intValue = num.intValue();
        jm8 jm8Var = this.z1;
        jm8Var.h(intValue, true);
        jm8Var.g();
        setNewColor(num.intValue());
        int d = jm8Var.d();
        ma6 ma6Var = this.k1;
        ma6Var.setSelectedColorIndex(d);
        ma6Var.getAdapter().f();
    }

    public final void g0(Integer num) {
        setNewColor(num.intValue());
        s0(false);
    }

    public int getAdditionalBottom() {
        return cm.M(24.0f);
    }

    public int getAdditionalTop() {
        return cm.M(48.0f);
    }

    public View getCancelView() {
        return this.e0;
    }

    public long getCaptionsTrimEnd() {
        return 0L;
    }

    public long getCaptionsTrimStart() {
        return 0L;
    }

    public File getCaptionsVideoFile() {
        return null;
    }

    public long getCaptionsVideoPosition() {
        return 0L;
    }

    public float getCropRotation() {
        h07 h07Var = this.l0;
        if (h07Var != null) {
            return h07Var.d + h07Var.k;
        }
        return 0.0f;
    }

    public View getDoneView() {
        return this.f0;
    }

    public long getLcm() {
        return this.T0.longValue();
    }

    public List<TLRPC.InputDocument> getMasks() {
        cn[] cnVarArr;
        ka6 ka6Var = this.D0;
        int childCount = ka6Var.getChildCount();
        ArrayList arrayList = null;
        for (int i = 0; i < childCount; i++) {
            View childAt = ka6Var.getChildAt(i);
            if (childAt instanceof olb) {
                TLRPC.Document sticker = ((olb) childAt).getSticker();
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                tL_inputDocument.id = sticker.id;
                tL_inputDocument.access_hash = sticker.access_hash;
                byte[] bArr = sticker.file_reference;
                tL_inputDocument.file_reference = bArr;
                if (bArr == null) {
                    tL_inputDocument.file_reference = new byte[0];
                }
                arrayList.add(tL_inputDocument);
            } else if (childAt instanceof b4c) {
                CharSequence text = ((b4c) childAt).getText();
                if ((text instanceof Spanned) && (cnVarArr = (cn[]) ((Spanned) text).getSpans(0, text.length(), cn.class)) != null) {
                    for (cn cnVar : cnVarArr) {
                        if (cnVar != null) {
                            TLRPC.Document document = cnVar.document;
                            if (document == null) {
                                document = rm.e(this.t1, cnVar.getDocumentId());
                            }
                            if (document != null) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                TLRPC.TL_inputDocument tL_inputDocument2 = new TLRPC.TL_inputDocument();
                                tL_inputDocument2.id = document.id;
                                tL_inputDocument2.access_hash = document.access_hash;
                                byte[] bArr2 = document.file_reference;
                                tL_inputDocument2.file_reference = bArr2;
                                if (bArr2 == null) {
                                    tL_inputDocument2.file_reference = new byte[0];
                                }
                                arrayList.add(tL_inputDocument2);
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public float getOffsetTranslationY() {
        return this.g0;
    }

    public int getPKeyboardHeight() {
        return 0;
    }

    public nq9 getRenderView() {
        return this.A0;
    }

    public float getSelectedEntityBottom() {
        ca4 ca4Var = this.w0;
        ka6 ka6Var = this.D0;
        if (ca4Var == null) {
            return getY() + ka6Var.getMeasuredHeight();
        }
        int[] iArr = new int[2];
        ca4Var.getLocationInWindow(iArr);
        return (ka6Var.getScaleY() * this.w0.getHeight()) + iArr[1];
    }

    public r5c getThanosEffect() {
        if (!r5c.c()) {
            return null;
        }
        if (this.E0 == null) {
            r5c r5cVar = new r5c(getContext(), new u96(this, (byte) 0));
            this.E0 = r5cVar;
            addView(r5cVar);
        }
        return this.E0;
    }

    public final boolean h(MotionEvent motionEvent) {
        if (this.w0 != null) {
            n0(null, true);
        }
        float x = motionEvent.getX();
        ja6 ja6Var = this.A0;
        float translationX = ((x - ja6Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / ja6Var.getScaleX();
        float y = ((((motionEvent.getY() - ja6Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) + cm.M(32.0f)) - ((getAdditionalTop() - getAdditionalBottom()) / 2.0f)) / ja6Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-ja6Var.getRotation());
        double d2 = y;
        float measuredWidth = (ja6Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (ja6Var.getMeasuredHeight() / 2.0f) + ((float) wz8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        ja6Var.e(obtain);
        obtain.recycle();
        return true;
    }

    public final void h0() {
        olb olbVar;
        ca4 ca4Var = this.w0;
        if (ca4Var != null) {
            PointF x0 = x0(ca4Var);
            ca4 ca4Var2 = this.w0;
            boolean z = ca4Var2 instanceof olb;
            ka6 ka6Var = this.D0;
            if (z) {
                olb olbVar2 = new olb(getContext(), (olb) this.w0, x0);
                olbVar2.setDelegate(this);
                ka6Var.addView(olbVar2);
                olbVar = olbVar2;
            } else if (ca4Var2 instanceof b4c) {
                b4c b4cVar = new b4c(getContext(), (b4c) this.w0, x0);
                b4cVar.setDelegate(this);
                b4cVar.setMaxWidth((int) (getPaintingSize().a - 20.0f));
                ka6Var.addView(b4cVar, zdf.c(-2.0f, -2));
                olbVar = b4cVar;
            } else {
                olbVar = null;
            }
            l0(olbVar);
            n0(olbVar, true);
        }
        o8 o8Var = this.v1;
        if (o8Var != null && o8Var.isShowing()) {
            this.v1.d(true);
        }
    }

    @Override
    public final boolean i(ca4 ca4Var) {
        return n0(ca4Var, true);
    }

    public final void i0(boolean z) {
        int i;
        int i2;
        if (this.K0 == 0) {
            int i3 = 0;
            if (z) {
                i = 2;
            } else {
                i = 0;
            }
            this.P0.setLayerType(i, null);
            if (z) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            this.G0.setLayerType(i2, null);
            if (z) {
                i3 = 2;
            }
            this.F0.setLayerType(i3, null);
        }
    }

    public final boolean j0() {
        if (this.p1) {
            s0(false);
            return true;
        } else if (this.O1) {
            c0(true);
            return true;
        } else if (!this.x0) {
            return false;
        } else {
            n0(null, true);
            return true;
        }
    }

    public abstract void k0(boolean z);

    public final void l0(ca4 ca4Var) {
        if (ca4Var == null) {
            return;
        }
        this.j0.b(ca4Var.getUUID(), new ba6(this, ca4Var, (byte) 0));
    }

    public final void m0(ca4 ca4Var) {
        ca4 ca4Var2 = this.w0;
        if (ca4Var == ca4Var2 && ca4Var2 != null) {
            ca4Var2.l(ca4Var2.r0, false);
            this.w0 = null;
            if (ca4Var instanceof b4c) {
                ValueAnimator valueAnimator = this.N0;
                if (valueAnimator != null && this.L0 != 0) {
                    valueAnimator.cancel();
                }
                y0(0);
            }
        }
        this.D0.removeView(ca4Var);
        if (ca4Var != null) {
            UUID uuid = ca4Var.getUUID();
            zrc zrcVar = this.j0;
            zrcVar.b.remove(uuid);
            zrcVar.c.remove(uuid);
            cm.f3(new noc(zrcVar, (byte) 2));
        }
        lc8 lc8Var = this.P0;
        kn4 kn4Var = this.Q0;
        lc8Var.setValueOverride(kn4Var);
        lc8Var.setShowPreview(true);
        float f = kn4Var.get();
        qyb qybVar = this.o1;
        qybVar.c = f;
        o0(qybVar, null);
    }

    public final boolean n0(ca4 ca4Var, boolean z) {
        ra6 ra6Var;
        boolean z2;
        int i;
        int i2;
        boolean z3 = ca4Var instanceof b4c;
        if (z3 && ((i2 = this.L0) != -1 ? i2 != 2 : this.K0 != 2)) {
            ValueAnimator valueAnimator = this.N0;
            if (valueAnimator != null && i2 != 2) {
                valueAnimator.cancel();
            }
            if (this.p1) {
                s0(false);
            }
            y0(2);
        }
        if (z3 && z) {
            b4c b4cVar = (b4c) ca4Var;
            int gravity = b4cVar.getEditText().getGravity();
            if (gravity != 17) {
                if (gravity != 21) {
                    i = 0;
                } else {
                    i = 2;
                }
            } else {
                i = 1;
            }
            pa8 pa8Var = this.Y0;
            pa8Var.setAlignment(i);
            pa8Var.setTypeface(b4cVar.getTypeface().a);
            pa8Var.e(b4cVar.getType(), true);
            this.H0.invalidate();
        }
        ca4 ca4Var2 = this.w0;
        if (ca4Var2 != null) {
            if (ca4Var2 == ca4Var) {
                boolean z4 = this.x0;
                if (!z4 && (ca4Var2 instanceof pe1) && !ca4Var.i0) {
                    a0();
                    return true;
                } else if (!z4) {
                    int[] b0 = b0(ca4Var2);
                    u0(new ba6(this, ca4Var2, (byte) 2), this, 51, b0[0], b0[1] - cm.M(32.0f));
                    return true;
                } else {
                    if (ca4Var2 instanceof b4c) {
                        cm.H3(((b4c) ca4Var2).getFocusedView());
                        c0(false);
                    }
                    return true;
                }
            }
            ra6Var = this;
            ca4Var2.l(ca4Var2.r0, false);
            ca4 ca4Var3 = ra6Var.w0;
            if (ca4Var3 instanceof b4c) {
                ((b4c) ca4Var3).r();
                if (!z3) {
                    ra6Var.x0 = false;
                    cm.w1(((b4c) ra6Var.w0).getFocusedView());
                    ra6Var.c0(false);
                }
            }
            z2 = true;
        } else {
            ra6Var = this;
            z2 = false;
        }
        ca4 ca4Var4 = ra6Var.w0;
        ra6Var.w0 = ca4Var;
        if ((ca4Var4 instanceof b4c) && TextUtils.isEmpty(((b4c) ca4Var4).getText()) && !(ca4Var4 instanceof pe1)) {
            ra6Var.m0(ca4Var4);
        }
        ca4 ca4Var5 = ra6Var.w0;
        kn4 kn4Var = ra6Var.Q0;
        qyb qybVar = ra6Var.o1;
        lc8 lc8Var = ra6Var.P0;
        if (ca4Var5 != null) {
            b6 b6Var = ra6Var.C0;
            ca4Var5.r0 = b6Var;
            ca4Var5.l(b6Var, true);
            ra6Var.D0.bringChildToFront(ra6Var.w0);
            ca4 ca4Var6 = ra6Var.w0;
            if (ca4Var6 instanceof b4c) {
                b4c b4cVar2 = (b4c) ca4Var6;
                b4cVar2.E0 = false;
                b4cVar2.getSwatch().c = qybVar.c;
                ra6Var.o0(b4cVar2.getSwatch(), null);
                ra6Var.setTextWeightRange(b4cVar2);
                lc8Var.setValueOverride(new da6(b4cVar2, (int) (ra6Var.v0.a / 9.0f), (byte) 0));
                lc8Var.setShowPreview(false);
                return true;
            }
            lc8Var.setValueOverride(kn4Var);
            lc8Var.setShowPreview(true);
            qybVar.c = kn4Var.get();
            ra6Var.o0(qybVar, null);
            return true;
        }
        ValueAnimator valueAnimator2 = ra6Var.N0;
        if (valueAnimator2 != null && ra6Var.L0 != 0) {
            valueAnimator2.cancel();
        }
        if (ra6Var.p1) {
            ra6Var.s0(false);
        }
        ra6Var.y0(0);
        lc8Var.setValueOverride(kn4Var);
        lc8Var.setShowPreview(true);
        qybVar.c = kn4Var.get();
        ra6Var.o0(qybVar, null);
        return z2;
    }

    @Override
    public final boolean o() {
        return true;
    }

    public final void o0(qyb qybVar, Integer num) {
        qyb qybVar2 = this.o1;
        if (qybVar2 != qybVar) {
            qybVar2.a = qybVar.a;
            qybVar2.b = qybVar.b;
            qybVar2.c = qybVar.c;
            int i = this.t1;
            jm8.e(i).h(qybVar.a, true);
            jm8.e(i).j(qybVar.c);
        }
        int i2 = qybVar.a;
        ja6 ja6Var = this.A0;
        ja6Var.setColor(i2);
        ja6Var.setBrushSize(qybVar.c);
        int i3 = qybVar2.a;
        if (num != null && num.intValue() != i3) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
            duration.addUpdateListener(new y84(this, num, i3, (byte) 2));
            duration.start();
        } else {
            na6 na6Var = this.G0;
            if (na6Var != null) {
                na6Var.invalidate();
            }
        }
        ca4 ca4Var = this.w0;
        if ((ca4Var instanceof b4c) && !this.C1) {
            ((b4c) ca4Var).setSwatch(new qyb(qybVar.b, qybVar.c, qybVar.a));
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.e().b(this, v18.H5);
    }

    @Override
    public final void onDetachedFromWindow() {
        ke1 ke1Var = this.D1;
        if (ke1Var != null) {
            ke1Var.f(null);
            le1 le1Var = ke1Var.c;
            if (le1Var != null) {
                le1Var.e();
                ke1Var.c = null;
            }
            ke1Var.a.o(false);
        }
        super.onDetachedFromWindow();
        v18.e().n(this, v18.H5);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int J;
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int i7 = 0;
        if (this.N1 != null) {
            if (cm.R1()) {
                J = i6 - this.N1.getMeasuredHeight();
            } else {
                J = (J() + i6) - this.N1.getMeasuredHeight();
            }
            i84 i84Var = this.N1;
            i84Var.layout(0, J, i84Var.getMeasuredWidth(), this.N1.getMeasuredHeight() + J);
        }
        if (!this.z0) {
            i7 = cm.m;
        }
        ja6 ja6Var = this.A0;
        int ceil = (int) Math.ceil((i5 - ja6Var.getMeasuredWidth()) / 2.0f);
        int additionalTop = ((getAdditionalTop() - getAdditionalBottom()) / 2) + le9.w(8.0f, (((i6 - (a.getCurrentActionBarHeight() + i7)) - cm.M(48.0f)) - ja6Var.getMeasuredHeight()) / 2, i7);
        ja6Var.layout(ceil, additionalTop, ja6Var.getMeasuredWidth() + ceil, ja6Var.getMeasuredHeight() + additionalTop);
        wb wbVar = this.B0;
        wbVar.layout(ceil, additionalTop, wbVar.getMeasuredWidth() + ceil, wbVar.getMeasuredHeight() + additionalTop);
        int measuredWidth = ja6Var.getMeasuredWidth();
        ka6 ka6Var = this.D0;
        int measuredWidth2 = ((measuredWidth - ka6Var.getMeasuredWidth()) / 2) + ceil;
        int measuredHeight = ((ja6Var.getMeasuredHeight() - ka6Var.getMeasuredHeight()) / 2) + additionalTop;
        ka6Var.layout(measuredWidth2, measuredHeight, ka6Var.getMeasuredWidth() + measuredWidth2, ka6Var.getMeasuredHeight() + measuredHeight);
        r5c r5cVar = this.E0;
        if (r5cVar != null) {
            r5cVar.layout(measuredWidth2, measuredHeight, ka6Var.getMeasuredWidth() + measuredWidth2, ka6Var.getMeasuredHeight() + measuredHeight);
        }
        b6 b6Var = this.C0;
        b6Var.layout(ceil, additionalTop, b6Var.getMeasuredWidth() + ceil, b6Var.getMeasuredHeight() + additionalTop);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float currentActionBarHeight;
        float f;
        fe1 fe1Var;
        this.t0 = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int currentActionBarHeight2 = (((cm.q.y - a.getCurrentActionBarHeight()) - getAdditionalTop()) - getAdditionalBottom()) - cm.M(48.0f);
        Bitmap bitmap = this.h0;
        if (bitmap != null) {
            f = bitmap.getWidth();
            currentActionBarHeight = bitmap.getHeight();
        } else {
            currentActionBarHeight = (size2 - a.getCurrentActionBarHeight()) - cm.M(48.0f);
            f = size;
        }
        float f2 = size;
        float floor = (float) Math.floor((f2 * currentActionBarHeight) / f);
        float f3 = currentActionBarHeight2;
        if (floor > f3) {
            f2 = (float) Math.floor((f * f3) / currentActionBarHeight);
            floor = f3;
        }
        int i3 = (int) f2;
        int i4 = (int) floor;
        this.A0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        this.B0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        float f4 = f2 / this.v0.a;
        this.u0 = f4;
        ka6 ka6Var = this.D0;
        ka6Var.setScaleX(f4);
        ka6Var.setScaleY(this.u0);
        ka6Var.measure(View.MeasureSpec.makeMeasureSpec((int) this.v0.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) this.v0.b, 1073741824));
        r5c r5cVar = this.E0;
        if (r5cVar != null) {
            r5cVar.measure(View.MeasureSpec.makeMeasureSpec((int) this.v0.a, 1073741824), View.MeasureSpec.makeMeasureSpec((int) this.v0.b, 1073741824));
            this.E0.setScaleX(this.u0);
            this.E0.setScaleY(this.u0);
        }
        z0();
        this.C0.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        measureChild(this.G0, i, i2);
        measureChild(this.P0, i, i2);
        ke1 ke1Var = this.D1;
        if (ke1Var != null && (fe1Var = ke1Var.e) != null) {
            fe1Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        measureChild(this.I0, i, i2);
        measureChild(this.H0, i, View.MeasureSpec.makeMeasureSpec(size2 - Math.max(getPKeyboardHeight(), this.R1), 1073741824));
        FrameLayout frameLayout = this.F0;
        frameLayout.setPadding(frameLayout.getPaddingLeft(), cm.M(12.0f) + cm.m, frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
        measureChild(frameLayout, i, i2);
        this.t0 = false;
        if (cm.M(20.0f) >= 0 && !this.O1 && !this.Q1) {
            this.t0 = true;
            d0();
            this.t0 = false;
        }
        if (cm.M(20.0f) < 0) {
            d0();
        }
        i84 i84Var = this.N1;
        if (i84Var != null) {
            measureChild(i84Var, i, i2);
        }
    }

    @Override
    public final boolean p() {
        return !this.x0;
    }

    public final void p0(float f) {
        this.g0 = f;
        this.F0.setTranslationY(-f);
        this.G0.setTranslationY(f);
    }

    public final void r0(float f, float f2, float f3, float f4, float f5) {
        View view;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        this.m0 = f;
        this.r0 = f4;
        this.s0 = f5;
        this.n0 = f2;
        this.o0 = f3;
        this.p0 = f2;
        float f13 = f3 + 0.0f;
        this.q0 = f13;
        for (int i = 0; i < 4; i++) {
            if (i == 0) {
                view = this.D0;
            } else if (i == 1) {
                view = this.C0;
            } else if (i == 2) {
                view = this.A0;
            } else {
                view = this.B0;
            }
            h07 h07Var = this.l0;
            if (h07Var != null) {
                float f14 = h07Var.c * 1.0f;
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                if (measuredWidth != 0 && measuredHeight != 0) {
                    int i2 = h07Var.k;
                    if (i2 == 90 || i2 == 270) {
                        measuredHeight = measuredWidth;
                        measuredWidth = measuredHeight;
                    }
                    float max = Math.max(f4 / ((int) (h07Var.e * f11)), f5 / ((int) (h07Var.f * f12)));
                    f7 = f14 * max;
                    float C = cyb.C(h07Var.a, measuredWidth, f, max);
                    float f15 = h07Var.c;
                    f8 = (C * f15) + f2;
                    f6 = 1.0f;
                    f9 = (h07Var.b * measuredHeight * f * max * f15) + f13;
                    f10 = h07Var.d + i2;
                } else {
                    return;
                }
            } else {
                f6 = 1.0f;
                if (i == 0) {
                    f7 = this.u0 * 1.0f;
                } else {
                    f7 = 1.0f;
                }
                f8 = f2;
                f9 = f13;
                f10 = 0.0f;
            }
            float f16 = ((-this.R1) / 2.0f) + f9;
            float f17 = f * f7;
            if (Float.isNaN(f17)) {
                f17 = f6;
            }
            view.setScaleX(f17);
            view.setScaleY(f17);
            view.setTranslationX(f8);
            view.setTranslationY(f16);
            view.setRotation(f10);
            view.invalidate();
        }
        z0();
        invalidate();
    }

    @Override
    public final void requestLayout() {
        if (this.t0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void s(v21 v21Var) {
        boolean z = v21Var instanceof p21;
        lc8 lc8Var = this.P0;
        if (!z && !(v21Var instanceof r21)) {
            lc8Var.b(0.05f, 1.0f);
        } else {
            lc8Var.b(0.4f, 1.75f);
        }
        lc8Var.setDrawCenter(!(v21Var instanceof u21));
        ja6 ja6Var = this.A0;
        if (ja6Var.getCurrentBrush() instanceof u21) {
            this.O0 = true;
        }
        ja6Var.setBrush(v21Var);
        qyb qybVar = this.o1;
        int i = qybVar.a;
        qybVar.a = jm8.e(this.t1).c();
        qybVar.c = this.Q0.get();
        o0(qybVar, Integer.valueOf(i));
        this.B0.invalidate();
    }

    public final void s0(final boolean z) {
        float f;
        boolean z2;
        if (this.p1 != z) {
            this.p1 = z;
            j7b j7bVar = this.q1;
            if (j7bVar != null) {
                j7bVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            j7b j7bVar2 = new j7b(new ns4(f));
            this.q1 = j7bVar2;
            k7b k7bVar = new k7b();
            if (!z) {
                f2 = 0.0f;
            }
            k7bVar.i = f2;
            k7bVar.b(1250.0f);
            k7bVar.a(1.0f);
            j7bVar2.m = k7bVar;
            if (!this.P1 && !this.O1) {
                z2 = false;
            } else {
                z2 = true;
            }
            final boolean[] zArr = {z2};
            final float translationY = this.G0.getTranslationY();
            final ViewGroup barView = getBarView();
            this.q1.b(new ey3() {
                @Override
                public final void a(j7b j7bVar3, float f3, float f4) {
                    int i;
                    ra6 ra6Var = ra6.this;
                    na6 na6Var = ra6Var.G0;
                    float f5 = f3 / 1000.0f;
                    ra6Var.r1 = f5;
                    float f6 = ((1.0f - f5) * 0.4f) + 0.6f;
                    ViewGroup viewGroup = barView;
                    viewGroup.setScaleX(f6);
                    viewGroup.setScaleY(f6);
                    viewGroup.setTranslationY((Math.min(ra6Var.r1, 0.25f) * cm.M(16.0f)) / 0.25f);
                    viewGroup.setAlpha(1.0f - (Math.min(ra6Var.r1, 0.25f) / 0.25f));
                    ma6 ma6Var = ra6Var.k1;
                    float f7 = ra6Var.r1;
                    boolean z3 = z;
                    ma6Var.I1(z3, f7);
                    ra6Var.f0.setProgress(ra6Var.r1);
                    ra6Var.e0.setProgress(ra6Var.r1);
                    ra6Var.J0.setTranslationY(cm.M(32.0f) * ra6Var.r1);
                    if (zArr[0]) {
                        float f8 = ra6Var.r1;
                        if (!z3) {
                            f8 = 1.0f - f8;
                        }
                        float M = cm.M(40.0f) * f8;
                        if (z3) {
                            i = 1;
                        } else {
                            i = -1;
                        }
                        na6Var.setTranslationY(translationY - (M * i));
                    }
                    na6Var.invalidate();
                    if (viewGroup == ra6Var.Y0) {
                        ra6Var.H0.invalidate();
                    }
                }
            });
            this.q1.a(new y96(this, z, (byte) 1));
            this.q1.h();
            if (z) {
                ma6 ma6Var = this.k1;
                ma6Var.setVisibility(0);
                ma6Var.setSelectedColorIndex(jm8.e(this.t1).d());
            }
        }
    }

    public void setBlurredBackgroundDrawableForTools(hn0 hn0Var) {
        hn0Var.r(cm.M(4.0f));
        this.K1 = hn0Var;
    }

    public void setDrawShadow(boolean z) {
        this.A1 = z;
        invalidate();
        setClipChildren(!z);
    }

    public void setOffsetTranslationX(float f) {
        if (this.K0 == 0) {
            this.P0.setTranslationX(f);
        }
    }

    public void setOnDoneButtonClickedListener(Runnable runnable) {
        this.y1 = runnable;
    }

    @Override
    public final void t() {
        k96 k96Var;
        if (!this.P1 && !this.O1) {
            Z(true);
            return;
        }
        boolean z = this.O1;
        if (z && (k96Var = ((sr8) this).X1.O1) != null) {
            k96Var.e = true;
        }
        t0(!z ? 1 : 0);
        if (z) {
            ca4 ca4Var = this.w0;
            if (ca4Var instanceof b4c) {
                cm.H3(((b4c) ca4Var).getEditText());
            }
        }
    }

    public final void t0(int i) {
        boolean z;
        pa8 pa8Var = this.Y0;
        if (i == 1) {
            i84 i84Var = this.N1;
            if (i84Var != null && i84Var.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            i84 i84Var2 = this.N1;
            if (i84Var2 != null && i84Var2.g1 != ztc.w0) {
                removeView(i84Var2);
                i84Var2 = null;
                this.N1 = null;
            }
            if (i84Var2 == null) {
                i84 i84Var3 = new i84(null, true, false, false, getContext(), false, null, null, true, this.u1, false, false);
                this.N1 = i84Var3;
                i84Var3.Y0 = true;
                i84Var3.setVisibility(8);
                if (cm.R1()) {
                    this.N1.setForseMultiwindowLayout(true);
                }
                this.N1.setDelegate(new ia6(this));
                addView(this.N1);
            }
            this.N1.setVisibility(0);
            this.O1 = true;
            i84 i84Var4 = this.N1;
            if (this.S1 <= 0) {
                if (cm.R1()) {
                    this.S1 = cm.M(150.0f);
                } else {
                    this.S1 = ep7.d1().getInt("kbd_height", cm.M(200.0f));
                }
            }
            int i2 = this.T1;
            if (i2 <= 0) {
                if (cm.R1()) {
                    i2 = cm.M(150.0f);
                    this.T1 = i2;
                } else {
                    i2 = ep7.d1().getInt("kbd_height_land3", cm.M(200.0f));
                    this.T1 = i2;
                }
            }
            Point point = cm.q;
            if (point.x <= point.y) {
                i2 = this.S1;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) i84Var4.getLayoutParams();
            layoutParams.height = i2;
            i84Var4.setLayoutParams(layoutParams);
            if (!cm.E && !cm.R1()) {
                ca4 ca4Var = this.w0;
                if (ca4Var instanceof b4c) {
                    cm.w1(((b4c) ca4Var).getEditText());
                }
            }
            this.R1 = i2;
            requestLayout();
            k96 k96Var = ((sr8) this).X1.O1;
            if (k96Var != null) {
                k96Var.a();
            }
            r12 emojiButton = pa8Var.getEmojiButton();
            if (emojiButton != null) {
                emojiButton.j(p12.d, true);
            }
            getHeight();
            if (!z && !this.P1) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.R1, 0.0f);
                ofFloat.addUpdateListener(new v96(this, (byte) 1));
                ofFloat.addListener(new ha6(this, (byte) 0));
                ofFloat.start();
                return;
            }
            return;
        }
        r12 emojiButton2 = pa8Var.getEmojiButton();
        if (emojiButton2 != null) {
            emojiButton2.j(p12.e, true);
        }
        i84 i84Var5 = this.N1;
        if (i84Var5 != null) {
            this.O1 = false;
            if (cm.D || cm.E) {
                i84Var5.setVisibility(8);
            }
        }
        if (i == 0) {
            this.R1 = 0;
        }
        k96 k96Var2 = ((sr8) this).X1.O1;
        if (k96Var2 != null) {
            k96Var2.a();
        }
        requestLayout();
        getHeight();
    }

    @Override
    public final void u(float f, float f2, float[] fArr) {
        Point point = cm.q;
        double d = f - (point.x / 2.0f);
        double radians = (float) Math.toRadians(-this.D0.getRotation());
        double d2 = f2 - (point.y / 2.0f);
        fArr[0] = (point.x / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        fArr[1] = (point.y / 2.0f) + ((float) wz8.d(radians, d2, Math.sin(radians) * d));
    }

    public final void u0(Runnable runnable, ra6 ra6Var, int i, int i2, int i3) {
        o8 o8Var = this.v1;
        if (o8Var != null && o8Var.isShowing()) {
            this.v1.d(true);
            return;
        }
        if (this.w1 == null) {
            this.x1 = new Rect();
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(getContext(), this.u1);
            this.w1 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(true);
            this.w1.setBackgroundColor(-14145495);
            this.w1.setOnTouchListener(new c7(this, (byte) 7));
            this.w1.setDispatchKeyEventListener(new x96(this));
            this.w1.setShownFromBottom(true);
        }
        this.w1.d();
        runnable.run();
        if (this.v1 == null) {
            o8 o8Var2 = new o8(this.w1, -2, -2);
            this.v1 = o8Var2;
            o8Var2.b = true;
            o8Var2.setAnimationStyle(2131755191);
            this.v1.setOutsideTouchable(true);
            this.v1.setClippingEnabled(true);
            this.v1.setInputMethodMode(2);
            this.v1.setSoftInputMode(0);
            this.v1.getContentView().setFocusableInTouchMode(true);
            this.v1.setOnDismissListener(new z6(this, (byte) 5));
        }
        this.w1.measure(View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), Integer.MIN_VALUE));
        this.v1.setFocusable(true);
        this.v1.showAtLocation(ra6Var, i, i2 - (this.w1.getMeasuredWidth() / 2), i3 - this.w1.getMeasuredHeight());
        o8.i(this.w1);
    }

    @Override
    public final void updateColors() {
        this.s1.setColor(-15132391);
    }

    @Override
    public final int[] v(ca4 ca4Var) {
        return b0(ca4Var);
    }

    public final void v0(boolean z) {
        float f;
        if (this.i1 != z) {
            this.i1 = z;
            j7b j7bVar = this.j1;
            if (j7bVar != null) {
                j7bVar.d();
            }
            float f2 = 1000.0f;
            if (z) {
                f = 0.0f;
            } else {
                f = 1000.0f;
            }
            j7b j7bVar2 = new j7b(new ns4(f));
            this.j1 = j7bVar2;
            k7b k7bVar = new k7b();
            if (!z) {
                f2 = 0.0f;
            }
            k7bVar.i = f2;
            k7bVar.b(1250.0f);
            k7bVar.a(1.0f);
            j7bVar2.m = k7bVar;
            if (z) {
                bb8 bb8Var = this.Z0;
                bb8Var.setAlpha(0.0f);
                bb8Var.setVisibility(0);
            }
            this.j1.b(new z20(this, (byte) 5));
            this.j1.a(new y96(this, z, (byte) 0));
            this.j1.h();
        }
    }

    @Override
    public final jm8 w() {
        return jm8.e(this.t1);
    }

    public final void w0() {
        ke1 ke1Var = this.D1;
        if (ke1Var != null) {
            ke1Var.b.f();
            le1 le1Var = ke1Var.c;
            if (le1Var != null) {
                le1Var.e();
                ke1Var.c = null;
            }
        }
        this.A0.h();
        this.D0.setVisibility(8);
        this.C0.setVisibility(8);
        this.k0.postRunnable(new ur3((byte) 19));
    }

    public final PointF x0(ca4 ca4Var) {
        float f = 200.0f;
        h07 h07Var = this.l0;
        if (h07Var != null) {
            f = 200.0f / h07Var.c;
        }
        if (ca4Var != null) {
            PointF position = ca4Var.getPosition();
            return new PointF(position.x + f, position.y + f);
        }
        float f2 = 100.0f;
        if (h07Var != null) {
            f2 = 100.0f / h07Var.c;
        }
        PointF V = V();
        while (true) {
            int i = 0;
            boolean z = false;
            while (true) {
                ka6 ka6Var = this.D0;
                if (i >= ka6Var.getChildCount()) {
                    break;
                }
                View childAt = ka6Var.getChildAt(i);
                if (childAt instanceof ca4) {
                    PointF position2 = ((ca4) childAt).getPosition();
                    if (((float) Math.sqrt(Math.pow(position2.y - V.y, 2.0d) + Math.pow(position2.x - V.x, 2.0d))) < f2) {
                        z = true;
                    }
                }
                i++;
            }
            if (!z) {
                return V;
            }
            V = new PointF(V.x + f, V.y + f);
        }
    }

    public final void y0(int i) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        boolean z;
        if (this.K0 != i && this.L0 != i) {
            ValueAnimator valueAnimator = this.N0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i2 = this.K0;
            ViewGroup viewGroup3 = this.Y0;
            ViewGroup viewGroup4 = this.X0;
            if (i2 == 0) {
                viewGroup = viewGroup4;
            } else if (i2 == 2) {
                viewGroup = viewGroup3;
            } else {
                viewGroup = null;
            }
            this.L0 = i;
            if (i == 0) {
                viewGroup2 = viewGroup4;
            } else if (i == 2) {
                viewGroup2 = viewGroup3;
            } else {
                viewGroup2 = null;
            }
            int i3 = this.t1;
            jm8 e = jm8.e(i3);
            boolean z2 = true;
            if (i == 2) {
                z = true;
            } else {
                z = false;
            }
            if (e.l != z) {
                e.l = z;
                if (z) {
                    e.i(-1, false);
                } else {
                    e.i(e.a.getInt("brush", 0), false);
                }
            }
            int c = jm8.e(i3).c();
            qyb qybVar = this.o1;
            qybVar.a = c;
            if (i == 2) {
                z2 = false;
            }
            this.C1 = z2;
            o0(qybVar, null);
            this.C1 = false;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            this.N0 = duration;
            duration.setInterpolator(i83.f);
            this.N0.addUpdateListener(new il(this, viewGroup, viewGroup2, (byte) 2));
            this.N0.addListener(new gs1(this, viewGroup, viewGroup2, i, (byte) 3));
            this.N0.start();
        }
    }

    @Override
    public final void z() {
        u0(new u96(this, (byte) 5), this, 53, 0, getHeight());
    }

    public final void z0() {
        int i = 0;
        while (true) {
            ka6 ka6Var = this.D0;
            if (i < ka6Var.getChildCount()) {
                View childAt = ka6Var.getChildAt(i);
                if (childAt != this.w0) {
                    if (childAt instanceof ca4) {
                        ca4 ca4Var = (ca4) childAt;
                        if (!ca4Var.q0 && ca4Var.o0 <= 0.0f) {
                        }
                    }
                    i++;
                }
                ((ca4) childAt).m();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void C() {
    }

    @Override
    public final void f() {
    }

    @Override
    public final void g() {
    }

    public FrameLayout getCaptionsBulletinContainer() {
        return this;
    }

    public View getView() {
        return this;
    }

    @Override
    public final void x() {
    }

    @Override
    public final void B(boolean z) {
    }

    @Override
    public final void d(boolean z) {
    }

    @Override
    public final void e(boolean z) {
    }

    @Override
    public final void j(boolean z) {
    }
}
