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
public final class oc4 extends FrameLayout implements tz5 {
    public static final int R0 = 0;
    public final Rect A0;
    public final jc4[] B0;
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
    public final vc4 J;
    public float J0;
    public final fc4 K;
    public final Paint K0;
    public final jd L;
    public final TextPaint L0;
    public final ArrayList M;
    public Drawable M0;
    public final ArrayList N;
    public final cc4 N0;
    public final ArrayList O;
    public boolean O0;
    public kc4 P;
    public boolean P0;
    public ca7 Q;
    public boolean Q0;
    public ArrayList R;
    public ArrayList S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final int a;
    public int a0;
    public final ewb b;
    public boolean b0;
    public final lf0 c;
    public int c0;
    public final ic4[] d;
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
    public final zm s;
    public float s0;
    public float t0;
    public float u0;
    public float v0;
    public final TextView w;
    public boolean w0;
    public final nc4 x;
    public float x0;
    public final nc4 y;
    public float y0;
    public boolean z0;

    public oc4(int i, ewb ewbVar, Context context) {
        super(context);
        this.d = new ic4[3];
        this.e = new TextView[3];
        this.f = new boolean[3];
        this.M = new ArrayList();
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.f0 = 1.0f;
        this.l0 = 1.0f;
        this.A0 = new Rect();
        this.B0 = new jc4[4];
        int i2 = 0;
        this.G0 = new int[0];
        this.H0 = new int[0];
        this.I0 = new String[0];
        this.K0 = new Paint(1);
        this.L0 = new TextPaint(1);
        this.N0 = new cc4(this, (byte) 0);
        this.a = i;
        this.b = ewbVar;
        setWillNotDraw(false);
        lf0 lf0Var = new lf0(context);
        this.c = lf0Var;
        lf0Var.setRoundRadius(am.M(8.0f));
        addView(lf0Var);
        int i3 = jwb.G6;
        TextView textView = new TextView(context);
        z(textView, 15, i3);
        this.h = textView;
        ru7.i(textView);
        textView.setTypeface(am.o());
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView);
        int i4 = jwb.q9;
        TextView textView2 = new TextView(context);
        z(textView2, 13, i4);
        this.n = textView2;
        textView2.setSingleLine(true);
        addView(textView2);
        TextView textView3 = new TextView(context);
        z(textView3, 13, i4);
        this.r = textView3;
        textView3.setSingleLine(true);
        textView3.setCompoundDrawablePadding(am.M(3.0f));
        Drawable mutate = context.getDrawable(2131232434).mutate();
        this.H = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(jwb.w0(i4, ewbVar), PorterDuff.Mode.SRC_IN));
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        textView3.setCompoundDrawables(mutate, null, null, null);
        addView(textView3);
        nc4 nc4Var = new nc4(i4, ewbVar, context);
        this.x = nc4Var;
        nc4Var.setSingleLine(true);
        nc4Var.setEllipsize(truncateAt);
        addView(nc4Var);
        nc4 nc4Var2 = new nc4(jwb.y6, ewbVar, context);
        this.y = nc4Var2;
        nc4Var2.setMaxLines(2);
        nc4Var2.setEllipsize(truncateAt);
        int i5 = jwb.J6;
        nc4Var2.setLinkTextColor(jwb.w0(i5, ewbVar));
        addView(nc4Var2);
        zm zmVar = new zm(context);
        zmVar.setCacheType(26);
        z(zmVar, 15, jwb.g9);
        this.s = zmVar;
        ru7.i(zmVar);
        zmVar.setMaxLines(3);
        zmVar.setEllipsize(truncateAt);
        zmVar.setGravity(8388659);
        addView(zmVar);
        b6 b6Var = new b6(context, (byte) 13);
        this.I = b6Var;
        final vc4 vc4Var = new vc4(context, ewbVar);
        this.J = vc4Var;
        vc4Var.setMonoCopier(new dc4(this));
        vc4Var.setOnLinkPressListener(new gc6(this) {
            public final oc4 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                ca7 ca7Var;
                boolean b;
                String url;
                byte b2 = r3;
                oc4 oc4Var = this.b;
                switch (b2) {
                    case 0:
                        kc4 kc4Var = oc4Var.P;
                        if (kc4Var != null && (ca7Var = oc4Var.Q) != null) {
                            if (!((hs7) kc4Var).X1(ca7Var, clickableSpan)) {
                                ((hs7) oc4Var.P).s3.f(vc4Var, oc4Var.Q, oc4Var.R, clickableSpan, false);
                                return;
                            }
                            return;
                        }
                        clickableSpan.onClick(oc4Var.J);
                        return;
                    default:
                        if (oc4Var.P != null && oc4Var.Q != null) {
                            vc4 vc4Var2 = vc4Var;
                            vc4Var2.performHapticFeedback(0);
                            kc4 kc4Var2 = oc4Var.P;
                            ca7 ca7Var2 = oc4Var.Q;
                            ArrayList arrayList = oc4Var.R;
                            hs7 hs7Var = (hs7) kc4Var2;
                            ms7 ms7Var = hs7Var.F3;
                            js7 js7Var = (js7) ms7Var.W.get(ms7.E1(hs7Var.o3, ca7Var2));
                            if (js7Var != null) {
                                b = js7Var.b();
                            } else {
                                b = ms7Var.V.b();
                            }
                            if (!b) {
                                bt7 bt7Var = hs7Var.s3;
                                ms7 ms7Var2 = bt7Var.a;
                                if (clickableSpan != null && ms7Var2.getParentActivity() != null) {
                                    if (clickableSpan instanceof ngc) {
                                        if (!bt7Var.c(ca7Var2, clickableSpan)) {
                                            bt7Var.f(vc4Var2, ca7Var2, arrayList, clickableSpan, true);
                                            return;
                                        }
                                        return;
                                    } else if (clickableSpan instanceof vr4) {
                                        vr4 vr4Var = (vr4) clickableSpan;
                                        bt7Var.j(vc4Var2, ca7Var2, arrayList, vr4Var, vr4Var.b);
                                        return;
                                    } else if (clickableSpan instanceof kgc) {
                                        String url2 = ((kgc) clickableSpan).getURL();
                                        if (url2 != null) {
                                            if (url2.startsWith("tel:")) {
                                                bt7Var.l(vc4Var2, clickableSpan, url2.substring(4));
                                                return;
                                            } else if (url2.startsWith("tonaddress:")) {
                                                bt7Var.m(vc4Var2, clickableSpan, url2.substring(11));
                                                return;
                                            } else if (url2.startsWith("card:")) {
                                                bt7Var.i(vc4Var2, clickableSpan, url2.substring(5));
                                                return;
                                            } else if (!url2.startsWith("/") && !url2.startsWith("video") && !url2.startsWith("audio")) {
                                                if (url2.startsWith("@")) {
                                                    String substring = url2.substring(1);
                                                    iu1 d = bt7Var.d(vc4Var2, clickableSpan);
                                                    TLObject c2 = bt7Var.a().c2(substring);
                                                    yn1 yn1Var = new yn1(bt7Var, d, vc4Var2, substring, clickableSpan, (byte) 7);
                                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ms7Var2.getCurrentAccount());
                                                    TL_account.checkUsername checkusername = new TL_account.checkUsername();
                                                    checkusername.username = substring;
                                                    d.b = new ev2(connectionsManager, connectionsManager.sendRequest(checkusername, new vo0(bt7Var, c2, yn1Var, substring, connectionsManager, d, (byte) 3)), (byte) 2);
                                                    d.d();
                                                    return;
                                                }
                                                bt7Var.k(vc4Var2, ca7Var2, arrayList, clickableSpan, url2);
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        return;
                                    } else if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                        if (url.startsWith("tel:")) {
                                            bt7Var.l(vc4Var2, clickableSpan, url.substring(4));
                                            return;
                                        } else {
                                            bt7Var.k(vc4Var2, ca7Var2, arrayList, clickableSpan, url);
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
        vc4Var.setOnLinkLongPressListener(new gc6(this) {
            public final oc4 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                ca7 ca7Var;
                boolean b;
                String url;
                byte b2 = r3;
                oc4 oc4Var = this.b;
                switch (b2) {
                    case 0:
                        kc4 kc4Var = oc4Var.P;
                        if (kc4Var != null && (ca7Var = oc4Var.Q) != null) {
                            if (!((hs7) kc4Var).X1(ca7Var, clickableSpan)) {
                                ((hs7) oc4Var.P).s3.f(vc4Var, oc4Var.Q, oc4Var.R, clickableSpan, false);
                                return;
                            }
                            return;
                        }
                        clickableSpan.onClick(oc4Var.J);
                        return;
                    default:
                        if (oc4Var.P != null && oc4Var.Q != null) {
                            vc4 vc4Var2 = vc4Var;
                            vc4Var2.performHapticFeedback(0);
                            kc4 kc4Var2 = oc4Var.P;
                            ca7 ca7Var2 = oc4Var.Q;
                            ArrayList arrayList = oc4Var.R;
                            hs7 hs7Var = (hs7) kc4Var2;
                            ms7 ms7Var = hs7Var.F3;
                            js7 js7Var = (js7) ms7Var.W.get(ms7.E1(hs7Var.o3, ca7Var2));
                            if (js7Var != null) {
                                b = js7Var.b();
                            } else {
                                b = ms7Var.V.b();
                            }
                            if (!b) {
                                bt7 bt7Var = hs7Var.s3;
                                ms7 ms7Var2 = bt7Var.a;
                                if (clickableSpan != null && ms7Var2.getParentActivity() != null) {
                                    if (clickableSpan instanceof ngc) {
                                        if (!bt7Var.c(ca7Var2, clickableSpan)) {
                                            bt7Var.f(vc4Var2, ca7Var2, arrayList, clickableSpan, true);
                                            return;
                                        }
                                        return;
                                    } else if (clickableSpan instanceof vr4) {
                                        vr4 vr4Var = (vr4) clickableSpan;
                                        bt7Var.j(vc4Var2, ca7Var2, arrayList, vr4Var, vr4Var.b);
                                        return;
                                    } else if (clickableSpan instanceof kgc) {
                                        String url2 = ((kgc) clickableSpan).getURL();
                                        if (url2 != null) {
                                            if (url2.startsWith("tel:")) {
                                                bt7Var.l(vc4Var2, clickableSpan, url2.substring(4));
                                                return;
                                            } else if (url2.startsWith("tonaddress:")) {
                                                bt7Var.m(vc4Var2, clickableSpan, url2.substring(11));
                                                return;
                                            } else if (url2.startsWith("card:")) {
                                                bt7Var.i(vc4Var2, clickableSpan, url2.substring(5));
                                                return;
                                            } else if (!url2.startsWith("/") && !url2.startsWith("video") && !url2.startsWith("audio")) {
                                                if (url2.startsWith("@")) {
                                                    String substring = url2.substring(1);
                                                    iu1 d = bt7Var.d(vc4Var2, clickableSpan);
                                                    TLObject c2 = bt7Var.a().c2(substring);
                                                    yn1 yn1Var = new yn1(bt7Var, d, vc4Var2, substring, clickableSpan, (byte) 7);
                                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ms7Var2.getCurrentAccount());
                                                    TL_account.checkUsername checkusername = new TL_account.checkUsername();
                                                    checkusername.username = substring;
                                                    d.b = new ev2(connectionsManager, connectionsManager.sendRequest(checkusername, new vo0(bt7Var, c2, yn1Var, substring, connectionsManager, d, (byte) 3)), (byte) 2);
                                                    d.d();
                                                    return;
                                                }
                                                bt7Var.k(vc4Var2, ca7Var2, arrayList, clickableSpan, url2);
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        return;
                                    } else if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                        if (url.startsWith("tel:")) {
                                            bt7Var.l(vc4Var2, clickableSpan, url.substring(4));
                                            return;
                                        } else {
                                            bt7Var.k(vc4Var2, ca7Var2, arrayList, clickableSpan, url);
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
        vc4Var.setTextSize(1, uma.R0);
        hxb.X(vc4Var, i3, ewbVar);
        vc4Var.setLinkTextColor(jwb.w0(i5, ewbVar));
        vc4Var.setIncludeFontPadding(false);
        vc4Var.setGravity(8388659);
        ru7.i(vc4Var);
        b6Var.addView(vc4Var);
        addView(b6Var);
        int i6 = jwb.n6;
        TextView textView4 = new TextView(context);
        z(textView4, 15, i6);
        this.w = textView4;
        textView4.setText(jh6.M0(2131744989, null));
        textView4.setSingleLine(true);
        addView(textView4);
        jd jdVar = new jd((byte) 20, context, this);
        this.L = jdVar;
        fc4 fc4Var = new fc4(context, (byte) 0);
        this.K = fc4Var;
        fc4Var.setHorizontalScrollBarEnabled(false);
        fc4Var.setLayoutDirection(0);
        fc4Var.addView(jdVar, new FrameLayout.LayoutParams(-2, -1));
        fc4Var.setVisibility(4);
        fc4Var.setOnScrollChangeListener(new zv(this, (byte) 1));
        addView(fc4Var);
        int i7 = 0;
        while (true) {
            ic4[] ic4VarArr = this.d;
            if (i7 >= ic4VarArr.length) {
                break;
            }
            ic4 ic4Var = new ic4(context);
            ic4VarArr[i7] = ic4Var;
            ic4Var.setRoundRadius(am.M(8.0f));
            ic4Var.getImageReceiver().l1 = (byte) 1;
            addView(ic4Var);
            i7++;
        }
        while (true) {
            TextView[] textViewArr = this.e;
            if (i2 < textViewArr.length) {
                TextView gc4Var = new gc4(context);
                z(gc4Var, 12, jwb.G6);
                gc4Var.setTextColor(-1);
                gc4Var.setGravity(17);
                textViewArr[i2] = gc4Var;
                addView(gc4Var);
                i2++;
            } else {
                this.L0.setTextSize(am.M(12.0f));
                this.L0.setTypeface(am.o());
                this.L0.setColor(-1);
                a();
                return;
            }
        }
    }

    public static String E(ca7 ca7Var) {
        TLRPC.Document F0 = ca7Var.F0();
        if (ca7.L4(ca7Var.k) && F0 != null) {
            ArrayList<TLRPC.DocumentAttribute> arrayList = F0.attributes;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i);
                i++;
                TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                if (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo) {
                    return am.h0((int) documentAttribute2.duration, false, false);
                }
            }
        }
        return null;
    }

    public static java.lang.CharSequence F(int r2, android.text.TextPaint r3, java.lang.CharSequence r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oc4.F(int, android.text.TextPaint, java.lang.CharSequence):java.lang.CharSequence");
    }

    public static SpannableStringBuilder G(CharSequence charSequence, TextPaint textPaint, float f, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("￼ ");
        wo2 wo2Var = new wo2(2131232418, 0);
        wo2Var.c(Math.round(textPaint.getTextSize() * 1.15f));
        wo2Var.s = f;
        if (i != 0) {
            wo2Var.y = i;
        }
        spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    public static float c(ca7 ca7Var) {
        int i;
        int i2;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TLRPC.Document F0 = ca7Var.F0();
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
            TLRPC.Photo s = s(ca7Var);
            TLRPC.PhotoSize photoSize = null;
            if (s != null) {
                arrayList = s.sizes;
            } else if (F0 != null) {
                arrayList = F0.thumbs;
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                photoSize = gf4.x(arrayList, am.a1(false), false, null, false);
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
        return am.M(uma.R0 + 44);
    }

    public static int n() {
        if (jh6.a0) {
            return am.M(14.0f);
        }
        return l();
    }

    public static boolean o(ca7 ca7Var) {
        if (ca7Var.I1 != null) {
            return true;
        }
        TLRPC.Photo s = s(ca7Var);
        if (s != null) {
            return !s.sizes.isEmpty();
        }
        TLRPC.Document F0 = ca7Var.F0();
        if (F0 != null && !F0.thumbs.isEmpty()) {
            return true;
        }
        return false;
    }

    public static TLRPC.Photo s(ca7 ca7Var) {
        TLRPC.Photo photo;
        TLRPC.WebPage webPage;
        TLRPC.Message message = ca7Var.k;
        if (message != null && message.rich_message != null) {
            return ca7.D1(message);
        }
        TLRPC.MessageMedia o1 = ca7.o1(message);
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
        return Math.max(11, uma.R0 - 1);
    }

    public static float u(float f, float f2, float f3) {
        return Math.max(0.0f, Math.min(1.0f, (f - f2) / (f3 - f2)));
    }

    public static boolean y(defpackage.lf0 r13, defpackage.ca7 r14, int r15, boolean r16, java.lang.String r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oc4.y(lf0, ca7, int, boolean, java.lang.String, boolean):boolean");
    }

    public final float A(float f, float f2) {
        float f3 = this.l0;
        if (f3 >= 1.0f) {
            return f2;
        }
        return am.U1(f, f2, f3);
    }

    public final void B() {
        ca7 ca7Var;
        float f;
        boolean z;
        kc4 kc4Var = this.P;
        if (kc4Var != null && (ca7Var = this.Q) != null) {
            hs7 hs7Var = (hs7) kc4Var;
            ms7 ms7Var = hs7Var.F3;
            js7 js7Var = (js7) ms7Var.W.get(ms7.E1(hs7Var.o3, ca7Var));
            if (js7Var == null) {
                js7Var = ms7Var.V;
            }
            float f2 = js7Var.a;
            hs7 hs7Var2 = (hs7) this.P;
            js7 js7Var2 = (js7) hs7Var2.F3.X.get(ms7.E1(hs7Var2.o3, this.Q));
            if (js7Var2 != null) {
                f = js7Var2.a;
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
                        if (ca7.L4(((ca7) arrayList.get(i)).k)) {
                            ImageReceiver imageReceiver = ((lf0) arrayList2.get(i)).getImageReceiver();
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
        cc4 cc4Var = this.N0;
        am.r(cc4Var);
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
                if (ca7.L4(((ca7) arrayList.get(i2)).k)) {
                    en m = ((lf0) arrayList2.get(i2)).getImageReceiver().m();
                    if (m != null && (i = m.d[4]) > 0) {
                        ((gc4) this.N.get(i2)).d(am.h0(Math.max(0, (i - m.o()) / 1000), false, false));
                    }
                    z = true;
                }
                i2++;
            }
            if (z) {
                am.g3(cc4Var, 250L);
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
        r63 r63Var;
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
            nc4 nc4Var = this.y;
            nc4 nc4Var2 = this.x;
            if (z3) {
                this.n0 = this.r0;
                this.o0 = this.s0;
                this.p0 = this.t0;
                this.q0 = this.u0;
                this.y0 = A(this.y0, this.x0);
                w();
                jc4[] jc4VarArr = this.B0;
                if (z2) {
                    jc4VarArr[0] = jc4.a(this.s);
                    jc4 a = jc4.a(this.I);
                    jc4VarArr[1] = a;
                    if (a != null) {
                        a.c = true;
                    }
                }
                jc4VarArr[2] = jc4.a(nc4Var2);
                jc4VarArr[3] = jc4.a(nc4Var);
            }
            if (nc4Var.getVisibility() == 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (nc4Var2.getVisibility() == 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z2) {
                f();
            }
            g();
            if (z3 && !z4 && nc4Var.getVisibility() == 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.w0 = z6;
            if (z3 && !z5 && nc4Var2.getVisibility() == 0) {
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
            this.m0.addListener(new ni2(this, (byte) 22));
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
                r63Var = r63.f;
            } else {
                r63Var = r63.h;
            }
            valueAnimator3.setInterpolator(r63Var);
            this.m0.start();
            requestLayout();
        }
    }

    public final void a() {
        int i = this.F0;
        int i2 = uma.R0;
        if (i == i2) {
            return;
        }
        this.F0 = i2;
        float f = (((i2 * 2.0f) + 13.0f) / 3.0f) * 0.8666667f;
        this.h.setTextSize(1, j10.z(i2, 2.0f, 13.0f, 3.0f));
        this.n.setTextSize(1, f);
        TextView textView = this.r;
        textView.setTextSize(1, f);
        float f2 = f / 13.0f;
        Drawable drawable = this.H;
        drawable.setBounds(0, 0, Math.round(drawable.getIntrinsicWidth() * f2), Math.round(drawable.getIntrinsicHeight() * f2));
        textView.setCompoundDrawables(drawable, null, null, null);
        this.s.setTextSize(1, t());
        this.J.setTextSize(1, uma.R0);
        this.w.setTextSize(1, t());
        this.x.setTextSize(1, f);
        this.y.setTextSize(1, uma.R0 - 1);
    }

    public final void b(boolean z) {
        int M = am.M(8.0f);
        ic4[] ic4VarArr = this.d;
        if (!z) {
            ic4VarArr[0].getImageReceiver().r0(M, 0, 0, M);
            ic4VarArr[1].getImageReceiver().r0(0, M, 0, 0);
            ic4VarArr[2].getImageReceiver().r0(0, 0, M, 0);
            return;
        }
        for (ic4 ic4Var : ic4VarArr) {
            ic4Var.setRoundRadius(M);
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
        boolean z = jh6.a0;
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
        int i = jwb.Di;
        ewb ewbVar = this.b;
        int w0 = jwb.w0(i, ewbVar);
        Paint paint = this.K0;
        paint.setColor(w0);
        float f6 = height;
        canvas.drawRect(f2, 0.0f, f, f6, paint);
        if (this.M0 == null) {
            Drawable mutate = getContext().getDrawable(2131232460).mutate();
            this.M0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        String M0 = jh6.M0(2131747970, null);
        float f7 = 1.0f;
        float min = Math.min(1.0f, f4 / am.M(88.0f));
        if (z) {
            f3 = 2.0f;
            M = width - (am.M(88.0f) / 2.0f);
        } else {
            f3 = 2.0f;
            M = am.M(88.0f) / 2.0f;
        }
        float f8 = f6 / f3;
        canvas.save();
        canvas.clipRect(f2, 0.0f, f, f6);
        float U1 = am.U1(0.6f, 1.0f, min);
        if (min >= 1.0f) {
            f7 = 1.1f;
        }
        float f9 = U1 * f7;
        int M2 = am.M(24.0f);
        canvas.save();
        canvas.scale(f9, f9, M, f8 - am.M(8.0f));
        float f10 = M2 / f3;
        this.M0.setBounds((int) (M - f10), (int) ((f8 - am.M(8.0f)) - f10), (int) (M + f10), (int) ((f8 - am.M(8.0f)) + f10));
        int i2 = (int) (min * 255.0f);
        this.M0.setAlpha(i2);
        this.M0.draw(canvas);
        canvas.restore();
        TextPaint textPaint = this.L0;
        textPaint.setAlpha(i2);
        canvas.drawText(M0, M - (textPaint.measureText(M0) / f3), f8 + am.M(18.0f), textPaint);
        canvas.restore();
        canvas.save();
        if (z) {
            f4 = -f4;
        }
        canvas.translate(f4, 0.0f);
        paint.setColor(jwb.w0(jwb.d6, ewbVar));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oc4.f():void");
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oc4.g():void");
    }

    @Override
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public ArrayList<ca7> getMedia() {
        return this.O;
    }

    public ca7 getMessage() {
        return this.Q;
    }

    public int getMorphHeight() {
        return Math.round(am.X1(this.d0, this.g0, this.h0));
    }

    public float getProgress() {
        return this.d0;
    }

    public float getShowMoreBottom() {
        TextView textView = this.w;
        return (textView.getScaleY() * textView.getMeasuredHeight()) + textView.getY();
    }

    public final boolean h(ca7 ca7Var) {
        if (ca7.L4(ca7Var.k) && !ca7Var.h4()) {
            boolean z = uma.a;
            if (ae6.e(1024) && !ca7Var.y3() && !ca7Var.u2()) {
                if (!ca7Var.z0 && !ca7Var.y0) {
                    if (ca7Var.B() && us3.q(this.a).d(ca7Var)) {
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
            float X1 = am.X1(this.d0, am.M(14.0f), l());
            if (jh6.a0) {
                canvas.drawLine(0.0f, getHeight() - 1, getWidth() - X1, getHeight() - 1, jwb.j0);
            } else {
                canvas.drawLine(X1, getHeight() - 1, getWidth(), getHeight() - 1, jwb.j0);
            }
        }
    }

    public final void k(Canvas canvas) {
        jc4[] jc4VarArr;
        if (this.l0 < 1.0f) {
            for (jc4 jc4Var : this.B0) {
                if (jc4Var != null) {
                    Paint paint = jc4Var.d;
                    Bitmap bitmap = jc4Var.b;
                    View view = jc4Var.a;
                    if (jc4Var.e > 0.0f && !bitmap.isRecycled()) {
                        canvas.save();
                        canvas.translate(view.getLeft(), view.getTop());
                        canvas.concat(view.getMatrix());
                        paint.setAlpha((int) (Math.min(1.0f, jc4Var.e) * 255.0f));
                        if (jc4Var.c) {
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
        am.r(this.N0);
    }

    @Override
    public final void onLayout(boolean r23, int r24, int r25, int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oc4.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        int M2;
        float M3;
        float M4;
        zm zmVar;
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
            int M10 = am.M(40.0f);
            if (this.a0 == 2) {
                M9 = am.M(100.0f);
            } else {
                M9 = am.M(72.0f);
            }
            M = M9 + M10;
        } else {
            M = am.M(25.0f);
        }
        int i9 = size - M;
        int l = (size - l()) - am.M(14.0f);
        TextView textView = this.n;
        int ceil = (int) Math.ceil(textView.getPaint().measureText(textView.getText().toString()));
        TextView textView2 = this.r;
        textView2.measure(0, 0);
        textView.measure(0, 0);
        if (textView2.getVisibility() == 8) {
            M2 = 0;
        } else {
            M2 = am.M(10.0f) + textView2.getMeasuredWidth();
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(am.M(140.0f), Integer.MIN_VALUE);
        nc4 nc4Var = this.x;
        nc4Var.measure(makeMeasureSpec, 0);
        float f2 = this.q0;
        if (nc4Var.getVisibility() == 8) {
            M3 = 0.0f;
        } else {
            M3 = am.M(6.0f) + nc4Var.getMeasuredWidth();
        }
        this.u0 = A(f2, M3);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (am.X1(f, xz6.x(Math.round(((((uma.R0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f) + 12, i9, ceil) - Math.round(this.u0), ((l - ceil) - M2) - am.M(8.0f)) / am.U1(0.8666667f, 1.0f, this.d0))), Integer.MIN_VALUE);
        TextView textView3 = this.h;
        textView3.measure(makeMeasureSpec2, 0);
        this.i0 = am.M(5.0f) + am.M(10.0f) + Math.max(am.M(Math.round(((((uma.R0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f)), Math.max(textView.getMeasuredHeight(), Math.round(textView3.getMeasuredHeight() * 0.8666667f)));
        this.j0 = am.M(4.0f) + am.M(12.0f) + Math.max(am.M(20.0f), Math.max(textView3.getMeasuredHeight(), Math.max(textView.getMeasuredHeight(), textView2.getMeasuredHeight())));
        int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(l, Integer.MIN_VALUE);
        nc4 nc4Var2 = this.y;
        nc4Var2.measure(makeMeasureSpec3, 0);
        if (nc4Var2.getVisibility() == 8) {
            M4 = 0.0f;
        } else {
            M4 = am.M(6.0f) + nc4Var2.getMeasuredHeight();
        }
        this.v0 = M4;
        float A = A(this.p0, M4);
        this.t0 = A;
        int i10 = this.j0;
        this.k0 = i10;
        this.j0 = Math.round(A) + i10;
        int i11 = 1073741824;
        this.s.measure(View.MeasureSpec.makeMeasureSpec(i9, 1073741824), 0);
        this.r0 = A(this.n0, zmVar.getMeasuredHeight());
        int E = zr8.E(2.0f, am.M(72.0f), 2);
        int M11 = am.M(11.0f) + Math.round(this.r0) + this.i0;
        if (this.T) {
            i3 = am.M(94.0f);
        } else {
            i3 = 0;
        }
        this.g0 = Math.max(M11, i3);
        int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(l, 1073741824);
        vc4 vc4Var = this.J;
        vc4Var.measure(makeMeasureSpec4, 0);
        if (this.U) {
            i4 = vc4Var.getMeasuredHeight();
        } else {
            i4 = 0;
        }
        this.C0 = i4;
        Layout layout = vc4Var.getLayout();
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
        float A2 = A(this.o0, Math.round(am.X1(this.e0, i5, i6)));
        this.s0 = A2;
        int round = Math.round(A2);
        this.I.measure(View.MeasureSpec.makeMeasureSpec(l, 1073741824), View.MeasureSpec.makeMeasureSpec(round, 1073741824));
        TextView textView4 = this.w;
        textView4.measure(0, 0);
        int M12 = am.M(4.0f) + Math.max(am.M(20.0f), textView4.getMeasuredHeight());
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
            float c = c((ca7) arrayList.get(0));
            float f3 = l;
            float min = Math.min(f3 / c, Math.min(am.M(420.0f), 1.25f * f3));
            this.H0[0] = (int) Math.min(f3, c * min);
            this.E0 = (int) Math.max(min, am.M(120.0f));
        } else {
            float f4 = l;
            this.E0 = (int) Math.min(am.M(220.0f), 0.75f * f4);
            int i12 = 0;
            int i13 = 0;
            while (i12 < size2) {
                float c2 = c((ca7) arrayList.get(i12));
                this.G0[i12] = i13;
                int[] iArr2 = this.H0;
                float f5 = this.E0;
                iArr2[i12] = (int) Math.min(f4, Math.max(f5 * 0.5f, Math.min(f5 * 1.6f, f5 * c2)));
                i13 = gp9.w(4.0f, this.H0[i12], i13);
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
                M8 = am.M(8.0f);
            } else {
                M8 = am.M(4.0f);
            }
            i16 = M8 + i15 + this.E0;
        }
        this.h0 = xz6.e(12.0f, i16, am.M(uma.R0 + 44));
        int M13 = am.M(uma.R0 + 20);
        this.c.measure(View.MeasureSpec.makeMeasureSpec(M13, 1073741824), View.MeasureSpec.makeMeasureSpec(M13, 1073741824));
        int i18 = 0;
        while (true) {
            ic4[] ic4VarArr = this.d;
            if (i18 >= ic4VarArr.length) {
                break;
            }
            int i19 = this.a0;
            if (i19 >= 3) {
                M6 = E;
            } else if (i19 == 2) {
                M6 = am.M(48.0f);
            } else {
                M6 = am.M(72.0f);
            }
            if (this.a0 >= 3 && i18 > 0) {
                M7 = E;
            } else {
                M7 = am.M(72.0f);
            }
            if (i18 < this.a0) {
                if (i18 < this.H0.length && f > 0.0f) {
                    M6 = Math.round(am.X1(f, M6, iArr[i18]));
                    M7 = Math.round(am.X1(f, M7, this.E0));
                }
            }
            ic4VarArr[i18].measure(View.MeasureSpec.makeMeasureSpec(M6, 1073741824), View.MeasureSpec.makeMeasureSpec(M7, 1073741824));
            i18++;
        }
        for (TextView textView5 : this.e) {
            if (this.a0 == 2) {
                M5 = am.M(40.0f);
            } else {
                M5 = am.M(64.0f);
            }
            textView5.measure(View.MeasureSpec.makeMeasureSpec(M5, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(am.M(16.0f), 1073741824));
        }
        setMeasuredDimension(size, Math.round(am.X1(f, this.g0, this.h0)));
    }

    public final boolean p(int i) {
        if (this.d0 >= 1.0f) {
            ArrayList arrayList = this.M;
            if (i < arrayList.size() && ((lf0) arrayList.get(i)).getImageReceiver().C()) {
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
                    Point point = am.q;
                    strArr[i] = ((int) (Math.min(point.x, point.y) / am.p)) + "_" + ((int) (min * 1.34f));
                    ca7 ca7Var = (ca7) arrayList.get(i);
                    boolean h = h(ca7Var);
                    ArrayList arrayList2 = this.M;
                    if (h) {
                        lf0 lf0Var = (lf0) arrayList2.get(i);
                        String str = this.I0[i];
                        if (this.d0 >= 1.0f) {
                            z2 = r2;
                        } else {
                            z2 = z3;
                        }
                        TLRPC.Document F0 = ca7Var.F0();
                        vs5 vs5Var = null;
                        TLRPC.PhotoSize x = gf4.x(F0.thumbs, am.a1(z3), z3, null, r2);
                        TLRPC.PhotoSize x2 = gf4.x(F0.thumbs, 40, z3, null, z3);
                        ImageReceiver imageReceiver = lf0Var.getImageReceiver();
                        imageReceiver.x0 = r2;
                        imageReceiver.u0 = z2;
                        imageReceiver.M(r2);
                        vs5 b = vs5.b(F0);
                        vs5 c = vs5.c(x, F0);
                        if (x2 != null && x2 != x) {
                            vs5Var = vs5.c(x2, F0);
                        }
                        imageReceiver.Y(b, "g", c, str, vs5Var, ah4.o(str, "_b"), ca7Var.I1, F0.size, null, ca7Var, 0);
                        if (z2) {
                            imageReceiver.w0(false);
                        }
                    } else {
                        y((lf0) arrayList2.get(i), ca7Var, am.a1(z3), false, this.I0[i], false);
                    }
                    i++;
                    r2 = 1;
                    z3 = false;
                }
                for (int i2 = 0; i2 < this.a0 && i2 < arrayList.size(); i2++) {
                    y(this.d[i2], (ca7) arrayList.get(i2), am.a1(false), false, this.I0[i2], true);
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
        if (jh6.a0) {
            f4 = measuredWidth;
        } else {
            f4 = 0.0f;
        }
        view.setPivotX(f4);
        view.setPivotY(0.0f);
        view.setScaleX(f3);
        view.setScaleY(f3);
        if (jh6.a0) {
            f = (getMeasuredWidth() - f) - measuredWidth;
        }
        int floor = (int) Math.floor(f);
        int floor2 = (int) Math.floor(f2);
        view.layout(floor, floor2, measuredWidth + floor, measuredHeight + floor2);
        view.setTranslationX(f - floor);
        view.setTranslationY(f2 - floor2);
    }

    public void setHost(kc4 kc4Var) {
        this.P = kc4Var;
    }

    public void setMessage(ca7 ca7Var) {
        x(ca7Var, null);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oc4.v():void");
    }

    public final void w() {
        int i = 0;
        while (true) {
            jc4[] jc4VarArr = this.B0;
            if (i < jc4VarArr.length) {
                jc4 jc4Var = jc4VarArr[i];
                if (jc4Var != null) {
                    jc4Var.b.recycle();
                }
                jc4VarArr[i] = null;
                i++;
            } else {
                return;
            }
        }
    }

    public final void x(ca7 ca7Var, ArrayList arrayList) {
        TLObject X1;
        String str;
        int i;
        ai7 ai7Var;
        int w0;
        CharSequence charSequence;
        String P;
        TextView textView;
        String str2;
        int i2;
        TextView[] textViewArr;
        ic4[] ic4VarArr;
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
        this.Q = ca7Var;
        TLRPC.Message message = ca7Var.k;
        long B0 = ca7.B0(message);
        int i8 = (B0 > 0L ? 1 : (B0 == 0L ? 0 : -1));
        int i9 = this.a;
        if (i8 < 0) {
            X1 = li7.s1(i9).M0(Long.valueOf(-B0));
        } else {
            X1 = li7.s1(i9).X1(Long.valueOf(B0));
        }
        zc0 zc0Var = new zc0((ewb) null);
        if (X1 instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) X1;
            zc0Var.p(chat);
            str = chat.title;
            i = ve2.F(chat);
        } else if (X1 instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) X1;
            zc0Var.q(user);
            str = rjc.r(user);
            i = rjc.f(user);
        } else {
            str = "";
            i = 0;
        }
        ewb ewbVar = this.b;
        if (i < 7) {
            w0 = jwb.w0(jwb.r8[i], ewbVar);
        } else {
            bi7 bi7Var = li7.s1(i9).H3;
            if (bi7Var != null) {
                ai7Var = bi7Var.d(i);
            } else {
                ai7Var = null;
            }
            if (ai7Var != null) {
                w0 = ai7Var.e(0, ewbVar);
            } else {
                w0 = jwb.w0(jwb.r8[0], ewbVar);
            }
        }
        this.c0 = w0;
        this.c.g(X1, zc0Var);
        ArrayList arrayList5 = ca7Var.a2;
        if (arrayList5 == null || arrayList5.isEmpty() || (charSequence = am.y1(str, arrayList5, ewbVar)) == null) {
            charSequence = str;
        }
        TextView textView2 = this.h;
        textView2.setText(ay3.m(charSequence, textView2.getPaint().getFontMetricsInt(), false, null, 0));
        long j = message.date;
        long currentTimeMillis = (System.currentTimeMillis() / 1000) - j;
        if (currentTimeMillis >= 3600 && currentTimeMillis < 86400) {
            P = jh6.G((int) (currentTimeMillis / 3600), "ShortHoursAgo", new Object[0]);
        } else {
            P = jh6.P(j);
        }
        this.n.setText(P);
        int i10 = message.views;
        if (i10 > 0) {
            str2 = jh6.S(null, i10);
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
            arrayList4.add(ca7Var);
        }
        this.R = arrayList4;
        ArrayList arrayList6 = this.O;
        arrayList6.clear();
        int size = arrayList4.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList4.get(i11);
            i11++;
            ca7 ca7Var2 = (ca7) obj;
            if (o(ca7Var2)) {
                arrayList6.add(ca7Var2);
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
            gc4 gc4Var = (gc4) textViewArr[i12];
            gc4Var.c(false, false);
            gc4Var.a = null;
            this.f[i12] = false;
            i12++;
        }
        int i13 = 0;
        while (true) {
            int size2 = arrayList4.size();
            ic4VarArr = this.d;
            if (i13 >= size2 || (i7 = this.a0) >= ic4VarArr.length) {
                break;
            }
            ic4 ic4Var = ic4VarArr[i7];
            ic4Var.setImageDrawable(null);
            if (y(ic4Var, (ca7) arrayList4.get(i13), am.M(72.0f), true, "72_72", false)) {
                textViewArr[this.a0].setText(E((ca7) arrayList4.get(i13)));
                if (ca7.L4(((ca7) arrayList4.get(i13)).k) && !h((ca7) arrayList4.get(i13))) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (ic4Var.H != z5) {
                    ic4Var.H = z5;
                    ic4Var.invalidate();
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
        for (int i14 = 0; i14 < ic4VarArr.length; i14++) {
            ic4 ic4Var2 = ic4VarArr[i14];
            if (i14 < this.a0) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            ic4Var2.setVisibility(i6);
            if (i14 >= this.a0) {
                ic4VarArr[i14].setImageDrawable(null);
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
            ic4 ic4Var3 = new ic4(getContext());
            ic4Var3.setRoundRadius(am.M(10.0f));
            ic4Var3.getImageReceiver().l1 = (byte) 2;
            ic4Var3.getImageReceiver().h1 = new dc4(this);
            ic4Var3.setTag(Integer.valueOf(arrayList2.size()));
            arrayList2.add(ic4Var3);
            jd jdVar = this.L;
            jdVar.addView(ic4Var3);
            gc4 gc4Var2 = new gc4(getContext());
            z(gc4Var2, 12, jwb.G6);
            gc4Var2.setTextColor(-1);
            gc4Var2.setGravity(17);
            gc4Var2.setTag(Integer.valueOf(arrayList3.size()));
            arrayList3.add(gc4Var2);
            jdVar.addView(gc4Var2);
        }
        int i16 = 0;
        while (i16 < arrayList2.size()) {
            lf0 lf0Var = (lf0) arrayList2.get(i16);
            TextView textView5 = (TextView) arrayList3.get(i16);
            lf0Var.setImageDrawable(null);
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
            lf0Var.setVisibility(i3);
            if (z3) {
                str3 = E((ca7) arrayList6.get(i16));
            } else {
                str3 = null;
            }
            gc4 gc4Var3 = (gc4) textView5;
            gc4Var3.c(false, false);
            gc4Var3.a = null;
            textView5.setText(str3);
            if (TextUtils.isEmpty(str3)) {
                i4 = 8;
            } else {
                i4 = 0;
            }
            textView5.setVisibility(i4);
            ic4 ic4Var4 = (ic4) lf0Var;
            if (z3 && ca7.L4(((ca7) arrayList6.get(i16)).k) && !h((ca7) arrayList6.get(i16))) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (ic4Var4.H != z4) {
                ic4Var4.H = z4;
                ic4Var4.invalidate();
            }
            i16++;
            z6 = true;
        }
        am.r(this.N0);
        setContentDescription(str + ", " + ((Object) textView.getText()) + ", " + ((Object) this.s.getText()));
        kc4 kc4Var = this.P;
        if (kc4Var != null) {
            hs7 hs7Var = (hs7) kc4Var;
            ms7 ms7Var = hs7Var.F3;
            js7 js7Var = (js7) ms7Var.W.get(ms7.E1(hs7Var.o3, ca7Var));
            if (js7Var == null) {
                js7Var = ms7Var.V;
            }
            this.d0 = Math.max(0.0f, Math.min(1.0f, js7Var.a));
            hs7 hs7Var2 = (hs7) this.P;
            js7 js7Var2 = (js7) hs7Var2.F3.X.get(ms7.E1(hs7Var2.o3, ca7Var));
            if (js7Var2 != null) {
                f = js7Var2.a;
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
        hxb.X(textView, i2, this.b);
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
