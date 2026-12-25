package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_checkUsername;
public final class vh4 extends FrameLayout implements c76 {
    public static final int V0 = 0;
    public boolean A0;
    public float B0;
    public float C0;
    public boolean D0;
    public final Rect E0;
    public final qh4[] F0;
    public int G0;
    public final uh4 H;
    public int H0;
    public int I;
    public int I0;
    public String J;
    public int J0;
    public boolean K;
    public int[] K0;
    public final Drawable L;
    public int[] L0;
    public final b6 M;
    public String[] M0;
    public final ci4 N;
    public float N0;
    public final mh4 O;
    public final Paint O0;
    public final me P;
    public final TextPaint P0;
    public final ArrayList Q;
    public Drawable Q0;
    public final ArrayList R;
    public final ih4 R0;
    public final ArrayList S;
    public boolean S0;
    public rh4 T;
    public boolean T0;
    public qh7 U;
    public boolean U0;
    public ArrayList V;
    public ArrayList W;
    public final int a;
    public boolean a0;
    public final z6c b;
    public boolean b0;
    public final yg0 c;
    public boolean c0;
    public final pn d;
    public boolean d0;
    public final ph4[] e;
    public int e0;
    public final TextView[] f;
    public boolean f0;
    public int g0;
    public final boolean[] h;
    public float h0;
    public float i0;
    public float j0;
    public int k0;
    public int l0;
    public int m0;
    public final TextView n;
    public int n0;
    public int o0;
    public float p0;
    public ValueAnimator q0;
    public final TextView r;
    public float r0;
    public final TextView s;
    public float s0;
    public float t0;
    public float u0;
    public float v0;
    public final bo w;
    public float w0;
    public final TextView x;
    public float x0;
    public final uh4 y;
    public float y0;
    public float z0;

    public vh4(int i, z6c z6cVar, Context context) {
        super(context);
        this.e = new ph4[3];
        this.f = new TextView[3];
        this.h = new boolean[3];
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.S = new ArrayList();
        this.j0 = 1.0f;
        this.p0 = 1.0f;
        this.E0 = new Rect();
        this.F0 = new qh4[4];
        int i2 = 0;
        this.K0 = new int[0];
        this.L0 = new int[0];
        this.M0 = new String[0];
        this.O0 = new Paint(1);
        this.P0 = new TextPaint(1);
        this.R0 = new ih4(this, (byte) 0);
        this.a = i;
        this.b = z6cVar;
        setWillNotDraw(false);
        yg0 yg0Var = new yg0(context);
        this.c = yg0Var;
        yg0Var.setRoundRadius(cn.M(8.0f));
        addView(yg0Var);
        int i3 = d7c.A6;
        TextView textView = new TextView(context);
        z(textView, 15, i3);
        this.n = textView;
        v28.i(textView);
        textView.setTypeface(cn.o());
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setCompoundDrawablePadding(cn.M(3.0f));
        addView(textView);
        pn pnVar = new pn(cn.M(16.0f), textView);
        this.d = pnVar;
        pnVar.setBounds(0, 0, cn.M(16.0f), cn.M(16.0f));
        int i4 = d7c.k9;
        TextView textView2 = new TextView(context);
        z(textView2, 13, i4);
        this.r = textView2;
        textView2.setSingleLine(true);
        addView(textView2);
        TextView textView3 = new TextView(context);
        z(textView3, 13, i4);
        this.s = textView3;
        textView3.setSingleLine(true);
        textView3.setCompoundDrawablePadding(cn.M(3.0f));
        Drawable mutate = context.getDrawable(2131232439).mutate();
        this.L = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(d7c.u0(i4, z6cVar), PorterDuff.Mode.SRC_IN));
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        textView3.setCompoundDrawables(mutate, null, null, null);
        addView(textView3);
        uh4 uh4Var = new uh4(i4, z6cVar, context);
        this.y = uh4Var;
        uh4Var.setSingleLine(true);
        uh4Var.setEllipsize(truncateAt);
        addView(uh4Var);
        uh4 uh4Var2 = new uh4(d7c.s6, z6cVar, context);
        this.H = uh4Var2;
        uh4Var2.setMaxLines(2);
        uh4Var2.setEllipsize(truncateAt);
        int i5 = d7c.D6;
        uh4Var2.setLinkTextColor(d7c.u0(i5, z6cVar));
        addView(uh4Var2);
        bo boVar = new bo(context);
        boVar.setCacheType(26);
        z(boVar, 15, d7c.a9);
        this.w = boVar;
        v28.i(boVar);
        boVar.setMaxLines(3);
        boVar.setEllipsize(truncateAt);
        boVar.setGravity(8388659);
        addView(boVar);
        b6 b6Var = new b6(context, (byte) 13);
        this.M = b6Var;
        final ci4 ci4Var = new ci4(context, z6cVar);
        this.N = ci4Var;
        ci4Var.setMonoCopier(new jh4(this));
        ci4Var.setOnLinkPressListener(new sj6(this) {
            public final vh4 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                qh7 qh7Var;
                boolean b;
                String url;
                byte b2 = r3;
                vh4 vh4Var = this.b;
                switch (b2) {
                    case 0:
                        rh4 rh4Var = vh4Var.T;
                        if (rh4Var != null && (qh7Var = vh4Var.U) != null) {
                            if (!((j08) rh4Var).Z1(qh7Var, clickableSpan)) {
                                ((j08) vh4Var.T).u3.f(ci4Var, vh4Var.U, vh4Var.V, clickableSpan, false);
                                return;
                            }
                            return;
                        }
                        clickableSpan.onClick(vh4Var.N);
                        return;
                    default:
                        if (vh4Var.T != null && vh4Var.U != null) {
                            ci4 ci4Var2 = ci4Var;
                            ci4Var2.performHapticFeedback(0);
                            rh4 rh4Var2 = vh4Var.T;
                            qh7 qh7Var2 = vh4Var.U;
                            ArrayList arrayList = vh4Var.V;
                            j08 j08Var = (j08) rh4Var2;
                            o08 o08Var = j08Var.F3;
                            l08 l08Var = (l08) o08Var.Z.get(o08.I1(j08Var.q3, qh7Var2));
                            if (l08Var != null) {
                                b = l08Var.b();
                            } else {
                                b = o08Var.Y.b();
                            }
                            if (!b) {
                                d18 d18Var = j08Var.u3;
                                o08 o08Var2 = d18Var.a;
                                if (clickableSpan != null && o08Var2.getParentActivity() != null) {
                                    if (clickableSpan instanceof fsc) {
                                        if (!d18Var.c(qh7Var2, clickableSpan)) {
                                            d18Var.f(ci4Var2, qh7Var2, arrayList, clickableSpan, true);
                                            return;
                                        }
                                        return;
                                    } else if (clickableSpan instanceof jx4) {
                                        jx4 jx4Var = (jx4) clickableSpan;
                                        d18Var.j(ci4Var2, qh7Var2, arrayList, jx4Var, jx4Var.b);
                                        return;
                                    } else if (clickableSpan instanceof csc) {
                                        String url2 = ((csc) clickableSpan).getURL();
                                        if (url2 != null) {
                                            if (url2.startsWith("tel:")) {
                                                d18Var.l(ci4Var2, clickableSpan, url2.substring(4));
                                                return;
                                            } else if (url2.startsWith("tonaddress:")) {
                                                d18Var.m(ci4Var2, clickableSpan, url2.substring(11));
                                                return;
                                            } else if (url2.startsWith("card:")) {
                                                d18Var.i(ci4Var2, clickableSpan, url2.substring(5));
                                                return;
                                            } else if (!url2.startsWith("/") && !url2.startsWith("video") && !url2.startsWith("audio")) {
                                                if (url2.startsWith("@")) {
                                                    String substring = url2.substring(1);
                                                    vv1 d = d18Var.d(ci4Var2, clickableSpan);
                                                    TLObject g2 = d18Var.a().g2(substring);
                                                    op1 op1Var = new op1(d18Var, d, ci4Var2, substring, clickableSpan, (byte) 7);
                                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(o08Var2.getCurrentAccount());
                                                    TLMethod_account_checkUsername tLMethod_account_checkUsername = new TLMethod_account_checkUsername();
                                                    tLMethod_account_checkUsername.username = substring;
                                                    d.b = new xx2(connectionsManager, connectionsManager.sendRequest(tLMethod_account_checkUsername, new kq0(d18Var, g2, op1Var, substring, connectionsManager, d, (byte) 4)), (byte) 2);
                                                    d.d();
                                                    return;
                                                }
                                                d18Var.k(ci4Var2, qh7Var2, arrayList, clickableSpan, url2);
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        return;
                                    } else if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                        if (url.startsWith("tel:")) {
                                            d18Var.l(ci4Var2, clickableSpan, url.substring(4));
                                            return;
                                        } else {
                                            d18Var.k(ci4Var2, qh7Var2, arrayList, clickableSpan, url);
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        ci4Var.setOnLinkLongPressListener(new sj6(this) {
            public final vh4 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                qh7 qh7Var;
                boolean b;
                String url;
                byte b2 = r3;
                vh4 vh4Var = this.b;
                switch (b2) {
                    case 0:
                        rh4 rh4Var = vh4Var.T;
                        if (rh4Var != null && (qh7Var = vh4Var.U) != null) {
                            if (!((j08) rh4Var).Z1(qh7Var, clickableSpan)) {
                                ((j08) vh4Var.T).u3.f(ci4Var, vh4Var.U, vh4Var.V, clickableSpan, false);
                                return;
                            }
                            return;
                        }
                        clickableSpan.onClick(vh4Var.N);
                        return;
                    default:
                        if (vh4Var.T != null && vh4Var.U != null) {
                            ci4 ci4Var2 = ci4Var;
                            ci4Var2.performHapticFeedback(0);
                            rh4 rh4Var2 = vh4Var.T;
                            qh7 qh7Var2 = vh4Var.U;
                            ArrayList arrayList = vh4Var.V;
                            j08 j08Var = (j08) rh4Var2;
                            o08 o08Var = j08Var.F3;
                            l08 l08Var = (l08) o08Var.Z.get(o08.I1(j08Var.q3, qh7Var2));
                            if (l08Var != null) {
                                b = l08Var.b();
                            } else {
                                b = o08Var.Y.b();
                            }
                            if (!b) {
                                d18 d18Var = j08Var.u3;
                                o08 o08Var2 = d18Var.a;
                                if (clickableSpan != null && o08Var2.getParentActivity() != null) {
                                    if (clickableSpan instanceof fsc) {
                                        if (!d18Var.c(qh7Var2, clickableSpan)) {
                                            d18Var.f(ci4Var2, qh7Var2, arrayList, clickableSpan, true);
                                            return;
                                        }
                                        return;
                                    } else if (clickableSpan instanceof jx4) {
                                        jx4 jx4Var = (jx4) clickableSpan;
                                        d18Var.j(ci4Var2, qh7Var2, arrayList, jx4Var, jx4Var.b);
                                        return;
                                    } else if (clickableSpan instanceof csc) {
                                        String url2 = ((csc) clickableSpan).getURL();
                                        if (url2 != null) {
                                            if (url2.startsWith("tel:")) {
                                                d18Var.l(ci4Var2, clickableSpan, url2.substring(4));
                                                return;
                                            } else if (url2.startsWith("tonaddress:")) {
                                                d18Var.m(ci4Var2, clickableSpan, url2.substring(11));
                                                return;
                                            } else if (url2.startsWith("card:")) {
                                                d18Var.i(ci4Var2, clickableSpan, url2.substring(5));
                                                return;
                                            } else if (!url2.startsWith("/") && !url2.startsWith("video") && !url2.startsWith("audio")) {
                                                if (url2.startsWith("@")) {
                                                    String substring = url2.substring(1);
                                                    vv1 d = d18Var.d(ci4Var2, clickableSpan);
                                                    TLObject g2 = d18Var.a().g2(substring);
                                                    op1 op1Var = new op1(d18Var, d, ci4Var2, substring, clickableSpan, (byte) 7);
                                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(o08Var2.getCurrentAccount());
                                                    TLMethod_account_checkUsername tLMethod_account_checkUsername = new TLMethod_account_checkUsername();
                                                    tLMethod_account_checkUsername.username = substring;
                                                    d.b = new xx2(connectionsManager, connectionsManager.sendRequest(tLMethod_account_checkUsername, new kq0(d18Var, g2, op1Var, substring, connectionsManager, d, (byte) 4)), (byte) 2);
                                                    d.d();
                                                    return;
                                                }
                                                d18Var.k(ci4Var2, qh7Var2, arrayList, clickableSpan, url2);
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        return;
                                    } else if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                        if (url.startsWith("tel:")) {
                                            d18Var.l(ci4Var2, clickableSpan, url.substring(4));
                                            return;
                                        } else {
                                            d18Var.k(ci4Var2, qh7Var2, arrayList, clickableSpan, url);
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        ci4Var.setTextSize(1, xwa.S0);
        f8c.X(ci4Var, i3, z6cVar);
        ci4Var.setLinkTextColor(d7c.u0(i5, z6cVar));
        ci4Var.setIncludeFontPadding(false);
        ci4Var.setGravity(8388659);
        v28.i(ci4Var);
        b6Var.addView(ci4Var);
        addView(b6Var);
        int i6 = d7c.h6;
        TextView textView4 = new TextView(context);
        z(textView4, 15, i6);
        this.x = textView4;
        textView4.setText(uo6.M0(2131744895, null));
        textView4.setSingleLine(true);
        addView(textView4);
        me meVar = new me((byte) 20, context, this);
        this.P = meVar;
        mh4 mh4Var = new mh4(context, (byte) 0);
        this.O = mh4Var;
        mh4Var.setHorizontalScrollBarEnabled(false);
        mh4Var.setLayoutDirection(0);
        mh4Var.addView(meVar, new FrameLayout.LayoutParams(-2, -1));
        mh4Var.setVisibility(4);
        mh4Var.setOnScrollChangeListener(new cx(this, (byte) 1));
        addView(mh4Var);
        int i7 = 0;
        while (true) {
            ph4[] ph4VarArr = this.e;
            if (i7 >= ph4VarArr.length) {
                break;
            }
            ph4 ph4Var = new ph4(context);
            ph4VarArr[i7] = ph4Var;
            ph4Var.setRoundRadius(cn.M(8.0f));
            ph4Var.getImageReceiver().n1 = (byte) 1;
            addView(ph4Var);
            i7++;
        }
        while (true) {
            TextView[] textViewArr = this.f;
            if (i2 < textViewArr.length) {
                TextView nh4Var = new nh4(context);
                z(nh4Var, 12, d7c.A6);
                nh4Var.setTextColor(-1);
                nh4Var.setGravity(17);
                textViewArr[i2] = nh4Var;
                addView(nh4Var);
                i2++;
            } else {
                this.P0.setTextSize(cn.M(12.0f));
                this.P0.setTypeface(cn.o());
                this.P0.setColor(-1);
                a();
                return;
            }
        }
    }

    public static String E(qh7 qh7Var) {
        TLRPC.Document I0 = qh7Var.I0();
        if (qh7.X4(qh7Var.k) && I0 != null) {
            ArrayList<TLRPC.DocumentAttribute> arrayList = I0.attributes;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i);
                i++;
                TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                if (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo) {
                    return cn.h0((int) documentAttribute2.duration, false, false);
                }
            }
        }
        return null;
    }

    public static java.lang.CharSequence F(int r2, android.text.TextPaint r3, java.lang.CharSequence r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vh4.F(int, android.text.TextPaint, java.lang.CharSequence):java.lang.CharSequence");
    }

    public static SpannableStringBuilder G(CharSequence charSequence, TextPaint textPaint, float f, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("￼ ");
        nr2 nr2Var = new nr2(2131232423, 0);
        nr2Var.c(Math.round(textPaint.getTextSize() * 1.15f));
        nr2Var.s = f;
        if (i != 0) {
            nr2Var.y = i;
        }
        spannableStringBuilder.setSpan(nr2Var, 0, 1, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    public static float c(qh7 qh7Var) {
        int i;
        int i2;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TLRPC.Document I0 = qh7Var.I0();
        if (I0 != null) {
            ArrayList<TLRPC.DocumentAttribute> arrayList2 = I0.attributes;
            int size = arrayList2.size();
            i = 0;
            i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                TLRPC.DocumentAttribute documentAttribute = arrayList2.get(i3);
                i3++;
                TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                if ((documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo) || (documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize)) {
                    i = documentAttribute2.w;
                    i2 = documentAttribute2.h;
                }
            }
        } else {
            i = 0;
            i2 = 0;
        }
        if (i <= 0 || i2 <= 0) {
            TLRPC.Photo s = s(qh7Var);
            TLRPC.PhotoSize photoSize = null;
            if (s != null) {
                arrayList = s.sizes;
            } else if (I0 != null) {
                arrayList = I0.thumbs;
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                photoSize = mk4.y(arrayList, cn.b1(false), false, null, false);
            }
            if (photoSize != null) {
                i = photoSize.w;
                i2 = photoSize.h;
            }
        }
        if (i > 0 && i2 > 0) {
            return i / i2;
        }
        return 1.0f;
    }

    public static int l() {
        return cn.M(xwa.S0 + 44);
    }

    public static int n() {
        if (uo6.a0) {
            return cn.M(14.0f);
        }
        return l();
    }

    public static boolean o(qh7 qh7Var) {
        if (qh7Var.I1 != null) {
            return true;
        }
        TLRPC.Photo s = s(qh7Var);
        if (s != null) {
            return !s.sizes.isEmpty();
        }
        TLRPC.Document I0 = qh7Var.I0();
        if (I0 != null && !I0.thumbs.isEmpty()) {
            return true;
        }
        return false;
    }

    public static TLRPC.Photo s(qh7 qh7Var) {
        TLRPC.Photo photo;
        TLRPC.WebPage webPage;
        TLRPC.Message message = qh7Var.k;
        if (message != null && message.rich_message != null) {
            return qh7.G1(message);
        }
        TLRPC.MessageMedia r1 = qh7.r1(message);
        if (r1 != null) {
            photo = r1.photo;
        } else {
            photo = null;
        }
        if (photo == null && r1 != null && (webPage = r1.webpage) != null) {
            return webPage.photo;
        }
        return photo;
    }

    public static int t() {
        return Math.max(11, xwa.S0 - 1);
    }

    public static float u(float f, float f2, float f3) {
        return Math.max(0.0f, Math.min(1.0f, (f - f2) / (f3 - f2)));
    }

    public static boolean y(defpackage.yg0 r13, defpackage.qh7 r14, int r15, boolean r16, java.lang.String r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vh4.y(yg0, qh7, int, boolean, java.lang.String, boolean):boolean");
    }

    public final float A(float f, float f2) {
        float f3 = this.p0;
        if (f3 >= 1.0f) {
            return f2;
        }
        return cn.V1(f, f2, f3);
    }

    public final void B() {
        qh7 qh7Var;
        float f;
        boolean z;
        rh4 rh4Var = this.T;
        if (rh4Var != null && (qh7Var = this.U) != null) {
            j08 j08Var = (j08) rh4Var;
            o08 o08Var = j08Var.F3;
            l08 l08Var = (l08) o08Var.Z.get(o08.I1(j08Var.q3, qh7Var));
            if (l08Var == null) {
                l08Var = o08Var.Y;
            }
            float f2 = l08Var.a;
            j08 j08Var2 = (j08) this.T;
            l08 l08Var2 = (l08) j08Var2.F3.a0.get(o08.I1(j08Var2.q3, this.U));
            if (l08Var2 != null) {
                f = l08Var2.a;
            } else {
                f = 0.0f;
            }
            float max = Math.max(0.0f, Math.min(1.0f, f2));
            float max2 = Math.max(0.0f, Math.min(1.0f, f));
            if (this.h0 != max || this.i0 != max2) {
                this.h0 = max;
                this.i0 = max2;
                if (max >= 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.c0 && z != this.S0) {
                    this.S0 = z;
                    int i = 0;
                    while (true) {
                        ArrayList arrayList = this.S;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        ArrayList arrayList2 = this.Q;
                        if (i >= arrayList2.size()) {
                            break;
                        }
                        if (qh7.X4(((qh7) arrayList.get(i)).k)) {
                            ImageReceiver imageReceiver = ((yg0) arrayList2.get(i)).getImageReceiver();
                            imageReceiver.x0 = z;
                            if (z) {
                                imageReceiver.v0(false);
                            } else {
                                imageReceiver.w0();
                                tb2.e((View) arrayList2.get(i));
                            }
                        }
                        i++;
                    }
                    C();
                }
                requestLayout();
                invalidate();
            }
        }
    }

    public final void C() {
        int i;
        ih4 ih4Var = this.R0;
        cn.r(ih4Var);
        if (isAttachedToWindow() && this.c0 && this.S0) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                ArrayList arrayList = this.S;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ArrayList arrayList2 = this.Q;
                if (i2 >= arrayList2.size()) {
                    break;
                }
                if (qh7.X4(((qh7) arrayList.get(i2)).k)) {
                    ho l = ((yg0) arrayList2.get(i2)).getImageReceiver().l();
                    if (l != null && (i = l.d[4]) > 0) {
                        ((nh4) this.R.get(i2)).d(cn.h0(Math.max(0, (i - l.o()) / 1000), false, false));
                    }
                    z = true;
                }
                i2++;
            }
            if (z) {
                cn.h3(ih4Var, 250L);
            }
        }
    }

    public final void D(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        long j;
        k93 k93Var;
        if (this.U != null) {
            int i = this.I;
            String str = this.J;
            boolean z8 = this.K;
            v();
            if (i == this.I && TextUtils.equals(str, this.J) && z8 == this.K) {
                return;
            }
            boolean z9 = false;
            if (z8 != this.K) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z && isAttachedToWindow() && isLaidOut() && getHeight() > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            uh4 uh4Var = this.H;
            uh4 uh4Var2 = this.y;
            if (z3) {
                this.r0 = this.v0;
                this.s0 = this.w0;
                this.t0 = this.x0;
                this.u0 = this.y0;
                this.C0 = A(this.C0, this.B0);
                w();
                qh4[] qh4VarArr = this.F0;
                if (z2) {
                    qh4VarArr[0] = qh4.a(this.w);
                    qh4 a = qh4.a(this.M);
                    qh4VarArr[1] = a;
                    if (a != null) {
                        a.c = true;
                    }
                }
                qh4VarArr[2] = qh4.a(uh4Var2);
                qh4VarArr[3] = qh4.a(uh4Var);
            }
            if (uh4Var.getVisibility() == 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (uh4Var2.getVisibility() == 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z2) {
                f();
            }
            g();
            if (z3 && !z4 && uh4Var.getVisibility() == 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.A0 = z6;
            if (z3 && !z5 && uh4Var2.getVisibility() == 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            this.D0 = z7;
            if (!z3) {
                i();
                requestLayout();
                return;
            }
            ValueAnimator valueAnimator = this.q0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.p0 = 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.q0 = ofFloat;
            ofFloat.addUpdateListener(new lh4(this, (byte) 0));
            this.q0.addListener(new xi2(this, (byte) 25));
            if (this.A0 || this.D0) {
                z9 = true;
            }
            ValueAnimator valueAnimator2 = this.q0;
            if (z9) {
                j = 380;
            } else {
                j = 320;
            }
            valueAnimator2.setDuration(j);
            ValueAnimator valueAnimator3 = this.q0;
            if (z9) {
                k93Var = k93.f;
            } else {
                k93Var = k93.h;
            }
            valueAnimator3.setInterpolator(k93Var);
            this.q0.start();
            requestLayout();
        }
    }

    public final void a() {
        int i = this.J0;
        int i2 = xwa.S0;
        if (i == i2) {
            return;
        }
        this.J0 = i2;
        float f = (((i2 * 2.0f) + 13.0f) / 3.0f) * 0.8666667f;
        this.n.setTextSize(1, y50.A(i2, 2.0f, 13.0f, 3.0f));
        this.r.setTextSize(1, f);
        TextView textView = this.s;
        textView.setTextSize(1, f);
        float f2 = f / 13.0f;
        Drawable drawable = this.L;
        drawable.setBounds(0, 0, Math.round(drawable.getIntrinsicWidth() * f2), Math.round(drawable.getIntrinsicHeight() * f2));
        textView.setCompoundDrawables(drawable, null, null, null);
        this.w.setTextSize(1, t());
        this.N.setTextSize(1, xwa.S0);
        this.x.setTextSize(1, t());
        this.y.setTextSize(1, f);
        this.H.setTextSize(1, xwa.S0 - 1);
    }

    public final void b(boolean z) {
        int M = cn.M(8.0f);
        ph4[] ph4VarArr = this.e;
        if (!z) {
            ph4VarArr[0].getImageReceiver().q0(M, 0, 0, M);
            ph4VarArr[1].getImageReceiver().q0(0, M, 0, 0);
            ph4VarArr[2].getImageReceiver().q0(0, 0, M, 0);
            return;
        }
        for (ph4 ph4Var : ph4VarArr) {
            ph4Var.setRoundRadius(M);
        }
    }

    @Override
    public final void d(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float M;
        float f4 = this.N0;
        if (f4 == 0.0f) {
            super.dispatchDraw(canvas);
            k(canvas);
            j(canvas);
            return;
        }
        boolean z = uo6.a0;
        int width = getWidth();
        int height = getHeight();
        if (z) {
            float f5 = width;
            f = f5;
            f2 = f5 - f4;
        } else {
            f = f4;
            f2 = 0.0f;
        }
        int i = d7c.xi;
        z6c z6cVar = this.b;
        int u0 = d7c.u0(i, z6cVar);
        Paint paint = this.O0;
        paint.setColor(u0);
        float f6 = height;
        canvas.drawRect(f2, 0.0f, f, f6, paint);
        if (this.Q0 == null) {
            Drawable mutate = getContext().getDrawable(2131232465).mutate();
            this.Q0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        String M0 = uo6.M0(2131747877, null);
        float f7 = 1.0f;
        float min = Math.min(1.0f, f4 / cn.M(88.0f));
        if (z) {
            f3 = 2.0f;
            M = width - (cn.M(88.0f) / 2.0f);
        } else {
            f3 = 2.0f;
            M = cn.M(88.0f) / 2.0f;
        }
        float f8 = f6 / f3;
        canvas.save();
        canvas.clipRect(f2, 0.0f, f, f6);
        float V1 = cn.V1(0.6f, 1.0f, min);
        if (min >= 1.0f) {
            f7 = 1.1f;
        }
        float f9 = V1 * f7;
        int M2 = cn.M(24.0f);
        canvas.save();
        canvas.scale(f9, f9, M, f8 - cn.M(8.0f));
        float f10 = M2 / f3;
        this.Q0.setBounds((int) (M - f10), (int) ((f8 - cn.M(8.0f)) - f10), (int) (M + f10), (int) ((f8 - cn.M(8.0f)) + f10));
        int i2 = (int) (min * 255.0f);
        this.Q0.setAlpha(i2);
        this.Q0.draw(canvas);
        canvas.restore();
        TextPaint textPaint = this.P0;
        textPaint.setAlpha(i2);
        canvas.drawText(M0, M - (textPaint.measureText(M0) / f3), f8 + cn.M(18.0f), textPaint);
        canvas.restore();
        canvas.save();
        if (z) {
            f4 = -f4;
        }
        canvas.translate(f4, 0.0f);
        paint.setColor(d7c.u0(d7c.X5, z6cVar));
        canvas.drawRect(0.0f, 0.0f, width, f6, paint);
        super.dispatchDraw(canvas);
        k(canvas);
        j(canvas);
        canvas.restore();
    }

    @Override
    public final void e(Canvas canvas, float f) {
        this.T0 = true;
        draw(canvas);
        this.T0 = false;
    }

    public final void f() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vh4.f():void");
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vh4.g():void");
    }

    @Override
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public ArrayList<qh7> getMedia() {
        return this.S;
    }

    public qh7 getMessage() {
        return this.U;
    }

    public int getMorphHeight() {
        return Math.round(cn.Y1(this.h0, this.k0, this.l0));
    }

    public float getProgress() {
        return this.h0;
    }

    public float getShowMoreBottom() {
        TextView textView = this.x;
        return (textView.getScaleY() * textView.getMeasuredHeight()) + textView.getY();
    }

    public final boolean h(qh7 qh7Var) {
        if (qh7.X4(qh7Var.k) && !qh7Var.s4()) {
            boolean z = xwa.a;
            if (ml6.e(1024) && !qh7Var.J3() && !qh7Var.C2()) {
                if (!qh7Var.z0 && !qh7Var.y0) {
                    if (qh7Var.B() && gx3.q(this.a).d(qh7Var)) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final void i() {
        ValueAnimator valueAnimator = this.q0;
        if (valueAnimator != null) {
            this.q0 = null;
            valueAnimator.cancel();
        }
        this.p0 = 1.0f;
        this.A0 = false;
        this.D0 = false;
        w();
    }

    public final void j(Canvas canvas) {
        if (this.f0 && !this.T0) {
            float Y1 = cn.Y1(this.h0, cn.M(14.0f), l());
            if (uo6.a0) {
                canvas.drawLine(0.0f, getHeight() - 1, getWidth() - Y1, getHeight() - 1, d7c.h0);
            } else {
                canvas.drawLine(Y1, getHeight() - 1, getWidth(), getHeight() - 1, d7c.h0);
            }
        }
    }

    public final void k(Canvas canvas) {
        qh4[] qh4VarArr;
        if (this.p0 < 1.0f) {
            for (qh4 qh4Var : this.F0) {
                if (qh4Var != null) {
                    Paint paint = qh4Var.d;
                    Bitmap bitmap = qh4Var.b;
                    View view = qh4Var.a;
                    if (qh4Var.e > 0.0f && !bitmap.isRecycled()) {
                        canvas.save();
                        canvas.translate(view.getLeft(), view.getTop());
                        canvas.concat(view.getMatrix());
                        paint.setAlpha((int) (Math.min(1.0f, qh4Var.e) * 255.0f));
                        if (qh4Var.c) {
                            canvas.clipRect(0, 0, Math.max(bitmap.getWidth(), view.getWidth()), Math.max(view.getHeight(), 1));
                        }
                        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                        canvas.restore();
                    }
                }
            }
        }
    }

    public final float m(int i) {
        float f = this.p0;
        if (f >= 1.0f || this.F0[i] == null) {
            return 1.0f;
        }
        return f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        D(false);
        if (this.c0) {
            C();
        }
        this.d.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i();
        cn.r(this.R0);
        this.d.b();
    }

    @Override
    public final void onLayout(boolean r23, int r24, int r25, int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vh4.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        int M2;
        float M3;
        float M4;
        bo boVar;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z;
        int i7;
        int i8;
        TextView[] textViewArr;
        int M5;
        int M6;
        int M7;
        int[] iArr;
        int M8;
        int M9;
        int size = View.MeasureSpec.getSize(i);
        float f = this.h0;
        if (this.a0) {
            int M10 = cn.M(40.0f);
            if (this.e0 == 2) {
                M9 = cn.M(100.0f);
            } else {
                M9 = cn.M(72.0f);
            }
            M = M9 + M10;
        } else {
            M = cn.M(25.0f);
        }
        int i9 = size - M;
        int l = (size - l()) - cn.M(14.0f);
        TextView textView = this.r;
        int ceil = (int) Math.ceil(k09.e(textView, textView.getPaint()));
        TextView textView2 = this.s;
        textView2.measure(0, 0);
        textView.measure(0, 0);
        if (textView2.getVisibility() == 8) {
            M2 = 0;
        } else {
            M2 = cn.M(10.0f) + textView2.getMeasuredWidth();
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(cn.M(140.0f), Integer.MIN_VALUE);
        uh4 uh4Var = this.y;
        uh4Var.measure(makeMeasureSpec, 0);
        float f2 = this.u0;
        if (uh4Var.getVisibility() == 8) {
            M3 = 0.0f;
        } else {
            M3 = cn.M(6.0f) + uh4Var.getMeasuredWidth();
        }
        this.y0 = A(f2, M3);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (cn.Y1(f, jz6.z(Math.round(((((xwa.S0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f) + 12, i9, ceil) - Math.round(this.y0), ((l - ceil) - M2) - cn.M(8.0f)) / cn.V1(0.8666667f, 1.0f, this.h0))), Integer.MIN_VALUE);
        TextView textView3 = this.n;
        textView3.measure(makeMeasureSpec2, 0);
        this.m0 = cn.M(5.0f) + cn.M(10.0f) + Math.max(cn.M(Math.round(((((xwa.S0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f)), Math.max(textView.getMeasuredHeight(), Math.round(textView3.getMeasuredHeight() * 0.8666667f)));
        this.n0 = cn.M(4.0f) + cn.M(12.0f) + Math.max(cn.M(20.0f), Math.max(textView3.getMeasuredHeight(), Math.max(textView.getMeasuredHeight(), textView2.getMeasuredHeight())));
        int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(l, Integer.MIN_VALUE);
        uh4 uh4Var2 = this.H;
        uh4Var2.measure(makeMeasureSpec3, 0);
        if (uh4Var2.getVisibility() == 8) {
            M4 = 0.0f;
        } else {
            M4 = cn.M(6.0f) + uh4Var2.getMeasuredHeight();
        }
        this.z0 = M4;
        float A = A(this.t0, M4);
        this.x0 = A;
        int i10 = this.n0;
        this.o0 = i10;
        this.n0 = Math.round(A) + i10;
        int i11 = 1073741824;
        this.w.measure(View.MeasureSpec.makeMeasureSpec(i9, 1073741824), 0);
        this.v0 = A(this.r0, boVar.getMeasuredHeight());
        int E = k09.E(2.0f, cn.M(72.0f), 2);
        int M11 = cn.M(11.0f) + Math.round(this.v0) + this.m0;
        if (this.a0) {
            i3 = cn.M(94.0f);
        } else {
            i3 = 0;
        }
        this.k0 = Math.max(M11, i3);
        int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(l, 1073741824);
        ci4 ci4Var = this.N;
        ci4Var.measure(makeMeasureSpec4, 0);
        if (this.b0) {
            i4 = ci4Var.getMeasuredHeight();
        } else {
            i4 = 0;
        }
        this.G0 = i4;
        Layout layout = ci4Var.getLayout();
        if (layout != null && layout.getLineCount() > 10) {
            i5 = layout.getLineBottom(9);
        } else {
            i5 = this.G0;
        }
        this.H0 = i5;
        if (i5 < this.G0) {
            z = true;
        } else {
            z = false;
        }
        float A2 = A(this.s0, Math.round(cn.Y1(this.i0, i5, i6)));
        this.w0 = A2;
        int round = Math.round(A2);
        this.M.measure(View.MeasureSpec.makeMeasureSpec(l, 1073741824), View.MeasureSpec.makeMeasureSpec(round, 1073741824));
        TextView textView4 = this.x;
        textView4.measure(0, 0);
        int M12 = cn.M(4.0f) + Math.max(cn.M(20.0f), textView4.getMeasuredHeight());
        if (z) {
            i7 = Math.round((1.0f - this.i0) * M12);
        } else {
            i7 = 0;
        }
        ArrayList arrayList = this.S;
        int size2 = arrayList.size();
        if (this.K0.length != size2) {
            this.K0 = new int[size2];
            this.L0 = new int[size2];
        }
        if (size2 == 0) {
            this.I0 = 0;
        } else if (size2 == 1) {
            float c = c((qh7) arrayList.get(0));
            float f3 = l;
            float min = Math.min(f3 / c, Math.min(cn.M(420.0f), 1.25f * f3));
            this.L0[0] = (int) Math.min(f3, c * min);
            this.I0 = (int) Math.max(min, cn.M(120.0f));
        } else {
            float f4 = l;
            this.I0 = (int) Math.min(cn.M(220.0f), 0.75f * f4);
            int i12 = 0;
            int i13 = 0;
            while (i12 < size2) {
                float c2 = c((qh7) arrayList.get(i12));
                this.K0[i12] = i13;
                int[] iArr2 = this.L0;
                float f5 = this.I0;
                iArr2[i12] = (int) Math.min(f4, Math.max(f5 * 0.5f, Math.min(f5 * 1.6f, f5 * c2)));
                i13 = hd9.v(4.0f, this.L0[i12], i13);
                i12++;
                i11 = 1073741824;
            }
        }
        int i14 = i11;
        this.O.measure(View.MeasureSpec.makeMeasureSpec(size, i14), View.MeasureSpec.makeMeasureSpec(this.I0, i14));
        int i15 = this.n0;
        boolean z2 = this.b0;
        if (z2) {
            i8 = round + i7;
        } else {
            i8 = 0;
        }
        int i16 = i8 + i15;
        if (this.I0 > 0) {
            int i17 = round + i7;
            if (z2) {
                i15 += i17;
                M8 = cn.M(8.0f);
            } else {
                M8 = cn.M(4.0f);
            }
            i16 = M8 + i15 + this.I0;
        }
        this.l0 = jz6.d(12.0f, i16, cn.M(xwa.S0 + 44));
        int M13 = cn.M(xwa.S0 + 20);
        this.c.measure(View.MeasureSpec.makeMeasureSpec(M13, 1073741824), View.MeasureSpec.makeMeasureSpec(M13, 1073741824));
        int i18 = 0;
        while (true) {
            ph4[] ph4VarArr = this.e;
            if (i18 >= ph4VarArr.length) {
                break;
            }
            int i19 = this.e0;
            if (i19 >= 3) {
                M6 = E;
            } else if (i19 == 2) {
                M6 = cn.M(48.0f);
            } else {
                M6 = cn.M(72.0f);
            }
            if (this.e0 >= 3 && i18 > 0) {
                M7 = E;
            } else {
                M7 = cn.M(72.0f);
            }
            if (i18 < this.e0) {
                if (i18 < this.L0.length && f > 0.0f) {
                    M6 = Math.round(cn.Y1(f, M6, iArr[i18]));
                    M7 = Math.round(cn.Y1(f, M7, this.I0));
                }
            }
            ph4VarArr[i18].measure(View.MeasureSpec.makeMeasureSpec(M6, 1073741824), View.MeasureSpec.makeMeasureSpec(M7, 1073741824));
            i18++;
        }
        for (TextView textView5 : this.f) {
            if (this.e0 == 2) {
                M5 = cn.M(40.0f);
            } else {
                M5 = cn.M(64.0f);
            }
            textView5.measure(View.MeasureSpec.makeMeasureSpec(M5, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(16.0f), 1073741824));
        }
        setMeasuredDimension(size, Math.round(cn.Y1(f, this.k0, this.l0)));
    }

    public final boolean p(int i) {
        if (this.h0 >= 1.0f) {
            ArrayList arrayList = this.Q;
            if (i < arrayList.size() && ((yg0) arrayList.get(i)).getImageReceiver().B()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void q() {
        boolean z;
        int min;
        boolean z2;
        if (!this.c0) {
            ArrayList arrayList = this.S;
            if (!arrayList.isEmpty()) {
                ?? r2 = 1;
                this.c0 = true;
                if (this.M0.length != arrayList.size()) {
                    this.M0 = new String[arrayList.size()];
                }
                boolean z3 = false;
                int i = 0;
                while (i < arrayList.size()) {
                    String[] strArr = this.M0;
                    Point point = cn.q;
                    strArr[i] = ((int) (Math.min(point.x, point.y) / cn.p)) + "_" + ((int) (min * 1.34f));
                    qh7 qh7Var = (qh7) arrayList.get(i);
                    boolean h = h(qh7Var);
                    ArrayList arrayList2 = this.Q;
                    if (h) {
                        yg0 yg0Var = (yg0) arrayList2.get(i);
                        String str = this.M0[i];
                        if (this.h0 >= 1.0f) {
                            z2 = r2;
                        } else {
                            z2 = z3;
                        }
                        TLRPC.Document I0 = qh7Var.I0();
                        tz5 tz5Var = null;
                        TLRPC.PhotoSize y = mk4.y(I0.thumbs, cn.b1(z3), z3, null, r2);
                        TLRPC.PhotoSize y2 = mk4.y(I0.thumbs, 40, z3, null, z3);
                        ImageReceiver imageReceiver = yg0Var.getImageReceiver();
                        imageReceiver.A0 = r2;
                        imageReceiver.x0 = z2;
                        imageReceiver.L(r2);
                        tz5 b = tz5.b(I0);
                        tz5 c = tz5.c(y, I0);
                        if (y2 != null && y2 != y) {
                            tz5Var = tz5.c(y2, I0);
                        }
                        imageReceiver.X(b, "g", c, str, tz5Var, pl4.q(str, "_b"), qh7Var.I1, I0.size, null, qh7Var, 0);
                        if (z2) {
                            imageReceiver.v0(false);
                        }
                    } else {
                        y((yg0) arrayList2.get(i), qh7Var, cn.b1(z3), false, this.M0[i], false);
                    }
                    i++;
                    r2 = 1;
                    z3 = false;
                }
                for (int i2 = 0; i2 < this.e0 && i2 < arrayList.size(); i2++) {
                    y(this.e[i2], (qh7) arrayList.get(i2), cn.b1(false), false, this.M0[i2], true);
                }
                if (this.h0 >= 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                this.S0 = z;
                C();
            }
        }
    }

    public final void r(View view, float f, float f2, float f3) {
        float f4;
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (uo6.a0) {
            f4 = measuredWidth;
        } else {
            f4 = 0.0f;
        }
        view.setPivotX(f4);
        view.setPivotY(0.0f);
        view.setScaleX(f3);
        view.setScaleY(f3);
        if (uo6.a0) {
            f = (getMeasuredWidth() - f) - measuredWidth;
        }
        int floor = (int) Math.floor(f);
        int floor2 = (int) Math.floor(f2);
        view.layout(floor, floor2, measuredWidth + floor, measuredHeight + floor2);
        view.setTranslationX(f - floor);
        view.setTranslationY(f2 - floor2);
    }

    public void setHost(rh4 rh4Var) {
        this.T = rh4Var;
    }

    public void setMessage(qh7 qh7Var) {
        x(qh7Var, null);
    }

    @Override
    public void setScrimHidden(boolean z) {
        if (this.U0 != z) {
            this.U0 = z;
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
    }

    public final void v() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vh4.v():void");
    }

    public final void w() {
        int i = 0;
        while (true) {
            qh4[] qh4VarArr = this.F0;
            if (i < qh4VarArr.length) {
                qh4 qh4Var = qh4VarArr[i];
                if (qh4Var != null) {
                    qh4Var.b.recycle();
                }
                qh4VarArr[i] = null;
                i++;
            } else {
                return;
            }
        }
    }

    public final void x(qh7 qh7Var, ArrayList arrayList) {
        TLObject b2;
        String str;
        int i;
        sp7 sp7Var;
        int u0;
        CharSequence charSequence;
        String P;
        TextView textView;
        String str2;
        int i2;
        TextView[] textViewArr;
        ph4[] ph4VarArr;
        boolean z;
        boolean z2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        float f;
        boolean z3;
        int i3;
        String str3;
        int i4;
        boolean z4;
        boolean z5;
        qh7 qh7Var2;
        int i5;
        int i6;
        int i7;
        boolean z6;
        ArrayList arrayList4 = arrayList;
        a();
        this.U = qh7Var;
        TLRPC.Message message = qh7Var.k;
        long E0 = qh7.E0(message);
        int i8 = (E0 > 0L ? 1 : (E0 == 0L ? 0 : -1));
        int i9 = this.a;
        if (i8 < 0) {
            b2 = cq7.w1(i9).O0(Long.valueOf(-E0));
        } else {
            b2 = cq7.w1(i9).b2(Long.valueOf(E0));
        }
        le0 le0Var = new le0((z6c) null);
        if (b2 instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) b2;
            le0Var.p(chat);
            str = chat.title;
            i = fh2.F(chat);
        } else if (b2 instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) b2;
            le0Var.q(user);
            str = lvc.r(user);
            i = lvc.f(user);
        } else {
            str = "";
            i = 0;
        }
        z6c z6cVar = this.b;
        if (i < 7) {
            u0 = d7c.u0(d7c.l8[i], z6cVar);
        } else {
            tp7 tp7Var = cq7.w1(i9).K3;
            if (tp7Var != null) {
                sp7Var = tp7Var.d(i);
            } else {
                sp7Var = null;
            }
            if (sp7Var != null) {
                u0 = sp7Var.e(0, z6cVar);
            } else {
                u0 = d7c.u0(d7c.l8[0], z6cVar);
            }
        }
        this.g0 = u0;
        this.c.g(b2, le0Var);
        long c = im3.c(b2);
        int i10 = (c > 0L ? 1 : (c == 0L ? 0 : -1));
        TextView textView2 = this.n;
        pn pnVar = this.d;
        if (i10 != 0) {
            pnVar.j(c, false);
            pnVar.k(Integer.valueOf(d7c.u0(d7c.t9, z6cVar)));
            textView2.setCompoundDrawables(pnVar, null, null, null);
        } else {
            pnVar.g(null, false);
            textView2.setCompoundDrawables(null, null, null, null);
        }
        ArrayList arrayList5 = qh7Var.b2;
        if (arrayList5 == null || arrayList5.isEmpty() || (charSequence = cn.z1(str, arrayList5, z6cVar)) == null) {
            charSequence = str;
        }
        textView2.setText(s24.m(charSequence, textView2.getPaint().getFontMetricsInt(), false, null, 0));
        long j = message.date;
        long currentTimeMillis = (System.currentTimeMillis() / 1000) - j;
        if (currentTimeMillis >= 3600 && currentTimeMillis < 86400) {
            P = uo6.G((int) (currentTimeMillis / 3600), "ShortHoursAgo", new Object[0]);
        } else {
            P = uo6.P(j);
        }
        this.r.setText(P);
        int i11 = message.views;
        if (i11 > 0) {
            str2 = uo6.S(null, i11);
        } else {
            str2 = null;
        }
        TextView textView3 = this.s;
        textView3.setText(str2);
        if (message.views > 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        textView3.setVisibility(i2);
        this.W = arrayList4;
        boolean z7 = true;
        if (arrayList4 == null || arrayList4.size() <= 1) {
            arrayList4 = new ArrayList(1);
            arrayList4.add(qh7Var);
        }
        this.V = arrayList4;
        ArrayList arrayList6 = this.S;
        arrayList6.clear();
        int size = arrayList4.size();
        int i12 = 0;
        while (i12 < size) {
            Object obj = arrayList4.get(i12);
            i12++;
            qh7 qh7Var3 = (qh7) obj;
            if (o(qh7Var3)) {
                arrayList6.add(qh7Var3);
            }
        }
        i();
        v();
        f();
        g();
        this.e0 = 0;
        int i13 = 0;
        while (true) {
            textViewArr = this.f;
            if (i13 >= textViewArr.length) {
                break;
            }
            nh4 nh4Var = (nh4) textViewArr[i13];
            nh4Var.c(false, false);
            nh4Var.a = null;
            this.h[i13] = false;
            i13++;
        }
        int i14 = 0;
        while (true) {
            int size2 = arrayList4.size();
            ph4VarArr = this.e;
            if (i14 >= size2 || (i7 = this.e0) >= ph4VarArr.length) {
                break;
            }
            ph4 ph4Var = ph4VarArr[i7];
            ph4Var.setImageDrawable(null);
            if (y(ph4Var, (qh7) arrayList4.get(i14), cn.M(72.0f), true, "72_72", false)) {
                textViewArr[this.e0].setText(E((qh7) arrayList4.get(i14)));
                if (qh7.X4(((qh7) arrayList4.get(i14)).k) && !h((qh7) arrayList4.get(i14))) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (ph4Var.K != z6) {
                    ph4Var.K = z6;
                    ph4Var.invalidate();
                }
                this.e0++;
            }
            i14++;
        }
        if (this.e0 > 0) {
            z = true;
        } else {
            z = false;
        }
        this.a0 = z;
        for (int i15 = 0; i15 < ph4VarArr.length; i15++) {
            ph4 ph4Var2 = ph4VarArr[i15];
            if (i15 < this.e0) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            ph4Var2.setVisibility(i6);
            if (i15 >= this.e0) {
                ph4VarArr[i15].setImageDrawable(null);
            }
        }
        if (this.e0 < 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.d0 = z2;
        b(z2);
        for (int i16 = 0; i16 < textViewArr.length; i16++) {
            TextView textView4 = textViewArr[i16];
            if (i16 < this.e0 && !TextUtils.isEmpty(textView4.getText())) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            textView4.setVisibility(i5);
        }
        this.c0 = false;
        this.O.scrollTo(0, 0);
        while (true) {
            arrayList2 = this.Q;
            int size3 = arrayList2.size();
            int size4 = arrayList6.size();
            arrayList3 = this.R;
            if (size3 >= size4) {
                break;
            }
            ph4 ph4Var3 = new ph4(getContext());
            ph4Var3.setRoundRadius(cn.M(10.0f));
            ph4Var3.getImageReceiver().n1 = (byte) 2;
            ph4Var3.getImageReceiver().k1 = new jh4(this);
            ph4Var3.setTag(Integer.valueOf(arrayList2.size()));
            arrayList2.add(ph4Var3);
            me meVar = this.P;
            meVar.addView(ph4Var3);
            nh4 nh4Var2 = new nh4(getContext());
            z(nh4Var2, 12, d7c.A6);
            nh4Var2.setTextColor(-1);
            nh4Var2.setGravity(17);
            nh4Var2.setTag(Integer.valueOf(arrayList3.size()));
            arrayList3.add(nh4Var2);
            meVar.addView(nh4Var2);
        }
        int i17 = 0;
        while (i17 < arrayList2.size()) {
            yg0 yg0Var = (yg0) arrayList2.get(i17);
            TextView textView5 = (TextView) arrayList3.get(i17);
            yg0Var.setImageDrawable(null);
            if (i17 < arrayList6.size()) {
                z3 = z7;
            } else {
                z3 = false;
            }
            if (z3) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            yg0Var.setVisibility(i3);
            if (z3) {
                str3 = E((qh7) arrayList6.get(i17));
            } else {
                str3 = null;
            }
            nh4 nh4Var3 = (nh4) textView5;
            nh4Var3.c(false, false);
            nh4Var3.a = null;
            textView5.setText(str3);
            if (TextUtils.isEmpty(str3)) {
                i4 = 8;
            } else {
                i4 = 0;
            }
            textView5.setVisibility(i4);
            if (z3 && h((qh7) arrayList6.get(i17))) {
                z4 = true;
            } else {
                z4 = false;
            }
            ph4 ph4Var4 = (ph4) yg0Var;
            if (z3 && qh7.X4(((qh7) arrayList6.get(i17)).k) && !z4) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (ph4Var4.K != z5) {
                ph4Var4.K = z5;
                ph4Var4.invalidate();
            }
            if (z4) {
                qh7Var2 = (qh7) arrayList6.get(i17);
            } else {
                qh7Var2 = null;
            }
            ph4Var4.L = i9;
            if (ph4Var4.M != qh7Var2) {
                ph4Var4.M = qh7Var2;
                if (qh7Var2 == null) {
                    tb2.e(ph4Var4);
                }
            }
            i17++;
            z7 = true;
        }
        cn.r(this.R0);
        setContentDescription(str + ", " + ((Object) textView.getText()) + ", " + ((Object) this.w.getText()));
        rh4 rh4Var = this.T;
        if (rh4Var != null) {
            j08 j08Var = (j08) rh4Var;
            o08 o08Var = j08Var.F3;
            l08 l08Var = (l08) o08Var.Z.get(o08.I1(j08Var.q3, qh7Var));
            if (l08Var == null) {
                l08Var = o08Var.Y;
            }
            this.h0 = Math.max(0.0f, Math.min(1.0f, l08Var.a));
            j08 j08Var2 = (j08) this.T;
            l08 l08Var2 = (l08) j08Var2.F3.a0.get(o08.I1(j08Var2.q3, qh7Var));
            if (l08Var2 != null) {
                f = l08Var2.a;
            } else {
                f = 0.0f;
            }
            this.i0 = Math.max(0.0f, Math.min(1.0f, f));
        }
        if (this.h0 > 0.0f) {
            q();
        }
        requestLayout();
    }

    public final void z(TextView textView, int i, int i2) {
        textView.setTextSize(1, i);
        f8c.X(textView, i2, this.b);
        textView.setIncludeFontPadding(false);
        textView.setElegantTextHeight(false);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 28) {
            textView.setFallbackLineSpacing(false);
        }
        if (i3 >= 35) {
            textView.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        textView.setGravity(16);
    }
}
