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
import org.telegram.tgnet.tl.TL_account;
public final class ed4 extends FrameLayout implements r06 {
    public static final int R0 = 0;
    public final Rect A0;
    public final zc4[] B0;
    public int C0;
    public int D0;
    public int E;
    public int E0;
    public String F;
    public int F0;
    public boolean G;
    public int[] G0;
    public final Drawable H;
    public int[] H0;
    public final b6 I;
    public String[] I0;
    public final ld4 J;
    public float J0;
    public final vc4 K;
    public final Paint K0;
    public final kd L;
    public final TextPaint L0;
    public final ArrayList M;
    public Drawable M0;
    public final ArrayList N;
    public final sc4 N0;
    public final ArrayList O;
    public boolean O0;
    public ad4 P;
    public boolean P0;
    public ab7 Q;
    public boolean Q0;
    public ArrayList R;
    public ArrayList S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final int a;
    public int a0;
    public final yxb b;
    public boolean b0;
    public final mf0 c;
    public int c0;
    public final yc4[] d;
    public float d0;
    public final TextView[] e;
    public float e0;
    public final boolean[] f;
    public float f0;
    public int g0;
    public final TextView h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public float l0;
    public ValueAnimator m0;
    public final TextView n;
    public float n0;
    public float o0;
    public float p0;
    public float q0;
    public final TextView r;
    public float r0;
    public final an s;
    public float s0;
    public float t0;
    public float u0;
    public float v0;
    public final TextView w;
    public boolean w0;
    public final dd4 x;
    public float x0;
    public final dd4 y;
    public float y0;
    public boolean z0;

    public ed4(int i, yxb yxbVar, Context context) {
        super(context);
        this.d = new yc4[3];
        this.e = new TextView[3];
        this.f = new boolean[3];
        this.M = new ArrayList();
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.f0 = 1.0f;
        this.l0 = 1.0f;
        this.A0 = new Rect();
        this.B0 = new zc4[4];
        int i2 = 0;
        this.G0 = new int[0];
        this.H0 = new int[0];
        this.I0 = new String[0];
        this.K0 = new Paint(1);
        this.L0 = new TextPaint(1);
        this.N0 = new sc4(this, (byte) 0);
        this.a = i;
        this.b = yxbVar;
        setWillNotDraw(false);
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(8.0f));
        addView(mf0Var);
        int i3 = cyb.A6;
        TextView textView = new TextView(context);
        z(textView, 15, i3);
        this.h = textView;
        rv7.i(textView);
        textView.setTypeface(bm.o());
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView);
        int i4 = cyb.k9;
        TextView textView2 = new TextView(context);
        z(textView2, 13, i4);
        this.n = textView2;
        textView2.setSingleLine(true);
        addView(textView2);
        TextView textView3 = new TextView(context);
        z(textView3, 13, i4);
        this.r = textView3;
        textView3.setSingleLine(true);
        textView3.setCompoundDrawablePadding(bm.M(3.0f));
        Drawable mutate = context.getDrawable(2131232434).mutate();
        this.H = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(cyb.u0(i4, yxbVar), PorterDuff.Mode.SRC_IN));
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        textView3.setCompoundDrawables(mutate, null, null, null);
        addView(textView3);
        dd4 dd4Var = new dd4(i4, yxbVar, context);
        this.x = dd4Var;
        dd4Var.setSingleLine(true);
        dd4Var.setEllipsize(truncateAt);
        addView(dd4Var);
        dd4 dd4Var2 = new dd4(cyb.s6, yxbVar, context);
        this.y = dd4Var2;
        dd4Var2.setMaxLines(2);
        dd4Var2.setEllipsize(truncateAt);
        int i5 = cyb.D6;
        dd4Var2.setLinkTextColor(cyb.u0(i5, yxbVar));
        addView(dd4Var2);
        an anVar = new an(context);
        anVar.setCacheType(26);
        z(anVar, 15, cyb.a9);
        this.s = anVar;
        rv7.i(anVar);
        anVar.setMaxLines(3);
        anVar.setEllipsize(truncateAt);
        anVar.setGravity(8388659);
        addView(anVar);
        b6 b6Var = new b6(context, (byte) 13);
        this.I = b6Var;
        final ld4 ld4Var = new ld4(context, yxbVar);
        this.J = ld4Var;
        ld4Var.setMonoCopier(new tc4(this));
        ld4Var.setOnLinkPressListener(new ed6(this) {
            public final ed4 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                ab7 ab7Var;
                boolean b;
                String url;
                byte b2 = r3;
                ed4 ed4Var = this.b;
                switch (b2) {
                    case 0:
                        ad4 ad4Var = ed4Var.P;
                        if (ad4Var != null && (ab7Var = ed4Var.Q) != null) {
                            if (!((ht7) ad4Var).X1(ab7Var, clickableSpan)) {
                                ((ht7) ed4Var.P).s3.f(ld4Var, ed4Var.Q, ed4Var.R, clickableSpan, false);
                                return;
                            }
                            return;
                        }
                        clickableSpan.onClick(ed4Var.J);
                        return;
                    default:
                        if (ed4Var.P != null && ed4Var.Q != null) {
                            ld4 ld4Var2 = ld4Var;
                            ld4Var2.performHapticFeedback(0);
                            ad4 ad4Var2 = ed4Var.P;
                            ab7 ab7Var2 = ed4Var.Q;
                            ArrayList arrayList = ed4Var.R;
                            ht7 ht7Var = (ht7) ad4Var2;
                            mt7 mt7Var = ht7Var.F3;
                            jt7 jt7Var = (jt7) mt7Var.W.get(mt7.D1(ht7Var.o3, ab7Var2));
                            if (jt7Var != null) {
                                b = jt7Var.b();
                            } else {
                                b = mt7Var.V.b();
                            }
                            if (!b) {
                                bu7 bu7Var = ht7Var.s3;
                                mt7 mt7Var2 = bu7Var.a;
                                if (clickableSpan != null && mt7Var2.getParentActivity() != null) {
                                    if (clickableSpan instanceof nic) {
                                        if (!bu7Var.c(ab7Var2, clickableSpan)) {
                                            bu7Var.f(ld4Var2, ab7Var2, arrayList, clickableSpan, true);
                                            return;
                                        }
                                        return;
                                    } else if (clickableSpan instanceof ks4) {
                                        ks4 ks4Var = (ks4) clickableSpan;
                                        bu7Var.j(ld4Var2, ab7Var2, arrayList, ks4Var, ks4Var.b);
                                        return;
                                    } else if (clickableSpan instanceof kic) {
                                        String url2 = ((kic) clickableSpan).getURL();
                                        if (url2 != null) {
                                            if (url2.startsWith("tel:")) {
                                                bu7Var.l(ld4Var2, clickableSpan, url2.substring(4));
                                                return;
                                            } else if (url2.startsWith("tonaddress:")) {
                                                bu7Var.m(ld4Var2, clickableSpan, url2.substring(11));
                                                return;
                                            } else if (url2.startsWith("card:")) {
                                                bu7Var.i(ld4Var2, clickableSpan, url2.substring(5));
                                                return;
                                            } else if (!url2.startsWith("/") && !url2.startsWith("video") && !url2.startsWith("audio")) {
                                                if (url2.startsWith("@")) {
                                                    String substring = url2.substring(1);
                                                    hu1 d = bu7Var.d(ld4Var2, clickableSpan);
                                                    TLObject c2 = bu7Var.a().c2(substring);
                                                    xn1 xn1Var = new xn1(bu7Var, d, ld4Var2, substring, clickableSpan, (byte) 7);
                                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(mt7Var2.getCurrentAccount());
                                                    TL_account.checkUsername checkusername = new TL_account.checkUsername();
                                                    checkusername.username = substring;
                                                    d.b = new rv2(connectionsManager, connectionsManager.sendRequest(checkusername, new vo0(bu7Var, c2, xn1Var, substring, connectionsManager, d, (byte) 3)), (byte) 2);
                                                    d.d();
                                                    return;
                                                }
                                                bu7Var.k(ld4Var2, ab7Var2, arrayList, clickableSpan, url2);
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        return;
                                    } else if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                        if (url.startsWith("tel:")) {
                                            bu7Var.l(ld4Var2, clickableSpan, url.substring(4));
                                            return;
                                        } else {
                                            bu7Var.k(ld4Var2, ab7Var2, arrayList, clickableSpan, url);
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
        ld4Var.setOnLinkLongPressListener(new ed6(this) {
            public final ed4 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                ab7 ab7Var;
                boolean b;
                String url;
                byte b2 = r3;
                ed4 ed4Var = this.b;
                switch (b2) {
                    case 0:
                        ad4 ad4Var = ed4Var.P;
                        if (ad4Var != null && (ab7Var = ed4Var.Q) != null) {
                            if (!((ht7) ad4Var).X1(ab7Var, clickableSpan)) {
                                ((ht7) ed4Var.P).s3.f(ld4Var, ed4Var.Q, ed4Var.R, clickableSpan, false);
                                return;
                            }
                            return;
                        }
                        clickableSpan.onClick(ed4Var.J);
                        return;
                    default:
                        if (ed4Var.P != null && ed4Var.Q != null) {
                            ld4 ld4Var2 = ld4Var;
                            ld4Var2.performHapticFeedback(0);
                            ad4 ad4Var2 = ed4Var.P;
                            ab7 ab7Var2 = ed4Var.Q;
                            ArrayList arrayList = ed4Var.R;
                            ht7 ht7Var = (ht7) ad4Var2;
                            mt7 mt7Var = ht7Var.F3;
                            jt7 jt7Var = (jt7) mt7Var.W.get(mt7.D1(ht7Var.o3, ab7Var2));
                            if (jt7Var != null) {
                                b = jt7Var.b();
                            } else {
                                b = mt7Var.V.b();
                            }
                            if (!b) {
                                bu7 bu7Var = ht7Var.s3;
                                mt7 mt7Var2 = bu7Var.a;
                                if (clickableSpan != null && mt7Var2.getParentActivity() != null) {
                                    if (clickableSpan instanceof nic) {
                                        if (!bu7Var.c(ab7Var2, clickableSpan)) {
                                            bu7Var.f(ld4Var2, ab7Var2, arrayList, clickableSpan, true);
                                            return;
                                        }
                                        return;
                                    } else if (clickableSpan instanceof ks4) {
                                        ks4 ks4Var = (ks4) clickableSpan;
                                        bu7Var.j(ld4Var2, ab7Var2, arrayList, ks4Var, ks4Var.b);
                                        return;
                                    } else if (clickableSpan instanceof kic) {
                                        String url2 = ((kic) clickableSpan).getURL();
                                        if (url2 != null) {
                                            if (url2.startsWith("tel:")) {
                                                bu7Var.l(ld4Var2, clickableSpan, url2.substring(4));
                                                return;
                                            } else if (url2.startsWith("tonaddress:")) {
                                                bu7Var.m(ld4Var2, clickableSpan, url2.substring(11));
                                                return;
                                            } else if (url2.startsWith("card:")) {
                                                bu7Var.i(ld4Var2, clickableSpan, url2.substring(5));
                                                return;
                                            } else if (!url2.startsWith("/") && !url2.startsWith("video") && !url2.startsWith("audio")) {
                                                if (url2.startsWith("@")) {
                                                    String substring = url2.substring(1);
                                                    hu1 d = bu7Var.d(ld4Var2, clickableSpan);
                                                    TLObject c2 = bu7Var.a().c2(substring);
                                                    xn1 xn1Var = new xn1(bu7Var, d, ld4Var2, substring, clickableSpan, (byte) 7);
                                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(mt7Var2.getCurrentAccount());
                                                    TL_account.checkUsername checkusername = new TL_account.checkUsername();
                                                    checkusername.username = substring;
                                                    d.b = new rv2(connectionsManager, connectionsManager.sendRequest(checkusername, new vo0(bu7Var, c2, xn1Var, substring, connectionsManager, d, (byte) 3)), (byte) 2);
                                                    d.d();
                                                    return;
                                                }
                                                bu7Var.k(ld4Var2, ab7Var2, arrayList, clickableSpan, url2);
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        return;
                                    } else if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                        if (url.startsWith("tel:")) {
                                            bu7Var.l(ld4Var2, clickableSpan, url.substring(4));
                                            return;
                                        } else {
                                            bu7Var.k(ld4Var2, ab7Var2, arrayList, clickableSpan, url);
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
        ld4Var.setTextSize(1, goa.S0);
        ezb.X(ld4Var, i3, yxbVar);
        ld4Var.setLinkTextColor(cyb.u0(i5, yxbVar));
        ld4Var.setIncludeFontPadding(false);
        ld4Var.setGravity(8388659);
        rv7.i(ld4Var);
        b6Var.addView(ld4Var);
        addView(b6Var);
        int i6 = cyb.h6;
        TextView textView4 = new TextView(context);
        z(textView4, 15, i6);
        this.w = textView4;
        textView4.setText(hi6.M0(2131744973, null));
        textView4.setSingleLine(true);
        addView(textView4);
        kd kdVar = new kd((byte) 20, context, this);
        this.L = kdVar;
        vc4 vc4Var = new vc4(context, (byte) 0);
        this.K = vc4Var;
        vc4Var.setHorizontalScrollBarEnabled(false);
        vc4Var.setLayoutDirection(0);
        vc4Var.addView(kdVar, new FrameLayout.LayoutParams(-2, -1));
        vc4Var.setVisibility(4);
        vc4Var.setOnScrollChangeListener(new aw(this, (byte) 1));
        addView(vc4Var);
        int i7 = 0;
        while (true) {
            yc4[] yc4VarArr = this.d;
            if (i7 >= yc4VarArr.length) {
                break;
            }
            yc4 yc4Var = new yc4(context);
            yc4VarArr[i7] = yc4Var;
            yc4Var.setRoundRadius(bm.M(8.0f));
            yc4Var.getImageReceiver().l1 = (byte) 1;
            addView(yc4Var);
            i7++;
        }
        while (true) {
            TextView[] textViewArr = this.e;
            if (i2 < textViewArr.length) {
                TextView wc4Var = new wc4(context);
                z(wc4Var, 12, cyb.A6);
                wc4Var.setTextColor(-1);
                wc4Var.setGravity(17);
                textViewArr[i2] = wc4Var;
                addView(wc4Var);
                i2++;
            } else {
                this.L0.setTextSize(bm.M(12.0f));
                this.L0.setTypeface(bm.o());
                this.L0.setColor(-1);
                a();
                return;
            }
        }
    }

    public static String E(ab7 ab7Var) {
        TLRPC.Document F0 = ab7Var.F0();
        if (ab7.N4(ab7Var.k) && F0 != null) {
            ArrayList<TLRPC.DocumentAttribute> arrayList = F0.attributes;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i);
                i++;
                TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                if (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo) {
                    return bm.h0((int) documentAttribute2.duration, false, false);
                }
            }
        }
        return null;
    }

    public static java.lang.CharSequence F(int r2, android.text.TextPaint r3, java.lang.CharSequence r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed4.F(int, android.text.TextPaint, java.lang.CharSequence):java.lang.CharSequence");
    }

    public static SpannableStringBuilder G(CharSequence charSequence, TextPaint textPaint, float f, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("￼ ");
        ip2 ip2Var = new ip2(2131232418, 0);
        ip2Var.c(Math.round(textPaint.getTextSize() * 1.15f));
        ip2Var.s = f;
        if (i != 0) {
            ip2Var.y = i;
        }
        spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    public static float c(ab7 ab7Var) {
        int i;
        int i2;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TLRPC.Document F0 = ab7Var.F0();
        if (F0 != null) {
            ArrayList<TLRPC.DocumentAttribute> arrayList2 = F0.attributes;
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
            TLRPC.Photo s = s(ab7Var);
            TLRPC.PhotoSize photoSize = null;
            if (s != null) {
                arrayList = s.sizes;
            } else if (F0 != null) {
                arrayList = F0.thumbs;
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                photoSize = wf4.x(arrayList, bm.a1(false), false, null, false);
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
        return bm.M(goa.S0 + 44);
    }

    public static int n() {
        if (hi6.a0) {
            return bm.M(14.0f);
        }
        return l();
    }

    public static boolean o(ab7 ab7Var) {
        if (ab7Var.I1 != null) {
            return true;
        }
        TLRPC.Photo s = s(ab7Var);
        if (s != null) {
            return !s.sizes.isEmpty();
        }
        TLRPC.Document F0 = ab7Var.F0();
        if (F0 != null && !F0.thumbs.isEmpty()) {
            return true;
        }
        return false;
    }

    public static TLRPC.Photo s(ab7 ab7Var) {
        TLRPC.Photo photo;
        TLRPC.WebPage webPage;
        TLRPC.Message message = ab7Var.k;
        if (message != null && message.rich_message != null) {
            return ab7.D1(message);
        }
        TLRPC.MessageMedia o1 = ab7.o1(message);
        if (o1 != null) {
            photo = o1.photo;
        } else {
            photo = null;
        }
        if (photo == null && o1 != null && (webPage = o1.webpage) != null) {
            return webPage.photo;
        }
        return photo;
    }

    public static int t() {
        return Math.max(11, goa.S0 - 1);
    }

    public static float u(float f, float f2, float f3) {
        return Math.max(0.0f, Math.min(1.0f, (f - f2) / (f3 - f2)));
    }

    public static boolean y(defpackage.mf0 r13, defpackage.ab7 r14, int r15, boolean r16, java.lang.String r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed4.y(mf0, ab7, int, boolean, java.lang.String, boolean):boolean");
    }

    public final float A(float f, float f2) {
        float f3 = this.l0;
        if (f3 >= 1.0f) {
            return f2;
        }
        return bm.U1(f, f2, f3);
    }

    public final void B() {
        ab7 ab7Var;
        float f;
        boolean z;
        ad4 ad4Var = this.P;
        if (ad4Var != null && (ab7Var = this.Q) != null) {
            ht7 ht7Var = (ht7) ad4Var;
            mt7 mt7Var = ht7Var.F3;
            jt7 jt7Var = (jt7) mt7Var.W.get(mt7.D1(ht7Var.o3, ab7Var));
            if (jt7Var == null) {
                jt7Var = mt7Var.V;
            }
            float f2 = jt7Var.a;
            ht7 ht7Var2 = (ht7) this.P;
            jt7 jt7Var2 = (jt7) ht7Var2.F3.X.get(mt7.D1(ht7Var2.o3, this.Q));
            if (jt7Var2 != null) {
                f = jt7Var2.a;
            } else {
                f = 0.0f;
            }
            float max = Math.max(0.0f, Math.min(1.0f, f2));
            float max2 = Math.max(0.0f, Math.min(1.0f, f));
            if (this.d0 != max || this.e0 != max2) {
                this.d0 = max;
                this.e0 = max2;
                if (max >= 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.V && z != this.O0) {
                    this.O0 = z;
                    int i = 0;
                    while (true) {
                        ArrayList arrayList = this.O;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        ArrayList arrayList2 = this.M;
                        if (i >= arrayList2.size()) {
                            break;
                        }
                        if (ab7.N4(((ab7) arrayList.get(i)).k)) {
                            ImageReceiver imageReceiver = ((mf0) arrayList2.get(i)).getImageReceiver();
                            imageReceiver.u0 = z;
                            if (z) {
                                imageReceiver.w0(false);
                            } else {
                                imageReceiver.x0();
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
        sc4 sc4Var = this.N0;
        bm.r(sc4Var);
        if (isAttachedToWindow() && this.V && this.O0) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                ArrayList arrayList = this.O;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ArrayList arrayList2 = this.M;
                if (i2 >= arrayList2.size()) {
                    break;
                }
                if (ab7.N4(((ab7) arrayList.get(i2)).k)) {
                    fn m = ((mf0) arrayList2.get(i2)).getImageReceiver().m();
                    if (m != null && (i = m.d[4]) > 0) {
                        ((wc4) this.N.get(i2)).d(bm.h0(Math.max(0, (i - m.o()) / 1000), false, false));
                    }
                    z = true;
                }
                i2++;
            }
            if (z) {
                bm.g3(sc4Var, 250L);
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
        f73 f73Var;
        if (this.Q != null) {
            int i = this.E;
            String str = this.F;
            boolean z8 = this.G;
            v();
            if (i == this.E && TextUtils.equals(str, this.F) && z8 == this.G) {
                return;
            }
            boolean z9 = false;
            if (z8 != this.G) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z && isAttachedToWindow() && isLaidOut() && getHeight() > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            dd4 dd4Var = this.y;
            dd4 dd4Var2 = this.x;
            if (z3) {
                this.n0 = this.r0;
                this.o0 = this.s0;
                this.p0 = this.t0;
                this.q0 = this.u0;
                this.y0 = A(this.y0, this.x0);
                w();
                zc4[] zc4VarArr = this.B0;
                if (z2) {
                    zc4VarArr[0] = zc4.a(this.s);
                    zc4 a = zc4.a(this.I);
                    zc4VarArr[1] = a;
                    if (a != null) {
                        a.c = true;
                    }
                }
                zc4VarArr[2] = zc4.a(dd4Var2);
                zc4VarArr[3] = zc4.a(dd4Var);
            }
            if (dd4Var.getVisibility() == 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (dd4Var2.getVisibility() == 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z2) {
                f();
            }
            g();
            if (z3 && !z4 && dd4Var.getVisibility() == 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.w0 = z6;
            if (z3 && !z5 && dd4Var2.getVisibility() == 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            this.z0 = z7;
            if (!z3) {
                i();
                requestLayout();
                return;
            }
            ValueAnimator valueAnimator = this.m0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.l0 = 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.m0 = ofFloat;
            ofFloat.addUpdateListener(new h02(this, (byte) 28));
            this.m0.addListener(new zi2(this, (byte) 22));
            if (this.w0 || this.z0) {
                z9 = true;
            }
            ValueAnimator valueAnimator2 = this.m0;
            if (z9) {
                j = 380;
            } else {
                j = 320;
            }
            valueAnimator2.setDuration(j);
            ValueAnimator valueAnimator3 = this.m0;
            if (z9) {
                f73Var = f73.f;
            } else {
                f73Var = f73.h;
            }
            valueAnimator3.setInterpolator(f73Var);
            this.m0.start();
            requestLayout();
        }
    }

    public final void a() {
        int i = this.F0;
        int i2 = goa.S0;
        if (i == i2) {
            return;
        }
        this.F0 = i2;
        float f = (((i2 * 2.0f) + 13.0f) / 3.0f) * 0.8666667f;
        this.h.setTextSize(1, o40.A(i2, 2.0f, 13.0f, 3.0f));
        this.n.setTextSize(1, f);
        TextView textView = this.r;
        textView.setTextSize(1, f);
        float f2 = f / 13.0f;
        Drawable drawable = this.H;
        drawable.setBounds(0, 0, Math.round(drawable.getIntrinsicWidth() * f2), Math.round(drawable.getIntrinsicHeight() * f2));
        textView.setCompoundDrawables(drawable, null, null, null);
        this.s.setTextSize(1, t());
        this.J.setTextSize(1, goa.S0);
        this.w.setTextSize(1, t());
        this.x.setTextSize(1, f);
        this.y.setTextSize(1, goa.S0 - 1);
    }

    public final void b(boolean z) {
        int M = bm.M(8.0f);
        yc4[] yc4VarArr = this.d;
        if (!z) {
            yc4VarArr[0].getImageReceiver().r0(M, 0, 0, M);
            yc4VarArr[1].getImageReceiver().r0(0, M, 0, 0);
            yc4VarArr[2].getImageReceiver().r0(0, 0, M, 0);
            return;
        }
        for (yc4 yc4Var : yc4VarArr) {
            yc4Var.setRoundRadius(M);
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
        float f4 = this.J0;
        if (f4 == 0.0f) {
            super.dispatchDraw(canvas);
            k(canvas);
            j(canvas);
            return;
        }
        boolean z = hi6.a0;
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
        int i = cyb.xi;
        yxb yxbVar = this.b;
        int u0 = cyb.u0(i, yxbVar);
        Paint paint = this.K0;
        paint.setColor(u0);
        float f6 = height;
        canvas.drawRect(f2, 0.0f, f, f6, paint);
        if (this.M0 == null) {
            Drawable mutate = getContext().getDrawable(2131232460).mutate();
            this.M0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        String M0 = hi6.M0(2131747954, null);
        float f7 = 1.0f;
        float min = Math.min(1.0f, f4 / bm.M(88.0f));
        if (z) {
            f3 = 2.0f;
            M = width - (bm.M(88.0f) / 2.0f);
        } else {
            f3 = 2.0f;
            M = bm.M(88.0f) / 2.0f;
        }
        float f8 = f6 / f3;
        canvas.save();
        canvas.clipRect(f2, 0.0f, f, f6);
        float U1 = bm.U1(0.6f, 1.0f, min);
        if (min >= 1.0f) {
            f7 = 1.1f;
        }
        float f9 = U1 * f7;
        int M2 = bm.M(24.0f);
        canvas.save();
        canvas.scale(f9, f9, M, f8 - bm.M(8.0f));
        float f10 = M2 / f3;
        this.M0.setBounds((int) (M - f10), (int) ((f8 - bm.M(8.0f)) - f10), (int) (M + f10), (int) ((f8 - bm.M(8.0f)) + f10));
        int i2 = (int) (min * 255.0f);
        this.M0.setAlpha(i2);
        this.M0.draw(canvas);
        canvas.restore();
        TextPaint textPaint = this.L0;
        textPaint.setAlpha(i2);
        canvas.drawText(M0, M - (textPaint.measureText(M0) / f3), f8 + bm.M(18.0f), textPaint);
        canvas.restore();
        canvas.save();
        if (z) {
            f4 = -f4;
        }
        canvas.translate(f4, 0.0f);
        paint.setColor(cyb.u0(cyb.X5, yxbVar));
        canvas.drawRect(0.0f, 0.0f, width, f6, paint);
        super.dispatchDraw(canvas);
        k(canvas);
        j(canvas);
        canvas.restore();
    }

    @Override
    public final void e(Canvas canvas, float f) {
        this.P0 = true;
        draw(canvas);
        this.P0 = false;
    }

    public final void f() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed4.f():void");
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed4.g():void");
    }

    @Override
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public ArrayList<ab7> getMedia() {
        return this.O;
    }

    public ab7 getMessage() {
        return this.Q;
    }

    public int getMorphHeight() {
        return Math.round(bm.X1(this.d0, this.g0, this.h0));
    }

    public float getProgress() {
        return this.d0;
    }

    public float getShowMoreBottom() {
        TextView textView = this.w;
        return (textView.getScaleY() * textView.getMeasuredHeight()) + textView.getY();
    }

    public final boolean h(ab7 ab7Var) {
        if (ab7.N4(ab7Var.k) && !ab7Var.i4()) {
            boolean z = goa.a;
            if (ye6.e(1024) && !ab7Var.z3() && !ab7Var.u2()) {
                if (!ab7Var.z0 && !ab7Var.y0) {
                    if (ab7Var.B() && kt3.q(this.a).d(ab7Var)) {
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
        ValueAnimator valueAnimator = this.m0;
        if (valueAnimator != null) {
            this.m0 = null;
            valueAnimator.cancel();
        }
        this.l0 = 1.0f;
        this.w0 = false;
        this.z0 = false;
        w();
    }

    public final void j(Canvas canvas) {
        if (this.b0 && !this.P0) {
            float X1 = bm.X1(this.d0, bm.M(14.0f), l());
            if (hi6.a0) {
                canvas.drawLine(0.0f, getHeight() - 1, getWidth() - X1, getHeight() - 1, cyb.h0);
            } else {
                canvas.drawLine(X1, getHeight() - 1, getWidth(), getHeight() - 1, cyb.h0);
            }
        }
    }

    public final void k(Canvas canvas) {
        zc4[] zc4VarArr;
        if (this.l0 < 1.0f) {
            for (zc4 zc4Var : this.B0) {
                if (zc4Var != null) {
                    Paint paint = zc4Var.d;
                    Bitmap bitmap = zc4Var.b;
                    View view = zc4Var.a;
                    if (zc4Var.e > 0.0f && !bitmap.isRecycled()) {
                        canvas.save();
                        canvas.translate(view.getLeft(), view.getTop());
                        canvas.concat(view.getMatrix());
                        paint.setAlpha((int) (Math.min(1.0f, zc4Var.e) * 255.0f));
                        if (zc4Var.c) {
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
        float f = this.l0;
        if (f >= 1.0f || this.B0[i] == null) {
            return 1.0f;
        }
        return f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        D(false);
        if (this.V) {
            C();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i();
        bm.r(this.N0);
    }

    @Override
    public final void onLayout(boolean r23, int r24, int r25, int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed4.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        int M2;
        float M3;
        float M4;
        an anVar;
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
        float f = this.d0;
        if (this.T) {
            int M10 = bm.M(40.0f);
            if (this.a0 == 2) {
                M9 = bm.M(100.0f);
            } else {
                M9 = bm.M(72.0f);
            }
            M = M9 + M10;
        } else {
            M = bm.M(25.0f);
        }
        int i9 = size - M;
        int l = (size - l()) - bm.M(14.0f);
        TextView textView = this.n;
        int ceil = (int) Math.ceil(textView.getPaint().measureText(textView.getText().toString()));
        TextView textView2 = this.r;
        textView2.measure(0, 0);
        textView.measure(0, 0);
        if (textView2.getVisibility() == 8) {
            M2 = 0;
        } else {
            M2 = bm.M(10.0f) + textView2.getMeasuredWidth();
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(bm.M(140.0f), Integer.MIN_VALUE);
        dd4 dd4Var = this.x;
        dd4Var.measure(makeMeasureSpec, 0);
        float f2 = this.q0;
        if (dd4Var.getVisibility() == 8) {
            M3 = 0.0f;
        } else {
            M3 = bm.M(6.0f) + dd4Var.getMeasuredWidth();
        }
        this.u0 = A(f2, M3);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (bm.X1(f, d37.x(Math.round(((((goa.S0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f) + 12, i9, ceil) - Math.round(this.u0), ((l - ceil) - M2) - bm.M(8.0f)) / bm.U1(0.8666667f, 1.0f, this.d0))), Integer.MIN_VALUE);
        TextView textView3 = this.h;
        textView3.measure(makeMeasureSpec2, 0);
        this.i0 = bm.M(5.0f) + bm.M(10.0f) + Math.max(bm.M(Math.round(((((goa.S0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f)), Math.max(textView.getMeasuredHeight(), Math.round(textView3.getMeasuredHeight() * 0.8666667f)));
        this.j0 = bm.M(4.0f) + bm.M(12.0f) + Math.max(bm.M(20.0f), Math.max(textView3.getMeasuredHeight(), Math.max(textView.getMeasuredHeight(), textView2.getMeasuredHeight())));
        int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(l, Integer.MIN_VALUE);
        dd4 dd4Var2 = this.y;
        dd4Var2.measure(makeMeasureSpec3, 0);
        if (dd4Var2.getVisibility() == 8) {
            M4 = 0.0f;
        } else {
            M4 = bm.M(6.0f) + dd4Var2.getMeasuredHeight();
        }
        this.v0 = M4;
        float A = A(this.p0, M4);
        this.t0 = A;
        int i10 = this.j0;
        this.k0 = i10;
        this.j0 = Math.round(A) + i10;
        int i11 = 1073741824;
        this.s.measure(View.MeasureSpec.makeMeasureSpec(i9, 1073741824), 0);
        this.r0 = A(this.n0, anVar.getMeasuredHeight());
        int E = ct8.E(2.0f, bm.M(72.0f), 2);
        int M11 = bm.M(11.0f) + Math.round(this.r0) + this.i0;
        if (this.T) {
            i3 = bm.M(94.0f);
        } else {
            i3 = 0;
        }
        this.g0 = Math.max(M11, i3);
        int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(l, 1073741824);
        ld4 ld4Var = this.J;
        ld4Var.measure(makeMeasureSpec4, 0);
        if (this.U) {
            i4 = ld4Var.getMeasuredHeight();
        } else {
            i4 = 0;
        }
        this.C0 = i4;
        Layout layout = ld4Var.getLayout();
        if (layout != null && layout.getLineCount() > 10) {
            i5 = layout.getLineBottom(9);
        } else {
            i5 = this.C0;
        }
        this.D0 = i5;
        if (i5 < this.C0) {
            z = true;
        } else {
            z = false;
        }
        float A2 = A(this.o0, Math.round(bm.X1(this.e0, i5, i6)));
        this.s0 = A2;
        int round = Math.round(A2);
        this.I.measure(View.MeasureSpec.makeMeasureSpec(l, 1073741824), View.MeasureSpec.makeMeasureSpec(round, 1073741824));
        TextView textView4 = this.w;
        textView4.measure(0, 0);
        int M12 = bm.M(4.0f) + Math.max(bm.M(20.0f), textView4.getMeasuredHeight());
        if (z) {
            i7 = Math.round((1.0f - this.e0) * M12);
        } else {
            i7 = 0;
        }
        ArrayList arrayList = this.O;
        int size2 = arrayList.size();
        if (this.G0.length != size2) {
            this.G0 = new int[size2];
            this.H0 = new int[size2];
        }
        if (size2 == 0) {
            this.E0 = 0;
        } else if (size2 == 1) {
            float c = c((ab7) arrayList.get(0));
            float f3 = l;
            float min = Math.min(f3 / c, Math.min(bm.M(420.0f), 1.25f * f3));
            this.H0[0] = (int) Math.min(f3, c * min);
            this.E0 = (int) Math.max(min, bm.M(120.0f));
        } else {
            float f4 = l;
            this.E0 = (int) Math.min(bm.M(220.0f), 0.75f * f4);
            int i12 = 0;
            int i13 = 0;
            while (i12 < size2) {
                float c2 = c((ab7) arrayList.get(i12));
                this.G0[i12] = i13;
                int[] iArr2 = this.H0;
                float f5 = this.E0;
                iArr2[i12] = (int) Math.min(f4, Math.max(f5 * 0.5f, Math.min(f5 * 1.6f, f5 * c2)));
                i13 = ps9.v(4.0f, this.H0[i12], i13);
                i12++;
                i11 = 1073741824;
            }
        }
        int i14 = i11;
        this.K.measure(View.MeasureSpec.makeMeasureSpec(size, i14), View.MeasureSpec.makeMeasureSpec(this.E0, i14));
        int i15 = this.j0;
        boolean z2 = this.U;
        if (z2) {
            i8 = round + i7;
        } else {
            i8 = 0;
        }
        int i16 = i8 + i15;
        if (this.E0 > 0) {
            int i17 = round + i7;
            if (z2) {
                i15 += i17;
                M8 = bm.M(8.0f);
            } else {
                M8 = bm.M(4.0f);
            }
            i16 = M8 + i15 + this.E0;
        }
        this.h0 = d37.e(12.0f, i16, bm.M(goa.S0 + 44));
        int M13 = bm.M(goa.S0 + 20);
        this.c.measure(View.MeasureSpec.makeMeasureSpec(M13, 1073741824), View.MeasureSpec.makeMeasureSpec(M13, 1073741824));
        int i18 = 0;
        while (true) {
            yc4[] yc4VarArr = this.d;
            if (i18 >= yc4VarArr.length) {
                break;
            }
            int i19 = this.a0;
            if (i19 >= 3) {
                M6 = E;
            } else if (i19 == 2) {
                M6 = bm.M(48.0f);
            } else {
                M6 = bm.M(72.0f);
            }
            if (this.a0 >= 3 && i18 > 0) {
                M7 = E;
            } else {
                M7 = bm.M(72.0f);
            }
            if (i18 < this.a0) {
                if (i18 < this.H0.length && f > 0.0f) {
                    M6 = Math.round(bm.X1(f, M6, iArr[i18]));
                    M7 = Math.round(bm.X1(f, M7, this.E0));
                }
            }
            yc4VarArr[i18].measure(View.MeasureSpec.makeMeasureSpec(M6, 1073741824), View.MeasureSpec.makeMeasureSpec(M7, 1073741824));
            i18++;
        }
        for (TextView textView5 : this.e) {
            if (this.a0 == 2) {
                M5 = bm.M(40.0f);
            } else {
                M5 = bm.M(64.0f);
            }
            textView5.measure(View.MeasureSpec.makeMeasureSpec(M5, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(16.0f), 1073741824));
        }
        setMeasuredDimension(size, Math.round(bm.X1(f, this.g0, this.h0)));
    }

    public final boolean p(int i) {
        if (this.d0 >= 1.0f) {
            ArrayList arrayList = this.M;
            if (i < arrayList.size() && ((mf0) arrayList.get(i)).getImageReceiver().C()) {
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
        if (!this.V) {
            ArrayList arrayList = this.O;
            if (!arrayList.isEmpty()) {
                ?? r2 = 1;
                this.V = true;
                if (this.I0.length != arrayList.size()) {
                    this.I0 = new String[arrayList.size()];
                }
                boolean z3 = false;
                int i = 0;
                while (i < arrayList.size()) {
                    String[] strArr = this.I0;
                    Point point = bm.q;
                    strArr[i] = ((int) (Math.min(point.x, point.y) / bm.p)) + "_" + ((int) (min * 1.34f));
                    ab7 ab7Var = (ab7) arrayList.get(i);
                    boolean h = h(ab7Var);
                    ArrayList arrayList2 = this.M;
                    if (h) {
                        mf0 mf0Var = (mf0) arrayList2.get(i);
                        String str = this.I0[i];
                        if (this.d0 >= 1.0f) {
                            z2 = r2;
                        } else {
                            z2 = z3;
                        }
                        TLRPC.Document F0 = ab7Var.F0();
                        st5 st5Var = null;
                        TLRPC.PhotoSize x = wf4.x(F0.thumbs, bm.a1(z3), z3, null, r2);
                        TLRPC.PhotoSize x2 = wf4.x(F0.thumbs, 40, z3, null, z3);
                        ImageReceiver imageReceiver = mf0Var.getImageReceiver();
                        imageReceiver.x0 = r2;
                        imageReceiver.u0 = z2;
                        imageReceiver.M(r2);
                        st5 b = st5.b(F0);
                        st5 c = st5.c(x, F0);
                        if (x2 != null && x2 != x) {
                            st5Var = st5.c(x2, F0);
                        }
                        imageReceiver.Y(b, "g", c, str, st5Var, io4.o(str, "_b"), ab7Var.I1, F0.size, null, ab7Var, 0);
                        if (z2) {
                            imageReceiver.w0(false);
                        }
                    } else {
                        y((mf0) arrayList2.get(i), ab7Var, bm.a1(z3), false, this.I0[i], false);
                    }
                    i++;
                    r2 = 1;
                    z3 = false;
                }
                for (int i2 = 0; i2 < this.a0 && i2 < arrayList.size(); i2++) {
                    y(this.d[i2], (ab7) arrayList.get(i2), bm.a1(false), false, this.I0[i2], true);
                }
                if (this.d0 >= 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                this.O0 = z;
                C();
            }
        }
    }

    public final void r(View view, float f, float f2, float f3) {
        float f4;
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (hi6.a0) {
            f4 = measuredWidth;
        } else {
            f4 = 0.0f;
        }
        view.setPivotX(f4);
        view.setPivotY(0.0f);
        view.setScaleX(f3);
        view.setScaleY(f3);
        if (hi6.a0) {
            f = (getMeasuredWidth() - f) - measuredWidth;
        }
        int floor = (int) Math.floor(f);
        int floor2 = (int) Math.floor(f2);
        view.layout(floor, floor2, measuredWidth + floor, measuredHeight + floor2);
        view.setTranslationX(f - floor);
        view.setTranslationY(f2 - floor2);
    }

    public void setHost(ad4 ad4Var) {
        this.P = ad4Var;
    }

    public void setMessage(ab7 ab7Var) {
        x(ab7Var, null);
    }

    @Override
    public void setScrimHidden(boolean z) {
        if (this.Q0 != z) {
            this.Q0 = z;
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
    }

    public final void v() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed4.v():void");
    }

    public final void w() {
        int i = 0;
        while (true) {
            zc4[] zc4VarArr = this.B0;
            if (i < zc4VarArr.length) {
                zc4 zc4Var = zc4VarArr[i];
                if (zc4Var != null) {
                    zc4Var.b.recycle();
                }
                zc4VarArr[i] = null;
                i++;
            } else {
                return;
            }
        }
    }

    public final void x(ab7 ab7Var, ArrayList arrayList) {
        TLObject X1;
        String str;
        int i;
        aj7 aj7Var;
        int u0;
        CharSequence charSequence;
        String P;
        TextView textView;
        String str2;
        int i2;
        TextView[] textViewArr;
        yc4[] yc4VarArr;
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
        int i5;
        int i6;
        int i7;
        boolean z5;
        ArrayList arrayList4 = arrayList;
        a();
        this.Q = ab7Var;
        TLRPC.Message message = ab7Var.k;
        long B0 = ab7.B0(message);
        int i8 = (B0 > 0L ? 1 : (B0 == 0L ? 0 : -1));
        int i9 = this.a;
        if (i8 < 0) {
            X1 = lj7.s1(i9).M0(Long.valueOf(-B0));
        } else {
            X1 = lj7.s1(i9).X1(Long.valueOf(B0));
        }
        ad0 ad0Var = new ad0((yxb) null);
        if (X1 instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) X1;
            ad0Var.p(chat);
            str = chat.title;
            i = bf2.F(chat);
        } else if (X1 instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) X1;
            ad0Var.q(user);
            str = rlc.r(user);
            i = rlc.f(user);
        } else {
            str = "";
            i = 0;
        }
        yxb yxbVar = this.b;
        if (i < 7) {
            u0 = cyb.u0(cyb.l8[i], yxbVar);
        } else {
            bj7 bj7Var = lj7.s1(i9).H3;
            if (bj7Var != null) {
                aj7Var = bj7Var.d(i);
            } else {
                aj7Var = null;
            }
            if (aj7Var != null) {
                u0 = aj7Var.e(0, yxbVar);
            } else {
                u0 = cyb.u0(cyb.l8[0], yxbVar);
            }
        }
        this.c0 = u0;
        this.c.g(X1, ad0Var);
        ArrayList arrayList5 = ab7Var.a2;
        if (arrayList5 == null || arrayList5.isEmpty() || (charSequence = bm.y1(str, arrayList5, yxbVar)) == null) {
            charSequence = str;
        }
        TextView textView2 = this.h;
        textView2.setText(qy3.m(charSequence, textView2.getPaint().getFontMetricsInt(), false, null, 0));
        long j = message.date;
        long currentTimeMillis = (System.currentTimeMillis() / 1000) - j;
        if (currentTimeMillis >= 3600 && currentTimeMillis < 86400) {
            P = hi6.G((int) (currentTimeMillis / 3600), "ShortHoursAgo", new Object[0]);
        } else {
            P = hi6.P(j);
        }
        this.n.setText(P);
        int i10 = message.views;
        if (i10 > 0) {
            str2 = hi6.S(null, i10);
        } else {
            str2 = null;
        }
        TextView textView3 = this.r;
        textView3.setText(str2);
        if (message.views > 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        textView3.setVisibility(i2);
        this.S = arrayList4;
        boolean z6 = true;
        if (arrayList4 == null || arrayList4.size() <= 1) {
            arrayList4 = new ArrayList(1);
            arrayList4.add(ab7Var);
        }
        this.R = arrayList4;
        ArrayList arrayList6 = this.O;
        arrayList6.clear();
        int size = arrayList4.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList4.get(i11);
            i11++;
            ab7 ab7Var2 = (ab7) obj;
            if (o(ab7Var2)) {
                arrayList6.add(ab7Var2);
            }
        }
        i();
        v();
        f();
        g();
        this.a0 = 0;
        int i12 = 0;
        while (true) {
            textViewArr = this.e;
            if (i12 >= textViewArr.length) {
                break;
            }
            wc4 wc4Var = (wc4) textViewArr[i12];
            wc4Var.c(false, false);
            wc4Var.a = null;
            this.f[i12] = false;
            i12++;
        }
        int i13 = 0;
        while (true) {
            int size2 = arrayList4.size();
            yc4VarArr = this.d;
            if (i13 >= size2 || (i7 = this.a0) >= yc4VarArr.length) {
                break;
            }
            yc4 yc4Var = yc4VarArr[i7];
            yc4Var.setImageDrawable(null);
            if (y(yc4Var, (ab7) arrayList4.get(i13), bm.M(72.0f), true, "72_72", false)) {
                textViewArr[this.a0].setText(E((ab7) arrayList4.get(i13)));
                if (ab7.N4(((ab7) arrayList4.get(i13)).k) && !h((ab7) arrayList4.get(i13))) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (yc4Var.H != z5) {
                    yc4Var.H = z5;
                    yc4Var.invalidate();
                }
                this.a0++;
            }
            i13++;
        }
        if (this.a0 > 0) {
            z = true;
        } else {
            z = false;
        }
        this.T = z;
        for (int i14 = 0; i14 < yc4VarArr.length; i14++) {
            yc4 yc4Var2 = yc4VarArr[i14];
            if (i14 < this.a0) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            yc4Var2.setVisibility(i6);
            if (i14 >= this.a0) {
                yc4VarArr[i14].setImageDrawable(null);
            }
        }
        if (this.a0 < 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.W = z2;
        b(z2);
        for (int i15 = 0; i15 < textViewArr.length; i15++) {
            TextView textView4 = textViewArr[i15];
            if (i15 < this.a0 && !TextUtils.isEmpty(textView4.getText())) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            textView4.setVisibility(i5);
        }
        this.V = false;
        this.K.scrollTo(0, 0);
        while (true) {
            arrayList2 = this.M;
            int size3 = arrayList2.size();
            int size4 = arrayList6.size();
            arrayList3 = this.N;
            if (size3 >= size4) {
                break;
            }
            yc4 yc4Var3 = new yc4(getContext());
            yc4Var3.setRoundRadius(bm.M(10.0f));
            yc4Var3.getImageReceiver().l1 = (byte) 2;
            yc4Var3.getImageReceiver().h1 = new tc4(this);
            yc4Var3.setTag(Integer.valueOf(arrayList2.size()));
            arrayList2.add(yc4Var3);
            kd kdVar = this.L;
            kdVar.addView(yc4Var3);
            wc4 wc4Var2 = new wc4(getContext());
            z(wc4Var2, 12, cyb.A6);
            wc4Var2.setTextColor(-1);
            wc4Var2.setGravity(17);
            wc4Var2.setTag(Integer.valueOf(arrayList3.size()));
            arrayList3.add(wc4Var2);
            kdVar.addView(wc4Var2);
        }
        int i16 = 0;
        while (i16 < arrayList2.size()) {
            mf0 mf0Var = (mf0) arrayList2.get(i16);
            TextView textView5 = (TextView) arrayList3.get(i16);
            mf0Var.setImageDrawable(null);
            if (i16 < arrayList6.size()) {
                z3 = z6;
            } else {
                z3 = false;
            }
            if (z3) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            mf0Var.setVisibility(i3);
            if (z3) {
                str3 = E((ab7) arrayList6.get(i16));
            } else {
                str3 = null;
            }
            wc4 wc4Var3 = (wc4) textView5;
            wc4Var3.c(false, false);
            wc4Var3.a = null;
            textView5.setText(str3);
            if (TextUtils.isEmpty(str3)) {
                i4 = 8;
            } else {
                i4 = 0;
            }
            textView5.setVisibility(i4);
            yc4 yc4Var4 = (yc4) mf0Var;
            if (z3 && ab7.N4(((ab7) arrayList6.get(i16)).k) && !h((ab7) arrayList6.get(i16))) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (yc4Var4.H != z4) {
                yc4Var4.H = z4;
                yc4Var4.invalidate();
            }
            i16++;
            z6 = true;
        }
        bm.r(this.N0);
        setContentDescription(str + ", " + ((Object) textView.getText()) + ", " + ((Object) this.s.getText()));
        ad4 ad4Var = this.P;
        if (ad4Var != null) {
            ht7 ht7Var = (ht7) ad4Var;
            mt7 mt7Var = ht7Var.F3;
            jt7 jt7Var = (jt7) mt7Var.W.get(mt7.D1(ht7Var.o3, ab7Var));
            if (jt7Var == null) {
                jt7Var = mt7Var.V;
            }
            this.d0 = Math.max(0.0f, Math.min(1.0f, jt7Var.a));
            ht7 ht7Var2 = (ht7) this.P;
            jt7 jt7Var2 = (jt7) ht7Var2.F3.X.get(mt7.D1(ht7Var2.o3, ab7Var));
            if (jt7Var2 != null) {
                f = jt7Var2.a;
            } else {
                f = 0.0f;
            }
            this.e0 = Math.max(0.0f, Math.min(1.0f, f));
        }
        if (this.d0 > 0.0f) {
            q();
        }
        requestLayout();
    }

    public final void z(TextView textView, int i, int i2) {
        textView.setTextSize(1, i);
        ezb.X(textView, i2, this.b);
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
