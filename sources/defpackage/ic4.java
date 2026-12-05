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
public final class ic4 extends FrameLayout implements my5 {
    public static final int R0 = 0;
    public final Rect A0;
    public final dc4[] B0;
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
    public final pc4 J;
    public float J0;
    public final yb4 K;
    public final Paint K0;
    public final hd L;
    public final TextPaint L0;
    public final ArrayList M;
    public Drawable M0;
    public final ArrayList N;
    public final vb4 N0;
    public final ArrayList O;
    public boolean O0;
    public ec4 P;
    public boolean P0;
    public e97 Q;
    public boolean Q0;
    public ArrayList R;
    public ArrayList S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final int a;
    public int a0;
    public final hvb b;
    public boolean b0;
    public final bf0 c;
    public int c0;
    public final cc4[] d;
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
    public final om s;
    public float s0;
    public float t0;
    public float u0;
    public float v0;
    public final TextView w;
    public boolean w0;
    public final hc4 x;
    public float x0;
    public final hc4 y;
    public float y0;
    public boolean z0;

    public ic4(int i, hvb hvbVar, Context context) {
        super(context);
        this.d = new cc4[3];
        this.e = new TextView[3];
        this.f = new boolean[3];
        this.M = new ArrayList();
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.f0 = 1.0f;
        this.l0 = 1.0f;
        this.A0 = new Rect();
        this.B0 = new dc4[4];
        int i2 = 0;
        this.G0 = new int[0];
        this.H0 = new int[0];
        this.I0 = new String[0];
        this.K0 = new Paint(1);
        this.L0 = new TextPaint(1);
        this.N0 = new vb4(this, (byte) 0);
        this.a = i;
        this.b = hvbVar;
        setWillNotDraw(false);
        bf0 bf0Var = new bf0(context);
        this.c = bf0Var;
        bf0Var.setRoundRadius(pl.M(8.0f));
        addView(bf0Var);
        int i3 = lvb.G6;
        TextView textView = new TextView(context);
        z(textView, 15, i3);
        this.h = textView;
        rt7.i(textView);
        textView.setTypeface(pl.o());
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView);
        int i4 = lvb.q9;
        TextView textView2 = new TextView(context);
        z(textView2, 13, i4);
        this.n = textView2;
        textView2.setSingleLine(true);
        addView(textView2);
        TextView textView3 = new TextView(context);
        z(textView3, 13, i4);
        this.r = textView3;
        textView3.setSingleLine(true);
        textView3.setCompoundDrawablePadding(pl.M(3.0f));
        Drawable mutate = context.getDrawable(2131232432).mutate();
        this.H = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(lvb.v0(i4, hvbVar), PorterDuff.Mode.SRC_IN));
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        textView3.setCompoundDrawables(mutate, null, null, null);
        addView(textView3);
        hc4 hc4Var = new hc4(i4, hvbVar, context);
        this.x = hc4Var;
        hc4Var.setSingleLine(true);
        hc4Var.setEllipsize(truncateAt);
        addView(hc4Var);
        hc4 hc4Var2 = new hc4(lvb.y6, hvbVar, context);
        this.y = hc4Var2;
        hc4Var2.setMaxLines(2);
        hc4Var2.setEllipsize(truncateAt);
        int i5 = lvb.J6;
        hc4Var2.setLinkTextColor(lvb.v0(i5, hvbVar));
        addView(hc4Var2);
        om omVar = new om(context);
        omVar.setCacheType(26);
        z(omVar, 15, lvb.g9);
        this.s = omVar;
        rt7.i(omVar);
        omVar.setMaxLines(3);
        omVar.setEllipsize(truncateAt);
        omVar.setGravity(8388659);
        addView(omVar);
        b6 b6Var = new b6(context, (byte) 13);
        this.I = b6Var;
        final pc4 pc4Var = new pc4(context, hvbVar);
        this.J = pc4Var;
        pc4Var.setMonoCopier(new wb4(this));
        pc4Var.setOnLinkPressListener(new xa6(this) {
            public final ic4 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                e97 e97Var;
                boolean b;
                String url;
                byte b2 = r3;
                ic4 ic4Var = this.b;
                switch (b2) {
                    case 0:
                        ec4 ec4Var = ic4Var.P;
                        if (ec4Var != null && (e97Var = ic4Var.Q) != null) {
                            if (!((gr7) ec4Var).W1(e97Var, clickableSpan)) {
                                ((gr7) ic4Var.P).r3.f(pc4Var, ic4Var.Q, ic4Var.R, clickableSpan, false);
                                return;
                            }
                            return;
                        }
                        clickableSpan.onClick(ic4Var.J);
                        return;
                    default:
                        if (ic4Var.P != null && ic4Var.Q != null) {
                            pc4 pc4Var2 = pc4Var;
                            pc4Var2.performHapticFeedback(0);
                            ec4 ec4Var2 = ic4Var.P;
                            e97 e97Var2 = ic4Var.Q;
                            ArrayList arrayList = ic4Var.R;
                            gr7 gr7Var = (gr7) ec4Var2;
                            lr7 lr7Var = gr7Var.E3;
                            ir7 ir7Var = (ir7) lr7Var.W.get(lr7.w1(gr7Var.n3, e97Var2));
                            if (ir7Var != null) {
                                b = ir7Var.b();
                            } else {
                                b = lr7Var.V.b();
                            }
                            if (!b) {
                                bs7 bs7Var = gr7Var.r3;
                                lr7 lr7Var2 = bs7Var.a;
                                if (clickableSpan != null && lr7Var2.getParentActivity() != null) {
                                    if (clickableSpan instanceof yfc) {
                                        if (!bs7Var.c(e97Var2, clickableSpan)) {
                                            bs7Var.f(pc4Var2, e97Var2, arrayList, clickableSpan, true);
                                            return;
                                        }
                                        return;
                                    } else if (clickableSpan instanceof pr4) {
                                        pr4 pr4Var = (pr4) clickableSpan;
                                        bs7Var.j(pc4Var2, e97Var2, arrayList, pr4Var, pr4Var.b);
                                        return;
                                    } else if (clickableSpan instanceof vfc) {
                                        String url2 = ((vfc) clickableSpan).getURL();
                                        if (url2 != null) {
                                            if (url2.startsWith("tel:")) {
                                                bs7Var.l(pc4Var2, clickableSpan, url2.substring(4));
                                                return;
                                            } else if (url2.startsWith("tonaddress:")) {
                                                bs7Var.m(pc4Var2, clickableSpan, url2.substring(11));
                                                return;
                                            } else if (url2.startsWith("card:")) {
                                                bs7Var.i(pc4Var2, clickableSpan, url2.substring(5));
                                                return;
                                            } else if (!url2.startsWith("/") && !url2.startsWith("video") && !url2.startsWith("audio")) {
                                                if (url2.startsWith("@")) {
                                                    String substring = url2.substring(1);
                                                    cu1 d = bs7Var.d(pc4Var2, clickableSpan);
                                                    TLObject c2 = bs7Var.a().c2(substring);
                                                    qn1 qn1Var = new qn1(bs7Var, d, pc4Var2, substring, clickableSpan, (byte) 7);
                                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(lr7Var2.getCurrentAccount());
                                                    TL_account.checkUsername checkusername = new TL_account.checkUsername();
                                                    checkusername.username = substring;
                                                    d.b = new wu2(connectionsManager, connectionsManager.sendRequest(checkusername, new ko0(bs7Var, c2, qn1Var, substring, connectionsManager, d, (byte) 3)), (byte) 2);
                                                    d.d();
                                                    return;
                                                }
                                                bs7Var.k(pc4Var2, e97Var2, arrayList, clickableSpan, url2);
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        return;
                                    } else if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                        if (url.startsWith("tel:")) {
                                            bs7Var.l(pc4Var2, clickableSpan, url.substring(4));
                                            return;
                                        } else {
                                            bs7Var.k(pc4Var2, e97Var2, arrayList, clickableSpan, url);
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
        pc4Var.setOnLinkLongPressListener(new xa6(this) {
            public final ic4 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                e97 e97Var;
                boolean b;
                String url;
                byte b2 = r3;
                ic4 ic4Var = this.b;
                switch (b2) {
                    case 0:
                        ec4 ec4Var = ic4Var.P;
                        if (ec4Var != null && (e97Var = ic4Var.Q) != null) {
                            if (!((gr7) ec4Var).W1(e97Var, clickableSpan)) {
                                ((gr7) ic4Var.P).r3.f(pc4Var, ic4Var.Q, ic4Var.R, clickableSpan, false);
                                return;
                            }
                            return;
                        }
                        clickableSpan.onClick(ic4Var.J);
                        return;
                    default:
                        if (ic4Var.P != null && ic4Var.Q != null) {
                            pc4 pc4Var2 = pc4Var;
                            pc4Var2.performHapticFeedback(0);
                            ec4 ec4Var2 = ic4Var.P;
                            e97 e97Var2 = ic4Var.Q;
                            ArrayList arrayList = ic4Var.R;
                            gr7 gr7Var = (gr7) ec4Var2;
                            lr7 lr7Var = gr7Var.E3;
                            ir7 ir7Var = (ir7) lr7Var.W.get(lr7.w1(gr7Var.n3, e97Var2));
                            if (ir7Var != null) {
                                b = ir7Var.b();
                            } else {
                                b = lr7Var.V.b();
                            }
                            if (!b) {
                                bs7 bs7Var = gr7Var.r3;
                                lr7 lr7Var2 = bs7Var.a;
                                if (clickableSpan != null && lr7Var2.getParentActivity() != null) {
                                    if (clickableSpan instanceof yfc) {
                                        if (!bs7Var.c(e97Var2, clickableSpan)) {
                                            bs7Var.f(pc4Var2, e97Var2, arrayList, clickableSpan, true);
                                            return;
                                        }
                                        return;
                                    } else if (clickableSpan instanceof pr4) {
                                        pr4 pr4Var = (pr4) clickableSpan;
                                        bs7Var.j(pc4Var2, e97Var2, arrayList, pr4Var, pr4Var.b);
                                        return;
                                    } else if (clickableSpan instanceof vfc) {
                                        String url2 = ((vfc) clickableSpan).getURL();
                                        if (url2 != null) {
                                            if (url2.startsWith("tel:")) {
                                                bs7Var.l(pc4Var2, clickableSpan, url2.substring(4));
                                                return;
                                            } else if (url2.startsWith("tonaddress:")) {
                                                bs7Var.m(pc4Var2, clickableSpan, url2.substring(11));
                                                return;
                                            } else if (url2.startsWith("card:")) {
                                                bs7Var.i(pc4Var2, clickableSpan, url2.substring(5));
                                                return;
                                            } else if (!url2.startsWith("/") && !url2.startsWith("video") && !url2.startsWith("audio")) {
                                                if (url2.startsWith("@")) {
                                                    String substring = url2.substring(1);
                                                    cu1 d = bs7Var.d(pc4Var2, clickableSpan);
                                                    TLObject c2 = bs7Var.a().c2(substring);
                                                    qn1 qn1Var = new qn1(bs7Var, d, pc4Var2, substring, clickableSpan, (byte) 7);
                                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(lr7Var2.getCurrentAccount());
                                                    TL_account.checkUsername checkusername = new TL_account.checkUsername();
                                                    checkusername.username = substring;
                                                    d.b = new wu2(connectionsManager, connectionsManager.sendRequest(checkusername, new ko0(bs7Var, c2, qn1Var, substring, connectionsManager, d, (byte) 3)), (byte) 2);
                                                    d.d();
                                                    return;
                                                }
                                                bs7Var.k(pc4Var2, e97Var2, arrayList, clickableSpan, url2);
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        return;
                                    } else if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                        if (url.startsWith("tel:")) {
                                            bs7Var.l(pc4Var2, clickableSpan, url.substring(4));
                                            return;
                                        } else {
                                            bs7Var.k(pc4Var2, e97Var2, arrayList, clickableSpan, url);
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
        pc4Var.setTextSize(1, tla.R0);
        jwb.X(pc4Var, i3, hvbVar);
        pc4Var.setLinkTextColor(lvb.v0(i5, hvbVar));
        pc4Var.setIncludeFontPadding(false);
        pc4Var.setGravity(8388659);
        rt7.i(pc4Var);
        b6Var.addView(pc4Var);
        addView(b6Var);
        int i6 = lvb.n6;
        TextView textView4 = new TextView(context);
        z(textView4, 15, i6);
        this.w = textView4;
        textView4.setText(ag6.M0(2131745011, null));
        textView4.setSingleLine(true);
        addView(textView4);
        hd hdVar = new hd((byte) 20, context, this);
        this.L = hdVar;
        yb4 yb4Var = new yb4(context, (byte) 0);
        this.K = yb4Var;
        yb4Var.setHorizontalScrollBarEnabled(false);
        yb4Var.setLayoutDirection(0);
        yb4Var.addView(hdVar, new FrameLayout.LayoutParams(-2, -1));
        yb4Var.setVisibility(4);
        yb4Var.setOnScrollChangeListener(new qv(this, (byte) 1));
        addView(yb4Var);
        int i7 = 0;
        while (true) {
            cc4[] cc4VarArr = this.d;
            if (i7 >= cc4VarArr.length) {
                break;
            }
            cc4 cc4Var = new cc4(context);
            cc4VarArr[i7] = cc4Var;
            cc4Var.setRoundRadius(pl.M(8.0f));
            cc4Var.getImageReceiver().l1 = (byte) 1;
            addView(cc4Var);
            i7++;
        }
        while (true) {
            TextView[] textViewArr = this.e;
            if (i2 < textViewArr.length) {
                TextView ac4Var = new ac4(context);
                z(ac4Var, 12, lvb.G6);
                ac4Var.setTextColor(-1);
                ac4Var.setGravity(17);
                textViewArr[i2] = ac4Var;
                addView(ac4Var);
                i2++;
            } else {
                this.L0.setTextSize(pl.M(12.0f));
                this.L0.setTypeface(pl.o());
                this.L0.setColor(-1);
                a();
                return;
            }
        }
    }

    public static String E(e97 e97Var) {
        TLRPC.Document F0 = e97Var.F0();
        if (e97.L4(e97Var.k) && F0 != null) {
            ArrayList<TLRPC.DocumentAttribute> arrayList = F0.attributes;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i);
                i++;
                TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                if (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo) {
                    return pl.h0((int) documentAttribute2.duration, false, false);
                }
            }
        }
        return null;
    }

    public static java.lang.CharSequence F(int r2, android.text.TextPaint r3, java.lang.CharSequence r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic4.F(int, android.text.TextPaint, java.lang.CharSequence):java.lang.CharSequence");
    }

    public static SpannableStringBuilder G(CharSequence charSequence, TextPaint textPaint, float f, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("￼ ");
        no2 no2Var = new no2(2131232416, 0);
        no2Var.c(Math.round(textPaint.getTextSize() * 1.15f));
        no2Var.s = f;
        if (i != 0) {
            no2Var.y = i;
        }
        spannableStringBuilder.setSpan(no2Var, 0, 1, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    public static float c(e97 e97Var) {
        int i;
        int i2;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TLRPC.Document F0 = e97Var.F0();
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
            TLRPC.Photo s = s(e97Var);
            TLRPC.PhotoSize photoSize = null;
            if (s != null) {
                arrayList = s.sizes;
            } else if (F0 != null) {
                arrayList = F0.thumbs;
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                photoSize = ze4.x(arrayList, pl.Z0(false), false, null, false);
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
        return pl.M(tla.R0 + 44);
    }

    public static int n() {
        if (ag6.a0) {
            return pl.M(14.0f);
        }
        return l();
    }

    public static boolean o(e97 e97Var) {
        if (e97Var.I1 != null) {
            return true;
        }
        TLRPC.Photo s = s(e97Var);
        if (s != null) {
            return !s.sizes.isEmpty();
        }
        TLRPC.Document F0 = e97Var.F0();
        if (F0 != null && !F0.thumbs.isEmpty()) {
            return true;
        }
        return false;
    }

    public static TLRPC.Photo s(e97 e97Var) {
        TLRPC.Photo photo;
        TLRPC.WebPage webPage;
        TLRPC.Message message = e97Var.k;
        if (message != null && message.rich_message != null) {
            return e97.D1(message);
        }
        TLRPC.MessageMedia o1 = e97.o1(message);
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
        return Math.max(11, tla.R0 - 1);
    }

    public static float u(float f, float f2, float f3) {
        return Math.max(0.0f, Math.min(1.0f, (f - f2) / (f3 - f2)));
    }

    public static boolean y(defpackage.bf0 r13, defpackage.e97 r14, int r15, boolean r16, java.lang.String r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic4.y(bf0, e97, int, boolean, java.lang.String, boolean):boolean");
    }

    public final float A(float f, float f2) {
        float f3 = this.l0;
        if (f3 >= 1.0f) {
            return f2;
        }
        return pl.T1(f, f2, f3);
    }

    public final void B() {
        e97 e97Var;
        float f;
        boolean z;
        ec4 ec4Var = this.P;
        if (ec4Var != null && (e97Var = this.Q) != null) {
            gr7 gr7Var = (gr7) ec4Var;
            lr7 lr7Var = gr7Var.E3;
            ir7 ir7Var = (ir7) lr7Var.W.get(lr7.w1(gr7Var.n3, e97Var));
            if (ir7Var == null) {
                ir7Var = lr7Var.V;
            }
            float f2 = ir7Var.a;
            gr7 gr7Var2 = (gr7) this.P;
            ir7 ir7Var2 = (ir7) gr7Var2.E3.X.get(lr7.w1(gr7Var2.n3, this.Q));
            if (ir7Var2 != null) {
                f = ir7Var2.a;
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
                        if (e97.L4(((e97) arrayList.get(i)).k)) {
                            ImageReceiver imageReceiver = ((bf0) arrayList2.get(i)).getImageReceiver();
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
        vb4 vb4Var = this.N0;
        pl.r(vb4Var);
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
                if (e97.L4(((e97) arrayList.get(i2)).k)) {
                    tm m = ((bf0) arrayList2.get(i2)).getImageReceiver().m();
                    if (m != null && (i = m.d[4]) > 0) {
                        ((ac4) this.N.get(i2)).d(pl.h0(Math.max(0, (i - m.o()) / 1000), false, false));
                    }
                    z = true;
                }
                i2++;
            }
            if (z) {
                pl.f3(vb4Var, 250L);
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
        j63 j63Var;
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
            hc4 hc4Var = this.y;
            hc4 hc4Var2 = this.x;
            if (z3) {
                this.n0 = this.r0;
                this.o0 = this.s0;
                this.p0 = this.t0;
                this.q0 = this.u0;
                this.y0 = A(this.y0, this.x0);
                w();
                dc4[] dc4VarArr = this.B0;
                if (z2) {
                    dc4VarArr[0] = dc4.a(this.s);
                    dc4 a = dc4.a(this.I);
                    dc4VarArr[1] = a;
                    if (a != null) {
                        a.c = true;
                    }
                }
                dc4VarArr[2] = dc4.a(hc4Var2);
                dc4VarArr[3] = dc4.a(hc4Var);
            }
            if (hc4Var.getVisibility() == 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (hc4Var2.getVisibility() == 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z2) {
                d();
            }
            g();
            if (z3 && !z4 && hc4Var.getVisibility() == 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.w0 = z6;
            if (z3 && !z5 && hc4Var2.getVisibility() == 0) {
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
            ofFloat.addUpdateListener(new gt1(this, (byte) 29));
            this.m0.addListener(new ei2(this, (byte) 22));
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
                j63Var = j63.f;
            } else {
                j63Var = j63.h;
            }
            valueAnimator3.setInterpolator(j63Var);
            this.m0.start();
            requestLayout();
        }
    }

    public final void a() {
        int i = this.F0;
        int i2 = tla.R0;
        if (i == i2) {
            return;
        }
        this.F0 = i2;
        float f = (((i2 * 2.0f) + 13.0f) / 3.0f) * 0.8666667f;
        this.h.setTextSize(1, a10.z(i2, 2.0f, 13.0f, 3.0f));
        this.n.setTextSize(1, f);
        TextView textView = this.r;
        textView.setTextSize(1, f);
        float f2 = f / 13.0f;
        Drawable drawable = this.H;
        drawable.setBounds(0, 0, Math.round(drawable.getIntrinsicWidth() * f2), Math.round(drawable.getIntrinsicHeight() * f2));
        textView.setCompoundDrawables(drawable, null, null, null);
        this.s.setTextSize(1, t());
        this.J.setTextSize(1, tla.R0);
        this.w.setTextSize(1, t());
        this.x.setTextSize(1, f);
        this.y.setTextSize(1, tla.R0 - 1);
    }

    public final void b(boolean z) {
        int M = pl.M(8.0f);
        cc4[] cc4VarArr = this.d;
        if (!z) {
            cc4VarArr[0].getImageReceiver().r0(M, 0, 0, M);
            cc4VarArr[1].getImageReceiver().r0(0, M, 0, 0);
            cc4VarArr[2].getImageReceiver().r0(0, 0, M, 0);
            return;
        }
        for (cc4 cc4Var : cc4VarArr) {
            cc4Var.setRoundRadius(M);
        }
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic4.d():void");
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
        boolean z = ag6.a0;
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
        int i = lvb.Fi;
        hvb hvbVar = this.b;
        int v0 = lvb.v0(i, hvbVar);
        Paint paint = this.K0;
        paint.setColor(v0);
        float f6 = height;
        canvas.drawRect(f2, 0.0f, f, f6, paint);
        if (this.M0 == null) {
            Drawable mutate = getContext().getDrawable(2131232458).mutate();
            this.M0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        String M0 = ag6.M0(2131747986, null);
        float f7 = 1.0f;
        float min = Math.min(1.0f, f4 / pl.M(88.0f));
        if (z) {
            f3 = 2.0f;
            M = width - (pl.M(88.0f) / 2.0f);
        } else {
            f3 = 2.0f;
            M = pl.M(88.0f) / 2.0f;
        }
        float f8 = f6 / f3;
        canvas.save();
        canvas.clipRect(f2, 0.0f, f, f6);
        float T1 = pl.T1(0.6f, 1.0f, min);
        if (min >= 1.0f) {
            f7 = 1.1f;
        }
        float f9 = T1 * f7;
        int M2 = pl.M(24.0f);
        canvas.save();
        canvas.scale(f9, f9, M, f8 - pl.M(8.0f));
        float f10 = M2 / f3;
        this.M0.setBounds((int) (M - f10), (int) ((f8 - pl.M(8.0f)) - f10), (int) (M + f10), (int) ((f8 - pl.M(8.0f)) + f10));
        int i2 = (int) (min * 255.0f);
        this.M0.setAlpha(i2);
        this.M0.draw(canvas);
        canvas.restore();
        TextPaint textPaint = this.L0;
        textPaint.setAlpha(i2);
        canvas.drawText(M0, M - (textPaint.measureText(M0) / f3), f8 + pl.M(18.0f), textPaint);
        canvas.restore();
        canvas.save();
        if (z) {
            f4 = -f4;
        }
        canvas.translate(f4, 0.0f);
        paint.setColor(lvb.v0(lvb.d6, hvbVar));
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
        this.P0 = true;
        draw(canvas);
        this.P0 = false;
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic4.g():void");
    }

    @Override
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public ArrayList<e97> getMedia() {
        return this.O;
    }

    public e97 getMessage() {
        return this.Q;
    }

    public int getMorphHeight() {
        return Math.round(pl.W1(this.d0, this.g0, this.h0));
    }

    public float getProgress() {
        return this.d0;
    }

    public float getShowMoreBottom() {
        TextView textView = this.w;
        return (textView.getScaleY() * textView.getMeasuredHeight()) + textView.getY();
    }

    public final boolean h(e97 e97Var) {
        if (e97.L4(e97Var.k) && !e97Var.h4()) {
            boolean z = tla.a;
            if (rc6.e(1024) && !e97Var.y3() && !e97Var.u2()) {
                if (!e97Var.z0 && !e97Var.y0) {
                    if (e97Var.B() && os3.q(this.a).d(e97Var)) {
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
            float W1 = pl.W1(this.d0, pl.M(14.0f), l());
            if (ag6.a0) {
                canvas.drawLine(0.0f, getHeight() - 1, getWidth() - W1, getHeight() - 1, lvb.j0);
            } else {
                canvas.drawLine(W1, getHeight() - 1, getWidth(), getHeight() - 1, lvb.j0);
            }
        }
    }

    public final void k(Canvas canvas) {
        dc4[] dc4VarArr;
        if (this.l0 < 1.0f) {
            for (dc4 dc4Var : this.B0) {
                if (dc4Var != null) {
                    Paint paint = dc4Var.d;
                    Bitmap bitmap = dc4Var.b;
                    View view = dc4Var.a;
                    if (dc4Var.e > 0.0f && !bitmap.isRecycled()) {
                        canvas.save();
                        canvas.translate(view.getLeft(), view.getTop());
                        canvas.concat(view.getMatrix());
                        paint.setAlpha((int) (Math.min(1.0f, dc4Var.e) * 255.0f));
                        if (dc4Var.c) {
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
        pl.r(this.N0);
    }

    @Override
    public final void onLayout(boolean r23, int r24, int r25, int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic4.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        int M2;
        float M3;
        float M4;
        om omVar;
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
            int M10 = pl.M(40.0f);
            if (this.a0 == 2) {
                M9 = pl.M(100.0f);
            } else {
                M9 = pl.M(72.0f);
            }
            M = M9 + M10;
        } else {
            M = pl.M(25.0f);
        }
        int i9 = size - M;
        int l = (size - l()) - pl.M(14.0f);
        TextView textView = this.n;
        int ceil = (int) Math.ceil(textView.getPaint().measureText(textView.getText().toString()));
        TextView textView2 = this.r;
        textView2.measure(0, 0);
        textView.measure(0, 0);
        if (textView2.getVisibility() == 8) {
            M2 = 0;
        } else {
            M2 = pl.M(10.0f) + textView2.getMeasuredWidth();
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(pl.M(140.0f), Integer.MIN_VALUE);
        hc4 hc4Var = this.x;
        hc4Var.measure(makeMeasureSpec, 0);
        float f2 = this.q0;
        if (hc4Var.getVisibility() == 8) {
            M3 = 0.0f;
        } else {
            M3 = pl.M(6.0f) + hc4Var.getMeasuredWidth();
        }
        this.u0 = A(f2, M3);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (pl.W1(f, wx6.y(Math.round(((((tla.R0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f) + 12, i9, ceil) - Math.round(this.u0), ((l - ceil) - M2) - pl.M(8.0f)) / pl.T1(0.8666667f, 1.0f, this.d0))), Integer.MIN_VALUE);
        TextView textView3 = this.h;
        textView3.measure(makeMeasureSpec2, 0);
        this.i0 = pl.M(5.0f) + pl.M(10.0f) + Math.max(pl.M(Math.round(((((tla.R0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f)), Math.max(textView.getMeasuredHeight(), Math.round(textView3.getMeasuredHeight() * 0.8666667f)));
        this.j0 = pl.M(4.0f) + pl.M(12.0f) + Math.max(pl.M(20.0f), Math.max(textView3.getMeasuredHeight(), Math.max(textView.getMeasuredHeight(), textView2.getMeasuredHeight())));
        int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(l, Integer.MIN_VALUE);
        hc4 hc4Var2 = this.y;
        hc4Var2.measure(makeMeasureSpec3, 0);
        if (hc4Var2.getVisibility() == 8) {
            M4 = 0.0f;
        } else {
            M4 = pl.M(6.0f) + hc4Var2.getMeasuredHeight();
        }
        this.v0 = M4;
        float A = A(this.p0, M4);
        this.t0 = A;
        int i10 = this.j0;
        this.k0 = i10;
        this.j0 = Math.round(A) + i10;
        int i11 = 1073741824;
        this.s.measure(View.MeasureSpec.makeMeasureSpec(i9, 1073741824), 0);
        this.r0 = A(this.n0, omVar.getMeasuredHeight());
        int D = xq8.D(2.0f, pl.M(72.0f), 2);
        int M11 = pl.M(11.0f) + Math.round(this.r0) + this.i0;
        if (this.T) {
            i3 = pl.M(94.0f);
        } else {
            i3 = 0;
        }
        this.g0 = Math.max(M11, i3);
        int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(l, 1073741824);
        pc4 pc4Var = this.J;
        pc4Var.measure(makeMeasureSpec4, 0);
        if (this.U) {
            i4 = pc4Var.getMeasuredHeight();
        } else {
            i4 = 0;
        }
        this.C0 = i4;
        Layout layout = pc4Var.getLayout();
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
        float A2 = A(this.o0, Math.round(pl.W1(this.e0, i5, i6)));
        this.s0 = A2;
        int round = Math.round(A2);
        this.I.measure(View.MeasureSpec.makeMeasureSpec(l, 1073741824), View.MeasureSpec.makeMeasureSpec(round, 1073741824));
        TextView textView4 = this.w;
        textView4.measure(0, 0);
        int M12 = pl.M(4.0f) + Math.max(pl.M(20.0f), textView4.getMeasuredHeight());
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
            float c = c((e97) arrayList.get(0));
            float f3 = l;
            float min = Math.min(f3 / c, Math.min(pl.M(420.0f), 1.25f * f3));
            this.H0[0] = (int) Math.min(f3, c * min);
            this.E0 = (int) Math.max(min, pl.M(120.0f));
        } else {
            float f4 = l;
            this.E0 = (int) Math.min(pl.M(220.0f), 0.75f * f4);
            int i12 = 0;
            int i13 = 0;
            while (i12 < size2) {
                float c2 = c((e97) arrayList.get(i12));
                this.G0[i12] = i13;
                int[] iArr2 = this.H0;
                float f5 = this.E0;
                iArr2[i12] = (int) Math.min(f4, Math.max(f5 * 0.5f, Math.min(f5 * 1.6f, f5 * c2)));
                i13 = io9.v(4.0f, this.H0[i12], i13);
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
                M8 = pl.M(8.0f);
            } else {
                M8 = pl.M(4.0f);
            }
            i16 = M8 + i15 + this.E0;
        }
        this.h0 = wx6.e(12.0f, i16, pl.M(tla.R0 + 44));
        int M13 = pl.M(tla.R0 + 20);
        this.c.measure(View.MeasureSpec.makeMeasureSpec(M13, 1073741824), View.MeasureSpec.makeMeasureSpec(M13, 1073741824));
        int i18 = 0;
        while (true) {
            cc4[] cc4VarArr = this.d;
            if (i18 >= cc4VarArr.length) {
                break;
            }
            int i19 = this.a0;
            if (i19 >= 3) {
                M6 = D;
            } else if (i19 == 2) {
                M6 = pl.M(48.0f);
            } else {
                M6 = pl.M(72.0f);
            }
            if (this.a0 >= 3 && i18 > 0) {
                M7 = D;
            } else {
                M7 = pl.M(72.0f);
            }
            if (i18 < this.a0) {
                if (i18 < this.H0.length && f > 0.0f) {
                    M6 = Math.round(pl.W1(f, M6, iArr[i18]));
                    M7 = Math.round(pl.W1(f, M7, this.E0));
                }
            }
            cc4VarArr[i18].measure(View.MeasureSpec.makeMeasureSpec(M6, 1073741824), View.MeasureSpec.makeMeasureSpec(M7, 1073741824));
            i18++;
        }
        for (TextView textView5 : this.e) {
            if (this.a0 == 2) {
                M5 = pl.M(40.0f);
            } else {
                M5 = pl.M(64.0f);
            }
            textView5.measure(View.MeasureSpec.makeMeasureSpec(M5, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(16.0f), 1073741824));
        }
        setMeasuredDimension(size, Math.round(pl.W1(f, this.g0, this.h0)));
    }

    public final boolean p(int i) {
        if (this.d0 >= 1.0f) {
            ArrayList arrayList = this.M;
            if (i < arrayList.size() && ((bf0) arrayList.get(i)).getImageReceiver().C()) {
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
                    Point point = pl.q;
                    strArr[i] = ((int) (Math.min(point.x, point.y) / pl.p)) + "_" + ((int) (min * 1.34f));
                    e97 e97Var = (e97) arrayList.get(i);
                    boolean h = h(e97Var);
                    ArrayList arrayList2 = this.M;
                    if (h) {
                        bf0 bf0Var = (bf0) arrayList2.get(i);
                        String str = this.I0[i];
                        if (this.d0 >= 1.0f) {
                            z2 = r2;
                        } else {
                            z2 = z3;
                        }
                        TLRPC.Document F0 = e97Var.F0();
                        lr5 lr5Var = null;
                        TLRPC.PhotoSize x = ze4.x(F0.thumbs, pl.Z0(z3), z3, null, r2);
                        TLRPC.PhotoSize x2 = ze4.x(F0.thumbs, 40, z3, null, z3);
                        ImageReceiver imageReceiver = bf0Var.getImageReceiver();
                        imageReceiver.x0 = r2;
                        imageReceiver.u0 = z2;
                        imageReceiver.M(r2);
                        lr5 b = lr5.b(F0);
                        lr5 c = lr5.c(x, F0);
                        if (x2 != null && x2 != x) {
                            lr5Var = lr5.c(x2, F0);
                        }
                        imageReceiver.Y(b, "g", c, str, lr5Var, tg4.p(str, "_b"), e97Var.I1, F0.size, null, e97Var, 0);
                        if (z2) {
                            imageReceiver.w0(false);
                        }
                    } else {
                        y((bf0) arrayList2.get(i), e97Var, pl.Z0(z3), false, this.I0[i], false);
                    }
                    i++;
                    r2 = 1;
                    z3 = false;
                }
                for (int i2 = 0; i2 < this.a0 && i2 < arrayList.size(); i2++) {
                    y(this.d[i2], (e97) arrayList.get(i2), pl.Z0(false), false, this.I0[i2], true);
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
        if (ag6.a0) {
            f4 = measuredWidth;
        } else {
            f4 = 0.0f;
        }
        view.setPivotX(f4);
        view.setPivotY(0.0f);
        view.setScaleX(f3);
        view.setScaleY(f3);
        if (ag6.a0) {
            f = (getMeasuredWidth() - f) - measuredWidth;
        }
        int floor = (int) Math.floor(f);
        int floor2 = (int) Math.floor(f2);
        view.layout(floor, floor2, measuredWidth + floor, measuredHeight + floor2);
        view.setTranslationX(f - floor);
        view.setTranslationY(f2 - floor2);
    }

    public void setHost(ec4 ec4Var) {
        this.P = ec4Var;
    }

    public void setMessage(e97 e97Var) {
        x(e97Var, null);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic4.v():void");
    }

    public final void w() {
        int i = 0;
        while (true) {
            dc4[] dc4VarArr = this.B0;
            if (i < dc4VarArr.length) {
                dc4 dc4Var = dc4VarArr[i];
                if (dc4Var != null) {
                    dc4Var.b.recycle();
                }
                dc4VarArr[i] = null;
                i++;
            } else {
                return;
            }
        }
    }

    public final void x(e97 e97Var, ArrayList arrayList) {
        TLObject X1;
        String str;
        int i;
        ah7 ah7Var;
        int v0;
        CharSequence charSequence;
        String P;
        TextView textView;
        String str2;
        int i2;
        TextView[] textViewArr;
        cc4[] cc4VarArr;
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
        this.Q = e97Var;
        TLRPC.Message message = e97Var.k;
        long B0 = e97.B0(message);
        int i8 = (B0 > 0L ? 1 : (B0 == 0L ? 0 : -1));
        int i9 = this.a;
        if (i8 < 0) {
            X1 = kh7.s1(i9).M0(Long.valueOf(-B0));
        } else {
            X1 = kh7.s1(i9).X1(Long.valueOf(B0));
        }
        pc0 pc0Var = new pc0((hvb) null);
        if (X1 instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) X1;
            pc0Var.p(chat);
            str = chat.title;
            i = ne2.F(chat);
        } else if (X1 instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) X1;
            pc0Var.q(user);
            str = bjc.r(user);
            i = bjc.f(user);
        } else {
            str = "";
            i = 0;
        }
        hvb hvbVar = this.b;
        if (i < 7) {
            v0 = lvb.v0(lvb.r8[i], hvbVar);
        } else {
            bh7 bh7Var = kh7.s1(i9).H3;
            if (bh7Var != null) {
                ah7Var = bh7Var.d(i);
            } else {
                ah7Var = null;
            }
            if (ah7Var != null) {
                v0 = ah7Var.e(0, hvbVar);
            } else {
                v0 = lvb.v0(lvb.r8[0], hvbVar);
            }
        }
        this.c0 = v0;
        this.c.g(X1, pc0Var);
        ArrayList arrayList5 = e97Var.a2;
        if (arrayList5 == null || arrayList5.isEmpty() || (charSequence = pl.x1(str, arrayList5, hvbVar)) == null) {
            charSequence = str;
        }
        TextView textView2 = this.h;
        textView2.setText(ux3.m(charSequence, textView2.getPaint().getFontMetricsInt(), false, null, 0));
        long j = message.date;
        long currentTimeMillis = (System.currentTimeMillis() / 1000) - j;
        if (currentTimeMillis >= 3600 && currentTimeMillis < 86400) {
            P = ag6.G((int) (currentTimeMillis / 3600), "ShortHoursAgo", new Object[0]);
        } else {
            P = ag6.P(j);
        }
        this.n.setText(P);
        int i10 = message.views;
        if (i10 > 0) {
            str2 = ag6.S(null, i10);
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
            arrayList4.add(e97Var);
        }
        this.R = arrayList4;
        ArrayList arrayList6 = this.O;
        arrayList6.clear();
        int size = arrayList4.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList4.get(i11);
            i11++;
            e97 e97Var2 = (e97) obj;
            if (o(e97Var2)) {
                arrayList6.add(e97Var2);
            }
        }
        i();
        v();
        d();
        g();
        this.a0 = 0;
        int i12 = 0;
        while (true) {
            textViewArr = this.e;
            if (i12 >= textViewArr.length) {
                break;
            }
            ac4 ac4Var = (ac4) textViewArr[i12];
            ac4Var.c(false, false);
            ac4Var.a = null;
            this.f[i12] = false;
            i12++;
        }
        int i13 = 0;
        while (true) {
            int size2 = arrayList4.size();
            cc4VarArr = this.d;
            if (i13 >= size2 || (i7 = this.a0) >= cc4VarArr.length) {
                break;
            }
            cc4 cc4Var = cc4VarArr[i7];
            cc4Var.setImageDrawable(null);
            if (y(cc4Var, (e97) arrayList4.get(i13), pl.M(72.0f), true, "72_72", false)) {
                textViewArr[this.a0].setText(E((e97) arrayList4.get(i13)));
                if (e97.L4(((e97) arrayList4.get(i13)).k) && !h((e97) arrayList4.get(i13))) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (cc4Var.H != z5) {
                    cc4Var.H = z5;
                    cc4Var.invalidate();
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
        for (int i14 = 0; i14 < cc4VarArr.length; i14++) {
            cc4 cc4Var2 = cc4VarArr[i14];
            if (i14 < this.a0) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            cc4Var2.setVisibility(i6);
            if (i14 >= this.a0) {
                cc4VarArr[i14].setImageDrawable(null);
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
            cc4 cc4Var3 = new cc4(getContext());
            cc4Var3.setRoundRadius(pl.M(10.0f));
            cc4Var3.getImageReceiver().l1 = (byte) 2;
            cc4Var3.getImageReceiver().h1 = new wb4(this);
            cc4Var3.setTag(Integer.valueOf(arrayList2.size()));
            arrayList2.add(cc4Var3);
            hd hdVar = this.L;
            hdVar.addView(cc4Var3);
            ac4 ac4Var2 = new ac4(getContext());
            z(ac4Var2, 12, lvb.G6);
            ac4Var2.setTextColor(-1);
            ac4Var2.setGravity(17);
            ac4Var2.setTag(Integer.valueOf(arrayList3.size()));
            arrayList3.add(ac4Var2);
            hdVar.addView(ac4Var2);
        }
        int i16 = 0;
        while (i16 < arrayList2.size()) {
            bf0 bf0Var = (bf0) arrayList2.get(i16);
            TextView textView5 = (TextView) arrayList3.get(i16);
            bf0Var.setImageDrawable(null);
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
            bf0Var.setVisibility(i3);
            if (z3) {
                str3 = E((e97) arrayList6.get(i16));
            } else {
                str3 = null;
            }
            ac4 ac4Var3 = (ac4) textView5;
            ac4Var3.c(false, false);
            ac4Var3.a = null;
            textView5.setText(str3);
            if (TextUtils.isEmpty(str3)) {
                i4 = 8;
            } else {
                i4 = 0;
            }
            textView5.setVisibility(i4);
            cc4 cc4Var4 = (cc4) bf0Var;
            if (z3 && e97.L4(((e97) arrayList6.get(i16)).k) && !h((e97) arrayList6.get(i16))) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (cc4Var4.H != z4) {
                cc4Var4.H = z4;
                cc4Var4.invalidate();
            }
            i16++;
            z6 = true;
        }
        pl.r(this.N0);
        setContentDescription(str + ", " + ((Object) textView.getText()) + ", " + ((Object) this.s.getText()));
        ec4 ec4Var = this.P;
        if (ec4Var != null) {
            gr7 gr7Var = (gr7) ec4Var;
            lr7 lr7Var = gr7Var.E3;
            ir7 ir7Var = (ir7) lr7Var.W.get(lr7.w1(gr7Var.n3, e97Var));
            if (ir7Var == null) {
                ir7Var = lr7Var.V;
            }
            this.d0 = Math.max(0.0f, Math.min(1.0f, ir7Var.a));
            gr7 gr7Var2 = (gr7) this.P;
            ir7 ir7Var2 = (ir7) gr7Var2.E3.X.get(lr7.w1(gr7Var2.n3, e97Var));
            if (ir7Var2 != null) {
                f = ir7Var2.a;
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
        jwb.X(textView, i2, this.b);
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
