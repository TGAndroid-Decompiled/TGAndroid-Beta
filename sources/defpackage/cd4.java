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
public final class cd4 extends FrameLayout implements f16 {
    public static final int S0 = 0;
    public boolean A0;
    public final Rect B0;
    public final xc4[] C0;
    public int D0;
    public final bd4 E;
    public int E0;
    public int F;
    public int F0;
    public String G;
    public int G0;
    public boolean H;
    public int[] H0;
    public final Drawable I;
    public int[] I0;
    public final b6 J;
    public String[] J0;
    public final jd4 K;
    public float K0;
    public final tc4 L;
    public final Paint L0;
    public final kd M;
    public final TextPaint M0;
    public final ArrayList N;
    public Drawable N0;
    public final ArrayList O;
    public final qc4 O0;
    public final ArrayList P;
    public boolean P0;
    public yc4 Q;
    public boolean Q0;
    public fc7 R;
    public boolean R0;
    public ArrayList S;
    public ArrayList T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final int a;
    public boolean a0;
    public final k0c b;
    public int b0;
    public final mf0 c;
    public boolean c0;
    public final om d;
    public int d0;
    public final wc4[] e;
    public float e0;
    public final TextView[] f;
    public float f0;
    public float g0;
    public final boolean[] h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public float m0;
    public final TextView n;
    public ValueAnimator n0;
    public float o0;
    public float p0;
    public float q0;
    public final TextView r;
    public float r0;
    public final TextView s;
    public float s0;
    public float t0;
    public float u0;
    public float v0;
    public final an w;
    public float w0;
    public final TextView x;
    public boolean x0;
    public final bd4 y;
    public float y0;
    public float z0;

    public cd4(int i, k0c k0cVar, Context context) {
        super(context);
        this.e = new wc4[3];
        this.f = new TextView[3];
        this.h = new boolean[3];
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.g0 = 1.0f;
        this.m0 = 1.0f;
        this.B0 = new Rect();
        this.C0 = new xc4[4];
        int i2 = 0;
        this.H0 = new int[0];
        this.I0 = new int[0];
        this.J0 = new String[0];
        this.L0 = new Paint(1);
        this.M0 = new TextPaint(1);
        this.O0 = new qc4(this, (byte) 0);
        this.a = i;
        this.b = k0cVar;
        setWillNotDraw(false);
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(8.0f));
        addView(mf0Var);
        int i3 = p0c.A6;
        TextView textView = new TextView(context);
        z(textView, 15, i3);
        this.n = textView;
        xw7.i(textView);
        textView.setTypeface(bm.o());
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setCompoundDrawablePadding(bm.M(3.0f));
        addView(textView);
        om omVar = new om(bm.M(16.0f), textView);
        this.d = omVar;
        omVar.setBounds(0, 0, bm.M(16.0f), bm.M(16.0f));
        int i4 = p0c.k9;
        TextView textView2 = new TextView(context);
        z(textView2, 13, i4);
        this.r = textView2;
        textView2.setSingleLine(true);
        addView(textView2);
        TextView textView3 = new TextView(context);
        z(textView3, 13, i4);
        this.s = textView3;
        textView3.setSingleLine(true);
        textView3.setCompoundDrawablePadding(bm.M(3.0f));
        Drawable mutate = context.getDrawable(2131232438).mutate();
        this.I = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(p0c.u0(i4, k0cVar), PorterDuff.Mode.SRC_IN));
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        textView3.setCompoundDrawables(mutate, null, null, null);
        addView(textView3);
        bd4 bd4Var = new bd4(i4, k0cVar, context);
        this.y = bd4Var;
        bd4Var.setSingleLine(true);
        bd4Var.setEllipsize(truncateAt);
        addView(bd4Var);
        bd4 bd4Var2 = new bd4(p0c.s6, k0cVar, context);
        this.E = bd4Var2;
        bd4Var2.setMaxLines(2);
        bd4Var2.setEllipsize(truncateAt);
        int i5 = p0c.D6;
        bd4Var2.setLinkTextColor(p0c.u0(i5, k0cVar));
        addView(bd4Var2);
        an anVar = new an(context);
        anVar.setCacheType(26);
        z(anVar, 15, p0c.a9);
        this.w = anVar;
        xw7.i(anVar);
        anVar.setMaxLines(3);
        anVar.setEllipsize(truncateAt);
        anVar.setGravity(8388659);
        addView(anVar);
        b6 b6Var = new b6(context, (byte) 13);
        this.J = b6Var;
        final jd4 jd4Var = new jd4(context, k0cVar);
        this.K = jd4Var;
        jd4Var.setMonoCopier(new rc4(this));
        jd4Var.setOnLinkPressListener(new td6(this) {
            public final cd4 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                fc7 fc7Var;
                boolean b;
                String url;
                byte b2 = r3;
                cd4 cd4Var = this.b;
                switch (b2) {
                    case 0:
                        yc4 yc4Var = cd4Var.Q;
                        if (yc4Var != null && (fc7Var = cd4Var.R) != null) {
                            if (!((nu7) yc4Var).Y1(fc7Var, clickableSpan)) {
                                ((nu7) cd4Var.Q).r3.f(jd4Var, cd4Var.R, cd4Var.S, clickableSpan, false);
                                return;
                            }
                            return;
                        }
                        clickableSpan.onClick(cd4Var.K);
                        return;
                    default:
                        if (cd4Var.Q != null && cd4Var.R != null) {
                            jd4 jd4Var2 = jd4Var;
                            jd4Var2.performHapticFeedback(0);
                            yc4 yc4Var2 = cd4Var.Q;
                            fc7 fc7Var2 = cd4Var.R;
                            ArrayList arrayList = cd4Var.S;
                            nu7 nu7Var = (nu7) yc4Var2;
                            su7 su7Var = nu7Var.C3;
                            pu7 pu7Var = (pu7) su7Var.W.get(su7.B1(nu7Var.n3, fc7Var2));
                            if (pu7Var != null) {
                                b = pu7Var.b();
                            } else {
                                b = su7Var.V.b();
                            }
                            if (!b) {
                                hv7 hv7Var = nu7Var.r3;
                                su7 su7Var2 = hv7Var.a;
                                if (clickableSpan != null && su7Var2.getParentActivity() != null) {
                                    if (clickableSpan instanceof flc) {
                                        if (!hv7Var.c(fc7Var2, clickableSpan)) {
                                            hv7Var.f(jd4Var2, fc7Var2, arrayList, clickableSpan, true);
                                            return;
                                        }
                                        return;
                                    } else if (clickableSpan instanceof ls4) {
                                        ls4 ls4Var = (ls4) clickableSpan;
                                        hv7Var.j(jd4Var2, fc7Var2, arrayList, ls4Var, ls4Var.b);
                                        return;
                                    } else if (clickableSpan instanceof clc) {
                                        String url2 = ((clc) clickableSpan).getURL();
                                        if (url2 != null) {
                                            if (url2.startsWith("tel:")) {
                                                hv7Var.l(jd4Var2, clickableSpan, url2.substring(4));
                                                return;
                                            } else if (url2.startsWith("tonaddress:")) {
                                                hv7Var.m(jd4Var2, clickableSpan, url2.substring(11));
                                                return;
                                            } else if (url2.startsWith("card:")) {
                                                hv7Var.i(jd4Var2, clickableSpan, url2.substring(5));
                                                return;
                                            } else if (!url2.startsWith("/") && !url2.startsWith("video") && !url2.startsWith("audio")) {
                                                if (url2.startsWith("@")) {
                                                    String substring = url2.substring(1);
                                                    au1 d = hv7Var.d(jd4Var2, clickableSpan);
                                                    TLObject e2 = hv7Var.a().e2(substring);
                                                    tn1 tn1Var = new tn1(hv7Var, d, jd4Var2, substring, clickableSpan, (byte) 7);
                                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(su7Var2.getCurrentAccount());
                                                    TLMethod_account_checkUsername tLMethod_account_checkUsername = new TLMethod_account_checkUsername();
                                                    tLMethod_account_checkUsername.username = substring;
                                                    d.b = new ov2(connectionsManager, connectionsManager.sendRequest(tLMethod_account_checkUsername, new to0(hv7Var, e2, tn1Var, substring, connectionsManager, d, (byte) 4)), (byte) 2);
                                                    d.d();
                                                    return;
                                                }
                                                hv7Var.k(jd4Var2, fc7Var2, arrayList, clickableSpan, url2);
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        return;
                                    } else if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                        if (url.startsWith("tel:")) {
                                            hv7Var.l(jd4Var2, clickableSpan, url.substring(4));
                                            return;
                                        } else {
                                            hv7Var.k(jd4Var2, fc7Var2, arrayList, clickableSpan, url);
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
        jd4Var.setOnLinkLongPressListener(new td6(this) {
            public final cd4 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                fc7 fc7Var;
                boolean b;
                String url;
                byte b2 = r3;
                cd4 cd4Var = this.b;
                switch (b2) {
                    case 0:
                        yc4 yc4Var = cd4Var.Q;
                        if (yc4Var != null && (fc7Var = cd4Var.R) != null) {
                            if (!((nu7) yc4Var).Y1(fc7Var, clickableSpan)) {
                                ((nu7) cd4Var.Q).r3.f(jd4Var, cd4Var.R, cd4Var.S, clickableSpan, false);
                                return;
                            }
                            return;
                        }
                        clickableSpan.onClick(cd4Var.K);
                        return;
                    default:
                        if (cd4Var.Q != null && cd4Var.R != null) {
                            jd4 jd4Var2 = jd4Var;
                            jd4Var2.performHapticFeedback(0);
                            yc4 yc4Var2 = cd4Var.Q;
                            fc7 fc7Var2 = cd4Var.R;
                            ArrayList arrayList = cd4Var.S;
                            nu7 nu7Var = (nu7) yc4Var2;
                            su7 su7Var = nu7Var.C3;
                            pu7 pu7Var = (pu7) su7Var.W.get(su7.B1(nu7Var.n3, fc7Var2));
                            if (pu7Var != null) {
                                b = pu7Var.b();
                            } else {
                                b = su7Var.V.b();
                            }
                            if (!b) {
                                hv7 hv7Var = nu7Var.r3;
                                su7 su7Var2 = hv7Var.a;
                                if (clickableSpan != null && su7Var2.getParentActivity() != null) {
                                    if (clickableSpan instanceof flc) {
                                        if (!hv7Var.c(fc7Var2, clickableSpan)) {
                                            hv7Var.f(jd4Var2, fc7Var2, arrayList, clickableSpan, true);
                                            return;
                                        }
                                        return;
                                    } else if (clickableSpan instanceof ls4) {
                                        ls4 ls4Var = (ls4) clickableSpan;
                                        hv7Var.j(jd4Var2, fc7Var2, arrayList, ls4Var, ls4Var.b);
                                        return;
                                    } else if (clickableSpan instanceof clc) {
                                        String url2 = ((clc) clickableSpan).getURL();
                                        if (url2 != null) {
                                            if (url2.startsWith("tel:")) {
                                                hv7Var.l(jd4Var2, clickableSpan, url2.substring(4));
                                                return;
                                            } else if (url2.startsWith("tonaddress:")) {
                                                hv7Var.m(jd4Var2, clickableSpan, url2.substring(11));
                                                return;
                                            } else if (url2.startsWith("card:")) {
                                                hv7Var.i(jd4Var2, clickableSpan, url2.substring(5));
                                                return;
                                            } else if (!url2.startsWith("/") && !url2.startsWith("video") && !url2.startsWith("audio")) {
                                                if (url2.startsWith("@")) {
                                                    String substring = url2.substring(1);
                                                    au1 d = hv7Var.d(jd4Var2, clickableSpan);
                                                    TLObject e2 = hv7Var.a().e2(substring);
                                                    tn1 tn1Var = new tn1(hv7Var, d, jd4Var2, substring, clickableSpan, (byte) 7);
                                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(su7Var2.getCurrentAccount());
                                                    TLMethod_account_checkUsername tLMethod_account_checkUsername = new TLMethod_account_checkUsername();
                                                    tLMethod_account_checkUsername.username = substring;
                                                    d.b = new ov2(connectionsManager, connectionsManager.sendRequest(tLMethod_account_checkUsername, new to0(hv7Var, e2, tn1Var, substring, connectionsManager, d, (byte) 4)), (byte) 2);
                                                    d.d();
                                                    return;
                                                }
                                                hv7Var.k(jd4Var2, fc7Var2, arrayList, clickableSpan, url2);
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        return;
                                    } else if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                        if (url.startsWith("tel:")) {
                                            hv7Var.l(jd4Var2, clickableSpan, url.substring(4));
                                            return;
                                        } else {
                                            hv7Var.k(jd4Var2, fc7Var2, arrayList, clickableSpan, url);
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
        jd4Var.setTextSize(1, hqa.T0);
        r1c.X(jd4Var, i3, k0cVar);
        jd4Var.setLinkTextColor(p0c.u0(i5, k0cVar));
        jd4Var.setIncludeFontPadding(false);
        jd4Var.setGravity(8388659);
        xw7.i(jd4Var);
        b6Var.addView(jd4Var);
        addView(b6Var);
        int i6 = p0c.h6;
        TextView textView4 = new TextView(context);
        z(textView4, 15, i6);
        this.x = textView4;
        textView4.setText(wi6.M0(2131744923, null));
        textView4.setSingleLine(true);
        addView(textView4);
        kd kdVar = new kd((byte) 20, context, this);
        this.M = kdVar;
        tc4 tc4Var = new tc4(context, (byte) 0);
        this.L = tc4Var;
        tc4Var.setHorizontalScrollBarEnabled(false);
        tc4Var.setLayoutDirection(0);
        tc4Var.addView(kdVar, new FrameLayout.LayoutParams(-2, -1));
        tc4Var.setVisibility(4);
        tc4Var.setOnScrollChangeListener(new aw(this, (byte) 1));
        addView(tc4Var);
        int i7 = 0;
        while (true) {
            wc4[] wc4VarArr = this.e;
            if (i7 >= wc4VarArr.length) {
                break;
            }
            wc4 wc4Var = new wc4(context);
            wc4VarArr[i7] = wc4Var;
            wc4Var.setRoundRadius(bm.M(8.0f));
            wc4Var.getImageReceiver().k1 = (byte) 1;
            addView(wc4Var);
            i7++;
        }
        while (true) {
            TextView[] textViewArr = this.f;
            if (i2 < textViewArr.length) {
                TextView uc4Var = new uc4(context);
                z(uc4Var, 12, p0c.A6);
                uc4Var.setTextColor(-1);
                uc4Var.setGravity(17);
                textViewArr[i2] = uc4Var;
                addView(uc4Var);
                i2++;
            } else {
                this.M0.setTextSize(bm.M(12.0f));
                this.M0.setTypeface(bm.o());
                this.M0.setColor(-1);
                a();
                return;
            }
        }
    }

    public static String E(fc7 fc7Var) {
        TLRPC.Document I0 = fc7Var.I0();
        if (fc7.V4(fc7Var.k) && I0 != null) {
            ArrayList<TLRPC.DocumentAttribute> arrayList = I0.attributes;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cd4.F(int, android.text.TextPaint, java.lang.CharSequence):java.lang.CharSequence");
    }

    public static SpannableStringBuilder G(CharSequence charSequence, TextPaint textPaint, float f, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("￼ ");
        gp2 gp2Var = new gp2(2131232422, 0);
        gp2Var.c(Math.round(textPaint.getTextSize() * 1.15f));
        gp2Var.s = f;
        if (i != 0) {
            gp2Var.y = i;
        }
        spannableStringBuilder.setSpan(gp2Var, 0, 1, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    public static float c(fc7 fc7Var) {
        int i;
        int i2;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TLRPC.Document I0 = fc7Var.I0();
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
            TLRPC.Photo s = s(fc7Var);
            TLRPC.PhotoSize photoSize = null;
            if (s != null) {
                arrayList = s.sizes;
            } else if (I0 != null) {
                arrayList = I0.thumbs;
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                photoSize = uf4.y(arrayList, bm.b1(false), false, null, false);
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
        return bm.M(hqa.T0 + 44);
    }

    public static int n() {
        if (wi6.a0) {
            return bm.M(14.0f);
        }
        return l();
    }

    public static boolean o(fc7 fc7Var) {
        if (fc7Var.I1 != null) {
            return true;
        }
        TLRPC.Photo s = s(fc7Var);
        if (s != null) {
            return !s.sizes.isEmpty();
        }
        TLRPC.Document I0 = fc7Var.I0();
        if (I0 != null && !I0.thumbs.isEmpty()) {
            return true;
        }
        return false;
    }

    public static TLRPC.Photo s(fc7 fc7Var) {
        TLRPC.Photo photo;
        TLRPC.WebPage webPage;
        TLRPC.Message message = fc7Var.k;
        if (message != null && message.rich_message != null) {
            return fc7.G1(message);
        }
        TLRPC.MessageMedia r1 = fc7.r1(message);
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
        return Math.max(11, hqa.T0 - 1);
    }

    public static float u(float f, float f2, float f3) {
        return Math.max(0.0f, Math.min(1.0f, (f - f2) / (f3 - f2)));
    }

    public static boolean y(defpackage.mf0 r13, defpackage.fc7 r14, int r15, boolean r16, java.lang.String r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cd4.y(mf0, fc7, int, boolean, java.lang.String, boolean):boolean");
    }

    public final float A(float f, float f2) {
        float f3 = this.m0;
        if (f3 >= 1.0f) {
            return f2;
        }
        return bm.V1(f, f2, f3);
    }

    public final void B() {
        fc7 fc7Var;
        float f;
        boolean z;
        yc4 yc4Var = this.Q;
        if (yc4Var != null && (fc7Var = this.R) != null) {
            nu7 nu7Var = (nu7) yc4Var;
            su7 su7Var = nu7Var.C3;
            pu7 pu7Var = (pu7) su7Var.W.get(su7.B1(nu7Var.n3, fc7Var));
            if (pu7Var == null) {
                pu7Var = su7Var.V;
            }
            float f2 = pu7Var.a;
            nu7 nu7Var2 = (nu7) this.Q;
            pu7 pu7Var2 = (pu7) nu7Var2.C3.X.get(su7.B1(nu7Var2.n3, this.R));
            if (pu7Var2 != null) {
                f = pu7Var2.a;
            } else {
                f = 0.0f;
            }
            float max = Math.max(0.0f, Math.min(1.0f, f2));
            float max2 = Math.max(0.0f, Math.min(1.0f, f));
            if (this.e0 != max || this.f0 != max2) {
                this.e0 = max;
                this.f0 = max2;
                if (max >= 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.W && z != this.P0) {
                    this.P0 = z;
                    int i = 0;
                    while (true) {
                        ArrayList arrayList = this.P;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        ArrayList arrayList2 = this.N;
                        if (i >= arrayList2.size()) {
                            break;
                        }
                        if (fc7.V4(((fc7) arrayList.get(i)).k)) {
                            ImageReceiver imageReceiver = ((mf0) arrayList2.get(i)).getImageReceiver();
                            imageReceiver.u0 = z;
                            if (z) {
                                imageReceiver.u0(false);
                            } else {
                                imageReceiver.v0();
                                q92.e((View) arrayList2.get(i));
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
        qc4 qc4Var = this.O0;
        bm.r(qc4Var);
        if (isAttachedToWindow() && this.W && this.P0) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                ArrayList arrayList = this.P;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ArrayList arrayList2 = this.N;
                if (i2 >= arrayList2.size()) {
                    break;
                }
                if (fc7.V4(((fc7) arrayList.get(i2)).k)) {
                    fn l = ((mf0) arrayList2.get(i2)).getImageReceiver().l();
                    if (l != null && (i = l.d[4]) > 0) {
                        ((uc4) this.O.get(i2)).d(bm.h0(Math.max(0, (i - l.o()) / 1000), false, false));
                    }
                    z = true;
                }
                i2++;
            }
            if (z) {
                bm.h3(qc4Var, 250L);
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
        a73 a73Var;
        if (this.R != null) {
            int i = this.F;
            String str = this.G;
            boolean z8 = this.H;
            v();
            if (i == this.F && TextUtils.equals(str, this.G) && z8 == this.H) {
                return;
            }
            boolean z9 = false;
            if (z8 != this.H) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z && isAttachedToWindow() && isLaidOut() && getHeight() > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            bd4 bd4Var = this.E;
            bd4 bd4Var2 = this.y;
            if (z3) {
                this.o0 = this.s0;
                this.p0 = this.t0;
                this.q0 = this.u0;
                this.r0 = this.v0;
                this.z0 = A(this.z0, this.y0);
                w();
                xc4[] xc4VarArr = this.C0;
                if (z2) {
                    xc4VarArr[0] = xc4.a(this.w);
                    xc4 a = xc4.a(this.J);
                    xc4VarArr[1] = a;
                    if (a != null) {
                        a.c = true;
                    }
                }
                xc4VarArr[2] = xc4.a(bd4Var2);
                xc4VarArr[3] = xc4.a(bd4Var);
            }
            if (bd4Var.getVisibility() == 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (bd4Var2.getVisibility() == 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z2) {
                d();
            }
            g();
            if (z3 && !z4 && bd4Var.getVisibility() == 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.x0 = z6;
            if (z3 && !z5 && bd4Var2.getVisibility() == 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            this.A0 = z7;
            if (!z3) {
                i();
                requestLayout();
                return;
            }
            ValueAnimator valueAnimator = this.n0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.m0 = 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.n0 = ofFloat;
            ofFloat.addUpdateListener(new a02(this, (byte) 28));
            this.n0.addListener(new zi2(this, (byte) 22));
            if (this.x0 || this.A0) {
                z9 = true;
            }
            ValueAnimator valueAnimator2 = this.n0;
            if (z9) {
                j = 380;
            } else {
                j = 320;
            }
            valueAnimator2.setDuration(j);
            ValueAnimator valueAnimator3 = this.n0;
            if (z9) {
                a73Var = a73.f;
            } else {
                a73Var = a73.h;
            }
            valueAnimator3.setInterpolator(a73Var);
            this.n0.start();
            requestLayout();
        }
    }

    public final void a() {
        int i = this.G0;
        int i2 = hqa.T0;
        if (i == i2) {
            return;
        }
        this.G0 = i2;
        float f = (((i2 * 2.0f) + 13.0f) / 3.0f) * 0.8666667f;
        this.n.setTextSize(1, o40.A(i2, 2.0f, 13.0f, 3.0f));
        this.r.setTextSize(1, f);
        TextView textView = this.s;
        textView.setTextSize(1, f);
        float f2 = f / 13.0f;
        Drawable drawable = this.I;
        drawable.setBounds(0, 0, Math.round(drawable.getIntrinsicWidth() * f2), Math.round(drawable.getIntrinsicHeight() * f2));
        textView.setCompoundDrawables(drawable, null, null, null);
        this.w.setTextSize(1, t());
        this.K.setTextSize(1, hqa.T0);
        this.x.setTextSize(1, t());
        this.y.setTextSize(1, f);
        this.E.setTextSize(1, hqa.T0 - 1);
    }

    public final void b(boolean z) {
        int M = bm.M(8.0f);
        wc4[] wc4VarArr = this.e;
        if (!z) {
            wc4VarArr[0].getImageReceiver().p0(M, 0, 0, M);
            wc4VarArr[1].getImageReceiver().p0(0, M, 0, 0);
            wc4VarArr[2].getImageReceiver().p0(0, 0, M, 0);
            return;
        }
        for (wc4 wc4Var : wc4VarArr) {
            wc4Var.setRoundRadius(M);
        }
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cd4.d():void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float M;
        float f4 = this.K0;
        if (f4 == 0.0f) {
            super.dispatchDraw(canvas);
            k(canvas);
            j(canvas);
            return;
        }
        boolean z = wi6.a0;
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
        int i = p0c.xi;
        k0c k0cVar = this.b;
        int u0 = p0c.u0(i, k0cVar);
        Paint paint = this.L0;
        paint.setColor(u0);
        float f6 = height;
        canvas.drawRect(f2, 0.0f, f, f6, paint);
        if (this.N0 == null) {
            Drawable mutate = getContext().getDrawable(2131232464).mutate();
            this.N0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        String M0 = wi6.M0(2131747905, null);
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
        float V1 = bm.V1(0.6f, 1.0f, min);
        if (min >= 1.0f) {
            f7 = 1.1f;
        }
        float f9 = V1 * f7;
        int M2 = bm.M(24.0f);
        canvas.save();
        canvas.scale(f9, f9, M, f8 - bm.M(8.0f));
        float f10 = M2 / f3;
        this.N0.setBounds((int) (M - f10), (int) ((f8 - bm.M(8.0f)) - f10), (int) (M + f10), (int) ((f8 - bm.M(8.0f)) + f10));
        int i2 = (int) (min * 255.0f);
        this.N0.setAlpha(i2);
        this.N0.draw(canvas);
        canvas.restore();
        TextPaint textPaint = this.M0;
        textPaint.setAlpha(i2);
        canvas.drawText(M0, M - (textPaint.measureText(M0) / f3), f8 + bm.M(18.0f), textPaint);
        canvas.restore();
        canvas.save();
        if (z) {
            f4 = -f4;
        }
        canvas.translate(f4, 0.0f);
        paint.setColor(p0c.u0(p0c.X5, k0cVar));
        canvas.drawRect(0.0f, 0.0f, width, f6, paint);
        super.dispatchDraw(canvas);
        k(canvas);
        j(canvas);
        canvas.restore();
    }

    @Override
    public final void e(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final void f(Canvas canvas, float f) {
        this.Q0 = true;
        draw(canvas);
        this.Q0 = false;
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cd4.g():void");
    }

    @Override
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public ArrayList<fc7> getMedia() {
        return this.P;
    }

    public fc7 getMessage() {
        return this.R;
    }

    public int getMorphHeight() {
        return Math.round(bm.Y1(this.e0, this.h0, this.i0));
    }

    public float getProgress() {
        return this.e0;
    }

    public float getShowMoreBottom() {
        TextView textView = this.x;
        return (textView.getScaleY() * textView.getMeasuredHeight()) + textView.getY();
    }

    public final boolean h(fc7 fc7Var) {
        if (fc7.V4(fc7Var.k) && !fc7Var.q4()) {
            boolean z = hqa.a;
            if (nf6.e(1024) && !fc7Var.H3() && !fc7Var.y2()) {
                if (!fc7Var.z0 && !fc7Var.y0) {
                    if (fc7Var.B() && ot3.q(this.a).d(fc7Var)) {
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
        ValueAnimator valueAnimator = this.n0;
        if (valueAnimator != null) {
            this.n0 = null;
            valueAnimator.cancel();
        }
        this.m0 = 1.0f;
        this.x0 = false;
        this.A0 = false;
        w();
    }

    public final void j(Canvas canvas) {
        if (this.c0 && !this.Q0) {
            float Y1 = bm.Y1(this.e0, bm.M(14.0f), l());
            if (wi6.a0) {
                canvas.drawLine(0.0f, getHeight() - 1, getWidth() - Y1, getHeight() - 1, p0c.h0);
            } else {
                canvas.drawLine(Y1, getHeight() - 1, getWidth(), getHeight() - 1, p0c.h0);
            }
        }
    }

    public final void k(Canvas canvas) {
        xc4[] xc4VarArr;
        if (this.m0 < 1.0f) {
            for (xc4 xc4Var : this.C0) {
                if (xc4Var != null) {
                    Paint paint = xc4Var.d;
                    Bitmap bitmap = xc4Var.b;
                    View view = xc4Var.a;
                    if (xc4Var.e > 0.0f && !bitmap.isRecycled()) {
                        canvas.save();
                        canvas.translate(view.getLeft(), view.getTop());
                        canvas.concat(view.getMatrix());
                        paint.setAlpha((int) (Math.min(1.0f, xc4Var.e) * 255.0f));
                        if (xc4Var.c) {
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
        float f = this.m0;
        if (f >= 1.0f || this.C0[i] == null) {
            return 1.0f;
        }
        return f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        D(false);
        if (this.W) {
            C();
        }
        this.d.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i();
        bm.r(this.O0);
        this.d.b();
    }

    @Override
    public final void onLayout(boolean r23, int r24, int r25, int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cd4.onLayout(boolean, int, int, int, int):void");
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
        float f = this.e0;
        if (this.U) {
            int M10 = bm.M(40.0f);
            if (this.b0 == 2) {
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
        TextView textView = this.r;
        int ceil = (int) Math.ceil(vu8.e(textView, textView.getPaint()));
        TextView textView2 = this.s;
        textView2.measure(0, 0);
        textView.measure(0, 0);
        if (textView2.getVisibility() == 8) {
            M2 = 0;
        } else {
            M2 = bm.M(10.0f) + textView2.getMeasuredWidth();
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(bm.M(140.0f), Integer.MIN_VALUE);
        bd4 bd4Var = this.y;
        bd4Var.measure(makeMeasureSpec, 0);
        float f2 = this.r0;
        if (bd4Var.getVisibility() == 8) {
            M3 = 0.0f;
        } else {
            M3 = bm.M(6.0f) + bd4Var.getMeasuredWidth();
        }
        this.v0 = A(f2, M3);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (bm.Y1(f, j47.x(Math.round(((((hqa.T0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f) + 12, i9, ceil) - Math.round(this.v0), ((l - ceil) - M2) - bm.M(8.0f)) / bm.V1(0.8666667f, 1.0f, this.e0))), Integer.MIN_VALUE);
        TextView textView3 = this.n;
        textView3.measure(makeMeasureSpec2, 0);
        this.j0 = bm.M(5.0f) + bm.M(10.0f) + Math.max(bm.M(Math.round(((((hqa.T0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f)), Math.max(textView.getMeasuredHeight(), Math.round(textView3.getMeasuredHeight() * 0.8666667f)));
        this.k0 = bm.M(4.0f) + bm.M(12.0f) + Math.max(bm.M(20.0f), Math.max(textView3.getMeasuredHeight(), Math.max(textView.getMeasuredHeight(), textView2.getMeasuredHeight())));
        int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(l, Integer.MIN_VALUE);
        bd4 bd4Var2 = this.E;
        bd4Var2.measure(makeMeasureSpec3, 0);
        if (bd4Var2.getVisibility() == 8) {
            M4 = 0.0f;
        } else {
            M4 = bm.M(6.0f) + bd4Var2.getMeasuredHeight();
        }
        this.w0 = M4;
        float A = A(this.q0, M4);
        this.u0 = A;
        int i10 = this.k0;
        this.l0 = i10;
        this.k0 = Math.round(A) + i10;
        int i11 = 1073741824;
        this.w.measure(View.MeasureSpec.makeMeasureSpec(i9, 1073741824), 0);
        this.s0 = A(this.o0, anVar.getMeasuredHeight());
        int E = vu8.E(2.0f, bm.M(72.0f), 2);
        int M11 = bm.M(11.0f) + Math.round(this.s0) + this.j0;
        if (this.U) {
            i3 = bm.M(94.0f);
        } else {
            i3 = 0;
        }
        this.h0 = Math.max(M11, i3);
        int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(l, 1073741824);
        jd4 jd4Var = this.K;
        jd4Var.measure(makeMeasureSpec4, 0);
        if (this.V) {
            i4 = jd4Var.getMeasuredHeight();
        } else {
            i4 = 0;
        }
        this.D0 = i4;
        Layout layout = jd4Var.getLayout();
        if (layout != null && layout.getLineCount() > 10) {
            i5 = layout.getLineBottom(9);
        } else {
            i5 = this.D0;
        }
        this.E0 = i5;
        if (i5 < this.D0) {
            z = true;
        } else {
            z = false;
        }
        float A2 = A(this.p0, Math.round(bm.Y1(this.f0, i5, i6)));
        this.t0 = A2;
        int round = Math.round(A2);
        this.J.measure(View.MeasureSpec.makeMeasureSpec(l, 1073741824), View.MeasureSpec.makeMeasureSpec(round, 1073741824));
        TextView textView4 = this.x;
        textView4.measure(0, 0);
        int M12 = bm.M(4.0f) + Math.max(bm.M(20.0f), textView4.getMeasuredHeight());
        if (z) {
            i7 = Math.round((1.0f - this.f0) * M12);
        } else {
            i7 = 0;
        }
        ArrayList arrayList = this.P;
        int size2 = arrayList.size();
        if (this.H0.length != size2) {
            this.H0 = new int[size2];
            this.I0 = new int[size2];
        }
        if (size2 == 0) {
            this.F0 = 0;
        } else if (size2 == 1) {
            float c = c((fc7) arrayList.get(0));
            float f3 = l;
            float min = Math.min(f3 / c, Math.min(bm.M(420.0f), 1.25f * f3));
            this.I0[0] = (int) Math.min(f3, c * min);
            this.F0 = (int) Math.max(min, bm.M(120.0f));
        } else {
            float f4 = l;
            this.F0 = (int) Math.min(bm.M(220.0f), 0.75f * f4);
            int i12 = 0;
            int i13 = 0;
            while (i12 < size2) {
                float c2 = c((fc7) arrayList.get(i12));
                this.H0[i12] = i13;
                int[] iArr2 = this.I0;
                float f5 = this.F0;
                iArr2[i12] = (int) Math.min(f4, Math.max(f5 * 0.5f, Math.min(f5 * 1.6f, f5 * c2)));
                i13 = nu9.w(4.0f, this.I0[i12], i13);
                i12++;
                i11 = 1073741824;
            }
        }
        int i14 = i11;
        this.L.measure(View.MeasureSpec.makeMeasureSpec(size, i14), View.MeasureSpec.makeMeasureSpec(this.F0, i14));
        int i15 = this.k0;
        boolean z2 = this.V;
        if (z2) {
            i8 = round + i7;
        } else {
            i8 = 0;
        }
        int i16 = i8 + i15;
        if (this.F0 > 0) {
            int i17 = round + i7;
            if (z2) {
                i15 += i17;
                M8 = bm.M(8.0f);
            } else {
                M8 = bm.M(4.0f);
            }
            i16 = M8 + i15 + this.F0;
        }
        this.i0 = j47.e(12.0f, i16, bm.M(hqa.T0 + 44));
        int M13 = bm.M(hqa.T0 + 20);
        this.c.measure(View.MeasureSpec.makeMeasureSpec(M13, 1073741824), View.MeasureSpec.makeMeasureSpec(M13, 1073741824));
        int i18 = 0;
        while (true) {
            wc4[] wc4VarArr = this.e;
            if (i18 >= wc4VarArr.length) {
                break;
            }
            int i19 = this.b0;
            if (i19 >= 3) {
                M6 = E;
            } else if (i19 == 2) {
                M6 = bm.M(48.0f);
            } else {
                M6 = bm.M(72.0f);
            }
            if (this.b0 >= 3 && i18 > 0) {
                M7 = E;
            } else {
                M7 = bm.M(72.0f);
            }
            if (i18 < this.b0) {
                if (i18 < this.I0.length && f > 0.0f) {
                    M6 = Math.round(bm.Y1(f, M6, iArr[i18]));
                    M7 = Math.round(bm.Y1(f, M7, this.F0));
                }
            }
            wc4VarArr[i18].measure(View.MeasureSpec.makeMeasureSpec(M6, 1073741824), View.MeasureSpec.makeMeasureSpec(M7, 1073741824));
            i18++;
        }
        for (TextView textView5 : this.f) {
            if (this.b0 == 2) {
                M5 = bm.M(40.0f);
            } else {
                M5 = bm.M(64.0f);
            }
            textView5.measure(View.MeasureSpec.makeMeasureSpec(M5, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(16.0f), 1073741824));
        }
        setMeasuredDimension(size, Math.round(bm.Y1(f, this.h0, this.i0)));
    }

    public final boolean p(int i) {
        if (this.e0 >= 1.0f) {
            ArrayList arrayList = this.N;
            if (i < arrayList.size() && ((mf0) arrayList.get(i)).getImageReceiver().B()) {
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
        if (!this.W) {
            ArrayList arrayList = this.P;
            if (!arrayList.isEmpty()) {
                ?? r2 = 1;
                this.W = true;
                if (this.J0.length != arrayList.size()) {
                    this.J0 = new String[arrayList.size()];
                }
                boolean z3 = false;
                int i = 0;
                while (i < arrayList.size()) {
                    String[] strArr = this.J0;
                    Point point = bm.q;
                    strArr[i] = ((int) (Math.min(point.x, point.y) / bm.p)) + "_" + ((int) (min * 1.34f));
                    fc7 fc7Var = (fc7) arrayList.get(i);
                    boolean h = h(fc7Var);
                    ArrayList arrayList2 = this.N;
                    if (h) {
                        mf0 mf0Var = (mf0) arrayList2.get(i);
                        String str = this.J0[i];
                        if (this.e0 >= 1.0f) {
                            z2 = r2;
                        } else {
                            z2 = z3;
                        }
                        TLRPC.Document I0 = fc7Var.I0();
                        gu5 gu5Var = null;
                        TLRPC.PhotoSize y = uf4.y(I0.thumbs, bm.b1(z3), z3, null, r2);
                        TLRPC.PhotoSize y2 = uf4.y(I0.thumbs, 40, z3, null, z3);
                        ImageReceiver imageReceiver = mf0Var.getImageReceiver();
                        imageReceiver.x0 = r2;
                        imageReceiver.u0 = z2;
                        imageReceiver.L(r2);
                        gu5 b = gu5.b(I0);
                        gu5 c = gu5.c(y, I0);
                        if (y2 != null && y2 != y) {
                            gu5Var = gu5.c(y2, I0);
                        }
                        imageReceiver.W(b, "g", c, str, gu5Var, ho4.o(str, "_b"), fc7Var.I1, I0.size, null, fc7Var, 0);
                        if (z2) {
                            imageReceiver.u0(false);
                        }
                    } else {
                        y((mf0) arrayList2.get(i), fc7Var, bm.b1(z3), false, this.J0[i], false);
                    }
                    i++;
                    r2 = 1;
                    z3 = false;
                }
                for (int i2 = 0; i2 < this.b0 && i2 < arrayList.size(); i2++) {
                    y(this.e[i2], (fc7) arrayList.get(i2), bm.b1(false), false, this.J0[i2], true);
                }
                if (this.e0 >= 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                this.P0 = z;
                C();
            }
        }
    }

    public final void r(View view, float f, float f2, float f3) {
        float f4;
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (wi6.a0) {
            f4 = measuredWidth;
        } else {
            f4 = 0.0f;
        }
        view.setPivotX(f4);
        view.setPivotY(0.0f);
        view.setScaleX(f3);
        view.setScaleY(f3);
        if (wi6.a0) {
            f = (getMeasuredWidth() - f) - measuredWidth;
        }
        int floor = (int) Math.floor(f);
        int floor2 = (int) Math.floor(f2);
        view.layout(floor, floor2, measuredWidth + floor, measuredHeight + floor2);
        view.setTranslationX(f - floor);
        view.setTranslationY(f2 - floor2);
    }

    public void setHost(yc4 yc4Var) {
        this.Q = yc4Var;
    }

    public void setMessage(fc7 fc7Var) {
        x(fc7Var, null);
    }

    @Override
    public void setScrimHidden(boolean z) {
        if (this.R0 != z) {
            this.R0 = z;
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
    }

    public final void v() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cd4.v():void");
    }

    public final void w() {
        int i = 0;
        while (true) {
            xc4[] xc4VarArr = this.C0;
            if (i < xc4VarArr.length) {
                xc4 xc4Var = xc4VarArr[i];
                if (xc4Var != null) {
                    xc4Var.b.recycle();
                }
                xc4VarArr[i] = null;
                i++;
            } else {
                return;
            }
        }
    }

    public final void x(fc7 fc7Var, ArrayList arrayList) {
        TLObject Z1;
        String str;
        int i;
        fk7 fk7Var;
        int u0;
        CharSequence charSequence;
        String P;
        TextView textView;
        String str2;
        int i2;
        TextView[] textViewArr;
        wc4[] wc4VarArr;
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
        fc7 fc7Var2;
        int i5;
        int i6;
        int i7;
        boolean z6;
        ArrayList arrayList4 = arrayList;
        a();
        this.R = fc7Var;
        TLRPC.Message message = fc7Var.k;
        long E0 = fc7.E0(message);
        int i8 = (E0 > 0L ? 1 : (E0 == 0L ? 0 : -1));
        int i9 = this.a;
        if (i8 < 0) {
            Z1 = pk7.u1(i9).M0(Long.valueOf(-E0));
        } else {
            Z1 = pk7.u1(i9).Z1(Long.valueOf(E0));
        }
        ad0 ad0Var = new ad0((k0c) null);
        if (Z1 instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) Z1;
            ad0Var.p(chat);
            str = chat.title;
            i = bf2.F(chat);
        } else if (Z1 instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) Z1;
            ad0Var.q(user);
            str = moc.r(user);
            i = moc.f(user);
        } else {
            str = "";
            i = 0;
        }
        k0c k0cVar = this.b;
        if (i < 7) {
            u0 = p0c.u0(p0c.l8[i], k0cVar);
        } else {
            gk7 gk7Var = pk7.u1(i9).H3;
            if (gk7Var != null) {
                fk7Var = gk7Var.d(i);
            } else {
                fk7Var = null;
            }
            if (fk7Var != null) {
                u0 = fk7Var.e(0, k0cVar);
            } else {
                u0 = p0c.u0(p0c.l8[0], k0cVar);
            }
        }
        this.d0 = u0;
        this.c.g(Z1, ad0Var);
        long c = qi3.c(Z1);
        int i10 = (c > 0L ? 1 : (c == 0L ? 0 : -1));
        TextView textView2 = this.n;
        om omVar = this.d;
        if (i10 != 0) {
            omVar.j(c, false);
            omVar.k(Integer.valueOf(p0c.u0(p0c.t9, k0cVar)));
            textView2.setCompoundDrawables(omVar, null, null, null);
        } else {
            omVar.g(null, false);
            textView2.setCompoundDrawables(null, null, null, null);
        }
        ArrayList arrayList5 = fc7Var.b2;
        if (arrayList5 == null || arrayList5.isEmpty() || (charSequence = bm.z1(str, arrayList5, k0cVar)) == null) {
            charSequence = str;
        }
        textView2.setText(sy3.m(charSequence, textView2.getPaint().getFontMetricsInt(), false, null, 0));
        long j = message.date;
        long currentTimeMillis = (System.currentTimeMillis() / 1000) - j;
        if (currentTimeMillis >= 3600 && currentTimeMillis < 86400) {
            P = wi6.G((int) (currentTimeMillis / 3600), "ShortHoursAgo", new Object[0]);
        } else {
            P = wi6.P(j);
        }
        this.r.setText(P);
        int i11 = message.views;
        if (i11 > 0) {
            str2 = wi6.S(null, i11);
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
        this.T = arrayList4;
        boolean z7 = true;
        if (arrayList4 == null || arrayList4.size() <= 1) {
            arrayList4 = new ArrayList(1);
            arrayList4.add(fc7Var);
        }
        this.S = arrayList4;
        ArrayList arrayList6 = this.P;
        arrayList6.clear();
        int size = arrayList4.size();
        int i12 = 0;
        while (i12 < size) {
            Object obj = arrayList4.get(i12);
            i12++;
            fc7 fc7Var3 = (fc7) obj;
            if (o(fc7Var3)) {
                arrayList6.add(fc7Var3);
            }
        }
        i();
        v();
        d();
        g();
        this.b0 = 0;
        int i13 = 0;
        while (true) {
            textViewArr = this.f;
            if (i13 >= textViewArr.length) {
                break;
            }
            uc4 uc4Var = (uc4) textViewArr[i13];
            uc4Var.c(false, false);
            uc4Var.a = null;
            this.h[i13] = false;
            i13++;
        }
        int i14 = 0;
        while (true) {
            int size2 = arrayList4.size();
            wc4VarArr = this.e;
            if (i14 >= size2 || (i7 = this.b0) >= wc4VarArr.length) {
                break;
            }
            wc4 wc4Var = wc4VarArr[i7];
            wc4Var.setImageDrawable(null);
            if (y(wc4Var, (fc7) arrayList4.get(i14), bm.M(72.0f), true, "72_72", false)) {
                textViewArr[this.b0].setText(E((fc7) arrayList4.get(i14)));
                if (fc7.V4(((fc7) arrayList4.get(i14)).k) && !h((fc7) arrayList4.get(i14))) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (wc4Var.H != z6) {
                    wc4Var.H = z6;
                    wc4Var.invalidate();
                }
                this.b0++;
            }
            i14++;
        }
        if (this.b0 > 0) {
            z = true;
        } else {
            z = false;
        }
        this.U = z;
        for (int i15 = 0; i15 < wc4VarArr.length; i15++) {
            wc4 wc4Var2 = wc4VarArr[i15];
            if (i15 < this.b0) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            wc4Var2.setVisibility(i6);
            if (i15 >= this.b0) {
                wc4VarArr[i15].setImageDrawable(null);
            }
        }
        if (this.b0 < 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a0 = z2;
        b(z2);
        for (int i16 = 0; i16 < textViewArr.length; i16++) {
            TextView textView4 = textViewArr[i16];
            if (i16 < this.b0 && !TextUtils.isEmpty(textView4.getText())) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            textView4.setVisibility(i5);
        }
        this.W = false;
        this.L.scrollTo(0, 0);
        while (true) {
            arrayList2 = this.N;
            int size3 = arrayList2.size();
            int size4 = arrayList6.size();
            arrayList3 = this.O;
            if (size3 >= size4) {
                break;
            }
            wc4 wc4Var3 = new wc4(getContext());
            wc4Var3.setRoundRadius(bm.M(10.0f));
            wc4Var3.getImageReceiver().k1 = (byte) 2;
            wc4Var3.getImageReceiver().h1 = new rc4(this);
            wc4Var3.setTag(Integer.valueOf(arrayList2.size()));
            arrayList2.add(wc4Var3);
            kd kdVar = this.M;
            kdVar.addView(wc4Var3);
            uc4 uc4Var2 = new uc4(getContext());
            z(uc4Var2, 12, p0c.A6);
            uc4Var2.setTextColor(-1);
            uc4Var2.setGravity(17);
            uc4Var2.setTag(Integer.valueOf(arrayList3.size()));
            arrayList3.add(uc4Var2);
            kdVar.addView(uc4Var2);
        }
        int i17 = 0;
        while (i17 < arrayList2.size()) {
            mf0 mf0Var = (mf0) arrayList2.get(i17);
            TextView textView5 = (TextView) arrayList3.get(i17);
            mf0Var.setImageDrawable(null);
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
            mf0Var.setVisibility(i3);
            if (z3) {
                str3 = E((fc7) arrayList6.get(i17));
            } else {
                str3 = null;
            }
            uc4 uc4Var3 = (uc4) textView5;
            uc4Var3.c(false, false);
            uc4Var3.a = null;
            textView5.setText(str3);
            if (TextUtils.isEmpty(str3)) {
                i4 = 8;
            } else {
                i4 = 0;
            }
            textView5.setVisibility(i4);
            if (z3 && h((fc7) arrayList6.get(i17))) {
                z4 = true;
            } else {
                z4 = false;
            }
            wc4 wc4Var4 = (wc4) mf0Var;
            if (z3 && fc7.V4(((fc7) arrayList6.get(i17)).k) && !z4) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (wc4Var4.H != z5) {
                wc4Var4.H = z5;
                wc4Var4.invalidate();
            }
            if (z4) {
                fc7Var2 = (fc7) arrayList6.get(i17);
            } else {
                fc7Var2 = null;
            }
            wc4Var4.I = i9;
            if (wc4Var4.J != fc7Var2) {
                wc4Var4.J = fc7Var2;
                if (fc7Var2 == null) {
                    q92.e(wc4Var4);
                }
            }
            i17++;
            z7 = true;
        }
        bm.r(this.O0);
        setContentDescription(str + ", " + ((Object) textView.getText()) + ", " + ((Object) this.w.getText()));
        yc4 yc4Var = this.Q;
        if (yc4Var != null) {
            nu7 nu7Var = (nu7) yc4Var;
            su7 su7Var = nu7Var.C3;
            pu7 pu7Var = (pu7) su7Var.W.get(su7.B1(nu7Var.n3, fc7Var));
            if (pu7Var == null) {
                pu7Var = su7Var.V;
            }
            this.e0 = Math.max(0.0f, Math.min(1.0f, pu7Var.a));
            nu7 nu7Var2 = (nu7) this.Q;
            pu7 pu7Var2 = (pu7) nu7Var2.C3.X.get(su7.B1(nu7Var2.n3, fc7Var));
            if (pu7Var2 != null) {
                f = pu7Var2.a;
            } else {
                f = 0.0f;
            }
            this.f0 = Math.max(0.0f, Math.min(1.0f, f));
        }
        if (this.e0 > 0.0f) {
            q();
        }
        requestLayout();
    }

    public final void z(TextView textView, int i, int i2) {
        textView.setTextSize(1, i);
        r1c.X(textView, i2, this.b);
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
