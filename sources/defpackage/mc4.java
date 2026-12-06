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
public final class mc4 extends FrameLayout implements ry5 {
    public static final int R0 = 0;
    public final Rect A0;
    public final hc4[] B0;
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
    public final tc4 J;
    public float J0;
    public final cc4 K;
    public final Paint K0;
    public final ld L;
    public final TextPaint L0;
    public final ArrayList M;
    public Drawable M0;
    public final ArrayList N;
    public final zb4 N0;
    public final ArrayList O;
    public boolean O0;
    public ic4 P;
    public boolean P0;
    public k97 Q;
    public boolean Q0;
    public ArrayList R;
    public ArrayList S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final int a;
    public int a0;
    public final nvb b;
    public boolean b0;
    public final gf0 c;
    public int c0;
    public final gc4[] d;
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
    public final tm s;
    public float s0;
    public float t0;
    public float u0;
    public float v0;
    public final TextView w;
    public boolean w0;
    public final lc4 x;
    public float x0;
    public final lc4 y;
    public float y0;
    public boolean z0;

    public mc4(int i, nvb nvbVar, Context context) {
        super(context);
        this.d = new gc4[3];
        this.e = new TextView[3];
        this.f = new boolean[3];
        this.M = new ArrayList();
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.f0 = 1.0f;
        this.l0 = 1.0f;
        this.A0 = new Rect();
        this.B0 = new hc4[4];
        int i2 = 0;
        this.G0 = new int[0];
        this.H0 = new int[0];
        this.I0 = new String[0];
        this.K0 = new Paint(1);
        this.L0 = new TextPaint(1);
        this.N0 = new zb4(this, (byte) 0);
        this.a = i;
        this.b = nvbVar;
        setWillNotDraw(false);
        gf0 gf0Var = new gf0(context);
        this.c = gf0Var;
        gf0Var.setRoundRadius(ul.M(8.0f));
        addView(gf0Var);
        int i3 = svb.G6;
        TextView textView = new TextView(context);
        z(textView, 15, i3);
        this.h = textView;
        yt7.i(textView);
        textView.setTypeface(ul.o());
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView);
        int i4 = svb.q9;
        TextView textView2 = new TextView(context);
        z(textView2, 13, i4);
        this.n = textView2;
        textView2.setSingleLine(true);
        addView(textView2);
        TextView textView3 = new TextView(context);
        z(textView3, 13, i4);
        this.r = textView3;
        textView3.setSingleLine(true);
        textView3.setCompoundDrawablePadding(ul.M(3.0f));
        Drawable mutate = context.getDrawable(2131232432).mutate();
        this.H = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(svb.w0(i4, nvbVar), PorterDuff.Mode.SRC_IN));
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        textView3.setCompoundDrawables(mutate, null, null, null);
        addView(textView3);
        lc4 lc4Var = new lc4(i4, nvbVar, context);
        this.x = lc4Var;
        lc4Var.setSingleLine(true);
        lc4Var.setEllipsize(truncateAt);
        addView(lc4Var);
        lc4 lc4Var2 = new lc4(svb.y6, nvbVar, context);
        this.y = lc4Var2;
        lc4Var2.setMaxLines(2);
        lc4Var2.setEllipsize(truncateAt);
        int i5 = svb.J6;
        lc4Var2.setLinkTextColor(svb.w0(i5, nvbVar));
        addView(lc4Var2);
        tm tmVar = new tm(context);
        tmVar.setCacheType(26);
        z(tmVar, 15, svb.g9);
        this.s = tmVar;
        yt7.i(tmVar);
        tmVar.setMaxLines(3);
        tmVar.setEllipsize(truncateAt);
        tmVar.setGravity(8388659);
        addView(tmVar);
        b6 b6Var = new b6(context, (byte) 13);
        this.I = b6Var;
        final tc4 tc4Var = new tc4(context, nvbVar);
        this.J = tc4Var;
        tc4Var.setMonoCopier(new ac4(this));
        tc4Var.setOnLinkPressListener(new cb6(this) {
            public final mc4 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                k97 k97Var;
                boolean b;
                String url;
                byte b2 = r3;
                mc4 mc4Var = this.b;
                switch (b2) {
                    case 0:
                        ic4 ic4Var = mc4Var.P;
                        if (ic4Var != null && (k97Var = mc4Var.Q) != null) {
                            if (!((mr7) ic4Var).X1(k97Var, clickableSpan)) {
                                ((mr7) mc4Var.P).s3.f(tc4Var, mc4Var.Q, mc4Var.R, clickableSpan, false);
                                return;
                            }
                            return;
                        }
                        clickableSpan.onClick(mc4Var.J);
                        return;
                    default:
                        if (mc4Var.P != null && mc4Var.Q != null) {
                            tc4 tc4Var2 = tc4Var;
                            tc4Var2.performHapticFeedback(0);
                            ic4 ic4Var2 = mc4Var.P;
                            k97 k97Var2 = mc4Var.Q;
                            ArrayList arrayList = mc4Var.R;
                            mr7 mr7Var = (mr7) ic4Var2;
                            rr7 rr7Var = mr7Var.F3;
                            or7 or7Var = (or7) rr7Var.W.get(rr7.z1(mr7Var.o3, k97Var2));
                            if (or7Var != null) {
                                b = or7Var.b();
                            } else {
                                b = rr7Var.V.b();
                            }
                            if (!b) {
                                hs7 hs7Var = mr7Var.s3;
                                rr7 rr7Var2 = hs7Var.a;
                                if (clickableSpan != null && rr7Var2.getParentActivity() != null) {
                                    if (clickableSpan instanceof fgc) {
                                        if (!hs7Var.c(k97Var2, clickableSpan)) {
                                            hs7Var.f(tc4Var2, k97Var2, arrayList, clickableSpan, true);
                                            return;
                                        }
                                        return;
                                    } else if (clickableSpan instanceof rr4) {
                                        rr4 rr4Var = (rr4) clickableSpan;
                                        hs7Var.j(tc4Var2, k97Var2, arrayList, rr4Var, rr4Var.b);
                                        return;
                                    } else if (clickableSpan instanceof cgc) {
                                        String url2 = ((cgc) clickableSpan).getURL();
                                        if (url2 != null) {
                                            if (url2.startsWith("tel:")) {
                                                hs7Var.l(tc4Var2, clickableSpan, url2.substring(4));
                                                return;
                                            } else if (url2.startsWith("tonaddress:")) {
                                                hs7Var.m(tc4Var2, clickableSpan, url2.substring(11));
                                                return;
                                            } else if (url2.startsWith("card:")) {
                                                hs7Var.i(tc4Var2, clickableSpan, url2.substring(5));
                                                return;
                                            } else if (!url2.startsWith("/") && !url2.startsWith("video") && !url2.startsWith("audio")) {
                                                if (url2.startsWith("@")) {
                                                    String substring = url2.substring(1);
                                                    hu1 d = hs7Var.d(tc4Var2, clickableSpan);
                                                    TLObject c2 = hs7Var.a().c2(substring);
                                                    wn1 wn1Var = new wn1(hs7Var, d, tc4Var2, substring, clickableSpan, (byte) 7);
                                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(rr7Var2.getCurrentAccount());
                                                    TL_account.checkUsername checkusername = new TL_account.checkUsername();
                                                    checkusername.username = substring;
                                                    d.b = new bv2(connectionsManager, connectionsManager.sendRequest(checkusername, new po0(hs7Var, c2, wn1Var, substring, connectionsManager, d, (byte) 3)), (byte) 2);
                                                    d.d();
                                                    return;
                                                }
                                                hs7Var.k(tc4Var2, k97Var2, arrayList, clickableSpan, url2);
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        return;
                                    } else if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                        if (url.startsWith("tel:")) {
                                            hs7Var.l(tc4Var2, clickableSpan, url.substring(4));
                                            return;
                                        } else {
                                            hs7Var.k(tc4Var2, k97Var2, arrayList, clickableSpan, url);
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
        tc4Var.setOnLinkLongPressListener(new cb6(this) {
            public final mc4 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                k97 k97Var;
                boolean b;
                String url;
                byte b2 = r3;
                mc4 mc4Var = this.b;
                switch (b2) {
                    case 0:
                        ic4 ic4Var = mc4Var.P;
                        if (ic4Var != null && (k97Var = mc4Var.Q) != null) {
                            if (!((mr7) ic4Var).X1(k97Var, clickableSpan)) {
                                ((mr7) mc4Var.P).s3.f(tc4Var, mc4Var.Q, mc4Var.R, clickableSpan, false);
                                return;
                            }
                            return;
                        }
                        clickableSpan.onClick(mc4Var.J);
                        return;
                    default:
                        if (mc4Var.P != null && mc4Var.Q != null) {
                            tc4 tc4Var2 = tc4Var;
                            tc4Var2.performHapticFeedback(0);
                            ic4 ic4Var2 = mc4Var.P;
                            k97 k97Var2 = mc4Var.Q;
                            ArrayList arrayList = mc4Var.R;
                            mr7 mr7Var = (mr7) ic4Var2;
                            rr7 rr7Var = mr7Var.F3;
                            or7 or7Var = (or7) rr7Var.W.get(rr7.z1(mr7Var.o3, k97Var2));
                            if (or7Var != null) {
                                b = or7Var.b();
                            } else {
                                b = rr7Var.V.b();
                            }
                            if (!b) {
                                hs7 hs7Var = mr7Var.s3;
                                rr7 rr7Var2 = hs7Var.a;
                                if (clickableSpan != null && rr7Var2.getParentActivity() != null) {
                                    if (clickableSpan instanceof fgc) {
                                        if (!hs7Var.c(k97Var2, clickableSpan)) {
                                            hs7Var.f(tc4Var2, k97Var2, arrayList, clickableSpan, true);
                                            return;
                                        }
                                        return;
                                    } else if (clickableSpan instanceof rr4) {
                                        rr4 rr4Var = (rr4) clickableSpan;
                                        hs7Var.j(tc4Var2, k97Var2, arrayList, rr4Var, rr4Var.b);
                                        return;
                                    } else if (clickableSpan instanceof cgc) {
                                        String url2 = ((cgc) clickableSpan).getURL();
                                        if (url2 != null) {
                                            if (url2.startsWith("tel:")) {
                                                hs7Var.l(tc4Var2, clickableSpan, url2.substring(4));
                                                return;
                                            } else if (url2.startsWith("tonaddress:")) {
                                                hs7Var.m(tc4Var2, clickableSpan, url2.substring(11));
                                                return;
                                            } else if (url2.startsWith("card:")) {
                                                hs7Var.i(tc4Var2, clickableSpan, url2.substring(5));
                                                return;
                                            } else if (!url2.startsWith("/") && !url2.startsWith("video") && !url2.startsWith("audio")) {
                                                if (url2.startsWith("@")) {
                                                    String substring = url2.substring(1);
                                                    hu1 d = hs7Var.d(tc4Var2, clickableSpan);
                                                    TLObject c2 = hs7Var.a().c2(substring);
                                                    wn1 wn1Var = new wn1(hs7Var, d, tc4Var2, substring, clickableSpan, (byte) 7);
                                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(rr7Var2.getCurrentAccount());
                                                    TL_account.checkUsername checkusername = new TL_account.checkUsername();
                                                    checkusername.username = substring;
                                                    d.b = new bv2(connectionsManager, connectionsManager.sendRequest(checkusername, new po0(hs7Var, c2, wn1Var, substring, connectionsManager, d, (byte) 3)), (byte) 2);
                                                    d.d();
                                                    return;
                                                }
                                                hs7Var.k(tc4Var2, k97Var2, arrayList, clickableSpan, url2);
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        return;
                                    } else if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                        if (url.startsWith("tel:")) {
                                            hs7Var.l(tc4Var2, clickableSpan, url.substring(4));
                                            return;
                                        } else {
                                            hs7Var.k(tc4Var2, k97Var2, arrayList, clickableSpan, url);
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
        tc4Var.setTextSize(1, fma.R0);
        qwb.X(tc4Var, i3, nvbVar);
        tc4Var.setLinkTextColor(svb.w0(i5, nvbVar));
        tc4Var.setIncludeFontPadding(false);
        tc4Var.setGravity(8388659);
        yt7.i(tc4Var);
        b6Var.addView(tc4Var);
        addView(b6Var);
        int i6 = svb.n6;
        TextView textView4 = new TextView(context);
        z(textView4, 15, i6);
        this.w = textView4;
        textView4.setText(fg6.M0(2131745012, null));
        textView4.setSingleLine(true);
        addView(textView4);
        ld ldVar = new ld((byte) 20, context, this);
        this.L = ldVar;
        cc4 cc4Var = new cc4(context, (byte) 0);
        this.K = cc4Var;
        cc4Var.setHorizontalScrollBarEnabled(false);
        cc4Var.setLayoutDirection(0);
        cc4Var.addView(ldVar, new FrameLayout.LayoutParams(-2, -1));
        cc4Var.setVisibility(4);
        cc4Var.setOnScrollChangeListener(new vv(this, (byte) 1));
        addView(cc4Var);
        int i7 = 0;
        while (true) {
            gc4[] gc4VarArr = this.d;
            if (i7 >= gc4VarArr.length) {
                break;
            }
            gc4 gc4Var = new gc4(context);
            gc4VarArr[i7] = gc4Var;
            gc4Var.setRoundRadius(ul.M(8.0f));
            gc4Var.getImageReceiver().l1 = (byte) 1;
            addView(gc4Var);
            i7++;
        }
        while (true) {
            TextView[] textViewArr = this.e;
            if (i2 < textViewArr.length) {
                TextView ec4Var = new ec4(context);
                z(ec4Var, 12, svb.G6);
                ec4Var.setTextColor(-1);
                ec4Var.setGravity(17);
                textViewArr[i2] = ec4Var;
                addView(ec4Var);
                i2++;
            } else {
                this.L0.setTextSize(ul.M(12.0f));
                this.L0.setTypeface(ul.o());
                this.L0.setColor(-1);
                a();
                return;
            }
        }
    }

    public static String E(k97 k97Var) {
        TLRPC.Document F0 = k97Var.F0();
        if (k97.L4(k97Var.k) && F0 != null) {
            ArrayList<TLRPC.DocumentAttribute> arrayList = F0.attributes;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i);
                i++;
                TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                if (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo) {
                    return ul.h0((int) documentAttribute2.duration, false, false);
                }
            }
        }
        return null;
    }

    public static java.lang.CharSequence F(int r2, android.text.TextPaint r3, java.lang.CharSequence r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mc4.F(int, android.text.TextPaint, java.lang.CharSequence):java.lang.CharSequence");
    }

    public static SpannableStringBuilder G(CharSequence charSequence, TextPaint textPaint, float f, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("￼ ");
        ro2 ro2Var = new ro2(2131232416, 0);
        ro2Var.c(Math.round(textPaint.getTextSize() * 1.15f));
        ro2Var.s = f;
        if (i != 0) {
            ro2Var.y = i;
        }
        spannableStringBuilder.setSpan(ro2Var, 0, 1, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    public static float c(k97 k97Var) {
        int i;
        int i2;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TLRPC.Document F0 = k97Var.F0();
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
            TLRPC.Photo s = s(k97Var);
            TLRPC.PhotoSize photoSize = null;
            if (s != null) {
                arrayList = s.sizes;
            } else if (F0 != null) {
                arrayList = F0.thumbs;
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                photoSize = df4.x(arrayList, ul.Z0(false), false, null, false);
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
        return ul.M(fma.R0 + 44);
    }

    public static int n() {
        if (fg6.a0) {
            return ul.M(14.0f);
        }
        return l();
    }

    public static boolean o(k97 k97Var) {
        if (k97Var.I1 != null) {
            return true;
        }
        TLRPC.Photo s = s(k97Var);
        if (s != null) {
            return !s.sizes.isEmpty();
        }
        TLRPC.Document F0 = k97Var.F0();
        if (F0 != null && !F0.thumbs.isEmpty()) {
            return true;
        }
        return false;
    }

    public static TLRPC.Photo s(k97 k97Var) {
        TLRPC.Photo photo;
        TLRPC.WebPage webPage;
        TLRPC.Message message = k97Var.k;
        if (message != null && message.rich_message != null) {
            return k97.D1(message);
        }
        TLRPC.MessageMedia o1 = k97.o1(message);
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
        return Math.max(11, fma.R0 - 1);
    }

    public static float u(float f, float f2, float f3) {
        return Math.max(0.0f, Math.min(1.0f, (f - f2) / (f3 - f2)));
    }

    public static boolean y(defpackage.gf0 r13, defpackage.k97 r14, int r15, boolean r16, java.lang.String r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mc4.y(gf0, k97, int, boolean, java.lang.String, boolean):boolean");
    }

    public final float A(float f, float f2) {
        float f3 = this.l0;
        if (f3 >= 1.0f) {
            return f2;
        }
        return ul.T1(f, f2, f3);
    }

    public final void B() {
        k97 k97Var;
        float f;
        boolean z;
        ic4 ic4Var = this.P;
        if (ic4Var != null && (k97Var = this.Q) != null) {
            mr7 mr7Var = (mr7) ic4Var;
            rr7 rr7Var = mr7Var.F3;
            or7 or7Var = (or7) rr7Var.W.get(rr7.z1(mr7Var.o3, k97Var));
            if (or7Var == null) {
                or7Var = rr7Var.V;
            }
            float f2 = or7Var.a;
            mr7 mr7Var2 = (mr7) this.P;
            or7 or7Var2 = (or7) mr7Var2.F3.X.get(rr7.z1(mr7Var2.o3, this.Q));
            if (or7Var2 != null) {
                f = or7Var2.a;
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
                        if (k97.L4(((k97) arrayList.get(i)).k)) {
                            ImageReceiver imageReceiver = ((gf0) arrayList2.get(i)).getImageReceiver();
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
        zb4 zb4Var = this.N0;
        ul.r(zb4Var);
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
                if (k97.L4(((k97) arrayList.get(i2)).k)) {
                    ym m = ((gf0) arrayList2.get(i2)).getImageReceiver().m();
                    if (m != null && (i = m.d[4]) > 0) {
                        ((ec4) this.N.get(i2)).d(ul.h0(Math.max(0, (i - m.o()) / 1000), false, false));
                    }
                    z = true;
                }
                i2++;
            }
            if (z) {
                ul.f3(zb4Var, 250L);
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
        n63 n63Var;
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
            lc4 lc4Var = this.y;
            lc4 lc4Var2 = this.x;
            if (z3) {
                this.n0 = this.r0;
                this.o0 = this.s0;
                this.p0 = this.t0;
                this.q0 = this.u0;
                this.y0 = A(this.y0, this.x0);
                w();
                hc4[] hc4VarArr = this.B0;
                if (z2) {
                    hc4VarArr[0] = hc4.a(this.s);
                    hc4 a = hc4.a(this.I);
                    hc4VarArr[1] = a;
                    if (a != null) {
                        a.c = true;
                    }
                }
                hc4VarArr[2] = hc4.a(lc4Var2);
                hc4VarArr[3] = hc4.a(lc4Var);
            }
            if (lc4Var.getVisibility() == 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (lc4Var2.getVisibility() == 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z2) {
                f();
            }
            g();
            if (z3 && !z4 && lc4Var.getVisibility() == 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.w0 = z6;
            if (z3 && !z5 && lc4Var2.getVisibility() == 0) {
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
            ofFloat.addUpdateListener(new lt1(this, (byte) 29));
            this.m0.addListener(new ji2(this, (byte) 22));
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
                n63Var = n63.f;
            } else {
                n63Var = n63.h;
            }
            valueAnimator3.setInterpolator(n63Var);
            this.m0.start();
            requestLayout();
        }
    }

    public final void a() {
        int i = this.F0;
        int i2 = fma.R0;
        if (i == i2) {
            return;
        }
        this.F0 = i2;
        float f = (((i2 * 2.0f) + 13.0f) / 3.0f) * 0.8666667f;
        this.h.setTextSize(1, f10.z(i2, 2.0f, 13.0f, 3.0f));
        this.n.setTextSize(1, f);
        TextView textView = this.r;
        textView.setTextSize(1, f);
        float f2 = f / 13.0f;
        Drawable drawable = this.H;
        drawable.setBounds(0, 0, Math.round(drawable.getIntrinsicWidth() * f2), Math.round(drawable.getIntrinsicHeight() * f2));
        textView.setCompoundDrawables(drawable, null, null, null);
        this.s.setTextSize(1, t());
        this.J.setTextSize(1, fma.R0);
        this.w.setTextSize(1, t());
        this.x.setTextSize(1, f);
        this.y.setTextSize(1, fma.R0 - 1);
    }

    public final void b(boolean z) {
        int M = ul.M(8.0f);
        gc4[] gc4VarArr = this.d;
        if (!z) {
            gc4VarArr[0].getImageReceiver().r0(M, 0, 0, M);
            gc4VarArr[1].getImageReceiver().r0(0, M, 0, 0);
            gc4VarArr[2].getImageReceiver().r0(0, 0, M, 0);
            return;
        }
        for (gc4 gc4Var : gc4VarArr) {
            gc4Var.setRoundRadius(M);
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
        boolean z = fg6.a0;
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
        int i = svb.Di;
        nvb nvbVar = this.b;
        int w0 = svb.w0(i, nvbVar);
        Paint paint = this.K0;
        paint.setColor(w0);
        float f6 = height;
        canvas.drawRect(f2, 0.0f, f, f6, paint);
        if (this.M0 == null) {
            Drawable mutate = getContext().getDrawable(2131232458).mutate();
            this.M0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        String M0 = fg6.M0(2131747987, null);
        float f7 = 1.0f;
        float min = Math.min(1.0f, f4 / ul.M(88.0f));
        if (z) {
            f3 = 2.0f;
            M = width - (ul.M(88.0f) / 2.0f);
        } else {
            f3 = 2.0f;
            M = ul.M(88.0f) / 2.0f;
        }
        float f8 = f6 / f3;
        canvas.save();
        canvas.clipRect(f2, 0.0f, f, f6);
        float T1 = ul.T1(0.6f, 1.0f, min);
        if (min >= 1.0f) {
            f7 = 1.1f;
        }
        float f9 = T1 * f7;
        int M2 = ul.M(24.0f);
        canvas.save();
        canvas.scale(f9, f9, M, f8 - ul.M(8.0f));
        float f10 = M2 / f3;
        this.M0.setBounds((int) (M - f10), (int) ((f8 - ul.M(8.0f)) - f10), (int) (M + f10), (int) ((f8 - ul.M(8.0f)) + f10));
        int i2 = (int) (min * 255.0f);
        this.M0.setAlpha(i2);
        this.M0.draw(canvas);
        canvas.restore();
        TextPaint textPaint = this.L0;
        textPaint.setAlpha(i2);
        canvas.drawText(M0, M - (textPaint.measureText(M0) / f3), f8 + ul.M(18.0f), textPaint);
        canvas.restore();
        canvas.save();
        if (z) {
            f4 = -f4;
        }
        canvas.translate(f4, 0.0f);
        paint.setColor(svb.w0(svb.d6, nvbVar));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mc4.f():void");
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mc4.g():void");
    }

    @Override
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public ArrayList<k97> getMedia() {
        return this.O;
    }

    public k97 getMessage() {
        return this.Q;
    }

    public int getMorphHeight() {
        return Math.round(ul.W1(this.d0, this.g0, this.h0));
    }

    public float getProgress() {
        return this.d0;
    }

    public float getShowMoreBottom() {
        TextView textView = this.w;
        return (textView.getScaleY() * textView.getMeasuredHeight()) + textView.getY();
    }

    public final boolean h(k97 k97Var) {
        if (k97.L4(k97Var.k) && !k97Var.h4()) {
            boolean z = fma.a;
            if (wc6.e(1024) && !k97Var.y3() && !k97Var.u2()) {
                if (!k97Var.z0 && !k97Var.y0) {
                    if (k97Var.B() && ss3.q(this.a).d(k97Var)) {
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
            float W1 = ul.W1(this.d0, ul.M(14.0f), l());
            if (fg6.a0) {
                canvas.drawLine(0.0f, getHeight() - 1, getWidth() - W1, getHeight() - 1, svb.j0);
            } else {
                canvas.drawLine(W1, getHeight() - 1, getWidth(), getHeight() - 1, svb.j0);
            }
        }
    }

    public final void k(Canvas canvas) {
        hc4[] hc4VarArr;
        if (this.l0 < 1.0f) {
            for (hc4 hc4Var : this.B0) {
                if (hc4Var != null) {
                    Paint paint = hc4Var.d;
                    Bitmap bitmap = hc4Var.b;
                    View view = hc4Var.a;
                    if (hc4Var.e > 0.0f && !bitmap.isRecycled()) {
                        canvas.save();
                        canvas.translate(view.getLeft(), view.getTop());
                        canvas.concat(view.getMatrix());
                        paint.setAlpha((int) (Math.min(1.0f, hc4Var.e) * 255.0f));
                        if (hc4Var.c) {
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
        ul.r(this.N0);
    }

    @Override
    public final void onLayout(boolean r23, int r24, int r25, int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mc4.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        int M2;
        float M3;
        float M4;
        tm tmVar;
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
            int M10 = ul.M(40.0f);
            if (this.a0 == 2) {
                M9 = ul.M(100.0f);
            } else {
                M9 = ul.M(72.0f);
            }
            M = M9 + M10;
        } else {
            M = ul.M(25.0f);
        }
        int i9 = size - M;
        int l = (size - l()) - ul.M(14.0f);
        TextView textView = this.n;
        int ceil = (int) Math.ceil(textView.getPaint().measureText(textView.getText().toString()));
        TextView textView2 = this.r;
        textView2.measure(0, 0);
        textView.measure(0, 0);
        if (textView2.getVisibility() == 8) {
            M2 = 0;
        } else {
            M2 = ul.M(10.0f) + textView2.getMeasuredWidth();
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(ul.M(140.0f), Integer.MIN_VALUE);
        lc4 lc4Var = this.x;
        lc4Var.measure(makeMeasureSpec, 0);
        float f2 = this.q0;
        if (lc4Var.getVisibility() == 8) {
            M3 = 0.0f;
        } else {
            M3 = ul.M(6.0f) + lc4Var.getMeasuredWidth();
        }
        this.u0 = A(f2, M3);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (ul.W1(f, ez6.x(Math.round(((((fma.R0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f) + 12, i9, ceil) - Math.round(this.u0), ((l - ceil) - M2) - ul.M(8.0f)) / ul.T1(0.8666667f, 1.0f, this.d0))), Integer.MIN_VALUE);
        TextView textView3 = this.h;
        textView3.measure(makeMeasureSpec2, 0);
        this.i0 = ul.M(5.0f) + ul.M(10.0f) + Math.max(ul.M(Math.round(((((fma.R0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f)), Math.max(textView.getMeasuredHeight(), Math.round(textView3.getMeasuredHeight() * 0.8666667f)));
        this.j0 = ul.M(4.0f) + ul.M(12.0f) + Math.max(ul.M(20.0f), Math.max(textView3.getMeasuredHeight(), Math.max(textView.getMeasuredHeight(), textView2.getMeasuredHeight())));
        int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(l, Integer.MIN_VALUE);
        lc4 lc4Var2 = this.y;
        lc4Var2.measure(makeMeasureSpec3, 0);
        if (lc4Var2.getVisibility() == 8) {
            M4 = 0.0f;
        } else {
            M4 = ul.M(6.0f) + lc4Var2.getMeasuredHeight();
        }
        this.v0 = M4;
        float A = A(this.p0, M4);
        this.t0 = A;
        int i10 = this.j0;
        this.k0 = i10;
        this.j0 = Math.round(A) + i10;
        int i11 = 1073741824;
        this.s.measure(View.MeasureSpec.makeMeasureSpec(i9, 1073741824), 0);
        this.r0 = A(this.n0, tmVar.getMeasuredHeight());
        int E = er8.E(2.0f, ul.M(72.0f), 2);
        int M11 = ul.M(11.0f) + Math.round(this.r0) + this.i0;
        if (this.T) {
            i3 = ul.M(94.0f);
        } else {
            i3 = 0;
        }
        this.g0 = Math.max(M11, i3);
        int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(l, 1073741824);
        tc4 tc4Var = this.J;
        tc4Var.measure(makeMeasureSpec4, 0);
        if (this.U) {
            i4 = tc4Var.getMeasuredHeight();
        } else {
            i4 = 0;
        }
        this.C0 = i4;
        Layout layout = tc4Var.getLayout();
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
        float A2 = A(this.o0, Math.round(ul.W1(this.e0, i5, i6)));
        this.s0 = A2;
        int round = Math.round(A2);
        this.I.measure(View.MeasureSpec.makeMeasureSpec(l, 1073741824), View.MeasureSpec.makeMeasureSpec(round, 1073741824));
        TextView textView4 = this.w;
        textView4.measure(0, 0);
        int M12 = ul.M(4.0f) + Math.max(ul.M(20.0f), textView4.getMeasuredHeight());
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
            float c = c((k97) arrayList.get(0));
            float f3 = l;
            float min = Math.min(f3 / c, Math.min(ul.M(420.0f), 1.25f * f3));
            this.H0[0] = (int) Math.min(f3, c * min);
            this.E0 = (int) Math.max(min, ul.M(120.0f));
        } else {
            float f4 = l;
            this.E0 = (int) Math.min(ul.M(220.0f), 0.75f * f4);
            int i12 = 0;
            int i13 = 0;
            while (i12 < size2) {
                float c2 = c((k97) arrayList.get(i12));
                this.G0[i12] = i13;
                int[] iArr2 = this.H0;
                float f5 = this.E0;
                iArr2[i12] = (int) Math.min(f4, Math.max(f5 * 0.5f, Math.min(f5 * 1.6f, f5 * c2)));
                i13 = to9.w(4.0f, this.H0[i12], i13);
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
                M8 = ul.M(8.0f);
            } else {
                M8 = ul.M(4.0f);
            }
            i16 = M8 + i15 + this.E0;
        }
        this.h0 = ez6.e(12.0f, i16, ul.M(fma.R0 + 44));
        int M13 = ul.M(fma.R0 + 20);
        this.c.measure(View.MeasureSpec.makeMeasureSpec(M13, 1073741824), View.MeasureSpec.makeMeasureSpec(M13, 1073741824));
        int i18 = 0;
        while (true) {
            gc4[] gc4VarArr = this.d;
            if (i18 >= gc4VarArr.length) {
                break;
            }
            int i19 = this.a0;
            if (i19 >= 3) {
                M6 = E;
            } else if (i19 == 2) {
                M6 = ul.M(48.0f);
            } else {
                M6 = ul.M(72.0f);
            }
            if (this.a0 >= 3 && i18 > 0) {
                M7 = E;
            } else {
                M7 = ul.M(72.0f);
            }
            if (i18 < this.a0) {
                if (i18 < this.H0.length && f > 0.0f) {
                    M6 = Math.round(ul.W1(f, M6, iArr[i18]));
                    M7 = Math.round(ul.W1(f, M7, this.E0));
                }
            }
            gc4VarArr[i18].measure(View.MeasureSpec.makeMeasureSpec(M6, 1073741824), View.MeasureSpec.makeMeasureSpec(M7, 1073741824));
            i18++;
        }
        for (TextView textView5 : this.e) {
            if (this.a0 == 2) {
                M5 = ul.M(40.0f);
            } else {
                M5 = ul.M(64.0f);
            }
            textView5.measure(View.MeasureSpec.makeMeasureSpec(M5, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ul.M(16.0f), 1073741824));
        }
        setMeasuredDimension(size, Math.round(ul.W1(f, this.g0, this.h0)));
    }

    public final boolean p(int i) {
        if (this.d0 >= 1.0f) {
            ArrayList arrayList = this.M;
            if (i < arrayList.size() && ((gf0) arrayList.get(i)).getImageReceiver().C()) {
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
                    Point point = ul.q;
                    strArr[i] = ((int) (Math.min(point.x, point.y) / ul.p)) + "_" + ((int) (min * 1.34f));
                    k97 k97Var = (k97) arrayList.get(i);
                    boolean h = h(k97Var);
                    ArrayList arrayList2 = this.M;
                    if (h) {
                        gf0 gf0Var = (gf0) arrayList2.get(i);
                        String str = this.I0[i];
                        if (this.d0 >= 1.0f) {
                            z2 = r2;
                        } else {
                            z2 = z3;
                        }
                        TLRPC.Document F0 = k97Var.F0();
                        sr5 sr5Var = null;
                        TLRPC.PhotoSize x = df4.x(F0.thumbs, ul.Z0(z3), z3, null, r2);
                        TLRPC.PhotoSize x2 = df4.x(F0.thumbs, 40, z3, null, z3);
                        ImageReceiver imageReceiver = gf0Var.getImageReceiver();
                        imageReceiver.x0 = r2;
                        imageReceiver.u0 = z2;
                        imageReceiver.M(r2);
                        sr5 b = sr5.b(F0);
                        sr5 c = sr5.c(x, F0);
                        if (x2 != null && x2 != x) {
                            sr5Var = sr5.c(x2, F0);
                        }
                        imageReceiver.Y(b, "g", c, str, sr5Var, xg4.o(str, "_b"), k97Var.I1, F0.size, null, k97Var, 0);
                        if (z2) {
                            imageReceiver.w0(false);
                        }
                    } else {
                        y((gf0) arrayList2.get(i), k97Var, ul.Z0(z3), false, this.I0[i], false);
                    }
                    i++;
                    r2 = 1;
                    z3 = false;
                }
                for (int i2 = 0; i2 < this.a0 && i2 < arrayList.size(); i2++) {
                    y(this.d[i2], (k97) arrayList.get(i2), ul.Z0(false), false, this.I0[i2], true);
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
        if (fg6.a0) {
            f4 = measuredWidth;
        } else {
            f4 = 0.0f;
        }
        view.setPivotX(f4);
        view.setPivotY(0.0f);
        view.setScaleX(f3);
        view.setScaleY(f3);
        if (fg6.a0) {
            f = (getMeasuredWidth() - f) - measuredWidth;
        }
        int floor = (int) Math.floor(f);
        int floor2 = (int) Math.floor(f2);
        view.layout(floor, floor2, measuredWidth + floor, measuredHeight + floor2);
        view.setTranslationX(f - floor);
        view.setTranslationY(f2 - floor2);
    }

    public void setHost(ic4 ic4Var) {
        this.P = ic4Var;
    }

    public void setMessage(k97 k97Var) {
        x(k97Var, null);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mc4.v():void");
    }

    public final void w() {
        int i = 0;
        while (true) {
            hc4[] hc4VarArr = this.B0;
            if (i < hc4VarArr.length) {
                hc4 hc4Var = hc4VarArr[i];
                if (hc4Var != null) {
                    hc4Var.b.recycle();
                }
                hc4VarArr[i] = null;
                i++;
            } else {
                return;
            }
        }
    }

    public final void x(k97 k97Var, ArrayList arrayList) {
        TLObject X1;
        String str;
        int i;
        gh7 gh7Var;
        int w0;
        CharSequence charSequence;
        String P;
        TextView textView;
        String str2;
        int i2;
        TextView[] textViewArr;
        gc4[] gc4VarArr;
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
        this.Q = k97Var;
        TLRPC.Message message = k97Var.k;
        long B0 = k97.B0(message);
        int i8 = (B0 > 0L ? 1 : (B0 == 0L ? 0 : -1));
        int i9 = this.a;
        if (i8 < 0) {
            X1 = qh7.s1(i9).M0(Long.valueOf(-B0));
        } else {
            X1 = qh7.s1(i9).X1(Long.valueOf(B0));
        }
        uc0 uc0Var = new uc0((nvb) null);
        if (X1 instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) X1;
            uc0Var.p(chat);
            str = chat.title;
            i = se2.F(chat);
        } else if (X1 instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) X1;
            uc0Var.q(user);
            str = ijc.r(user);
            i = ijc.f(user);
        } else {
            str = "";
            i = 0;
        }
        nvb nvbVar = this.b;
        if (i < 7) {
            w0 = svb.w0(svb.r8[i], nvbVar);
        } else {
            hh7 hh7Var = qh7.s1(i9).H3;
            if (hh7Var != null) {
                gh7Var = hh7Var.d(i);
            } else {
                gh7Var = null;
            }
            if (gh7Var != null) {
                w0 = gh7Var.e(0, nvbVar);
            } else {
                w0 = svb.w0(svb.r8[0], nvbVar);
            }
        }
        this.c0 = w0;
        this.c.g(X1, uc0Var);
        ArrayList arrayList5 = k97Var.a2;
        if (arrayList5 == null || arrayList5.isEmpty() || (charSequence = ul.x1(str, arrayList5, nvbVar)) == null) {
            charSequence = str;
        }
        TextView textView2 = this.h;
        textView2.setText(yx3.m(charSequence, textView2.getPaint().getFontMetricsInt(), false, null, 0));
        long j = message.date;
        long currentTimeMillis = (System.currentTimeMillis() / 1000) - j;
        if (currentTimeMillis >= 3600 && currentTimeMillis < 86400) {
            P = fg6.G((int) (currentTimeMillis / 3600), "ShortHoursAgo", new Object[0]);
        } else {
            P = fg6.P(j);
        }
        this.n.setText(P);
        int i10 = message.views;
        if (i10 > 0) {
            str2 = fg6.S(null, i10);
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
            arrayList4.add(k97Var);
        }
        this.R = arrayList4;
        ArrayList arrayList6 = this.O;
        arrayList6.clear();
        int size = arrayList4.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList4.get(i11);
            i11++;
            k97 k97Var2 = (k97) obj;
            if (o(k97Var2)) {
                arrayList6.add(k97Var2);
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
            ec4 ec4Var = (ec4) textViewArr[i12];
            ec4Var.c(false, false);
            ec4Var.a = null;
            this.f[i12] = false;
            i12++;
        }
        int i13 = 0;
        while (true) {
            int size2 = arrayList4.size();
            gc4VarArr = this.d;
            if (i13 >= size2 || (i7 = this.a0) >= gc4VarArr.length) {
                break;
            }
            gc4 gc4Var = gc4VarArr[i7];
            gc4Var.setImageDrawable(null);
            if (y(gc4Var, (k97) arrayList4.get(i13), ul.M(72.0f), true, "72_72", false)) {
                textViewArr[this.a0].setText(E((k97) arrayList4.get(i13)));
                if (k97.L4(((k97) arrayList4.get(i13)).k) && !h((k97) arrayList4.get(i13))) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (gc4Var.H != z5) {
                    gc4Var.H = z5;
                    gc4Var.invalidate();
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
        for (int i14 = 0; i14 < gc4VarArr.length; i14++) {
            gc4 gc4Var2 = gc4VarArr[i14];
            if (i14 < this.a0) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            gc4Var2.setVisibility(i6);
            if (i14 >= this.a0) {
                gc4VarArr[i14].setImageDrawable(null);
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
            gc4 gc4Var3 = new gc4(getContext());
            gc4Var3.setRoundRadius(ul.M(10.0f));
            gc4Var3.getImageReceiver().l1 = (byte) 2;
            gc4Var3.getImageReceiver().h1 = new ac4(this);
            gc4Var3.setTag(Integer.valueOf(arrayList2.size()));
            arrayList2.add(gc4Var3);
            ld ldVar = this.L;
            ldVar.addView(gc4Var3);
            ec4 ec4Var2 = new ec4(getContext());
            z(ec4Var2, 12, svb.G6);
            ec4Var2.setTextColor(-1);
            ec4Var2.setGravity(17);
            ec4Var2.setTag(Integer.valueOf(arrayList3.size()));
            arrayList3.add(ec4Var2);
            ldVar.addView(ec4Var2);
        }
        int i16 = 0;
        while (i16 < arrayList2.size()) {
            gf0 gf0Var = (gf0) arrayList2.get(i16);
            TextView textView5 = (TextView) arrayList3.get(i16);
            gf0Var.setImageDrawable(null);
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
            gf0Var.setVisibility(i3);
            if (z3) {
                str3 = E((k97) arrayList6.get(i16));
            } else {
                str3 = null;
            }
            ec4 ec4Var3 = (ec4) textView5;
            ec4Var3.c(false, false);
            ec4Var3.a = null;
            textView5.setText(str3);
            if (TextUtils.isEmpty(str3)) {
                i4 = 8;
            } else {
                i4 = 0;
            }
            textView5.setVisibility(i4);
            gc4 gc4Var4 = (gc4) gf0Var;
            if (z3 && k97.L4(((k97) arrayList6.get(i16)).k) && !h((k97) arrayList6.get(i16))) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (gc4Var4.H != z4) {
                gc4Var4.H = z4;
                gc4Var4.invalidate();
            }
            i16++;
            z6 = true;
        }
        ul.r(this.N0);
        setContentDescription(str + ", " + ((Object) textView.getText()) + ", " + ((Object) this.s.getText()));
        ic4 ic4Var = this.P;
        if (ic4Var != null) {
            mr7 mr7Var = (mr7) ic4Var;
            rr7 rr7Var = mr7Var.F3;
            or7 or7Var = (or7) rr7Var.W.get(rr7.z1(mr7Var.o3, k97Var));
            if (or7Var == null) {
                or7Var = rr7Var.V;
            }
            this.d0 = Math.max(0.0f, Math.min(1.0f, or7Var.a));
            mr7 mr7Var2 = (mr7) this.P;
            or7 or7Var2 = (or7) mr7Var2.F3.X.get(rr7.z1(mr7Var2.o3, k97Var));
            if (or7Var2 != null) {
                f = or7Var2.a;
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
        qwb.X(textView, i2, this.b);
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
