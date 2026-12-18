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
public final class tg4 extends FrameLayout implements x56 {
    public static final int U0 = 0;
    public float A0;
    public float B0;
    public boolean C0;
    public final Rect D0;
    public final og4[] E0;
    public int F0;
    public int G0;
    public int H;
    public int H0;
    public String I;
    public int I0;
    public boolean J;
    public int[] J0;
    public final Drawable K;
    public int[] K0;
    public final b6 L;
    public String[] L0;
    public final ah4 M;
    public float M0;
    public final jg4 N;
    public final Paint N0;
    public final ld O;
    public final TextPaint O0;
    public final ArrayList P;
    public Drawable P0;
    public final ArrayList Q;
    public final gg4 Q0;
    public final ArrayList R;
    public boolean R0;
    public pg4 S;
    public boolean S0;
    public ug7 T;
    public boolean T0;
    public ArrayList U;
    public ArrayList V;
    public boolean W;
    public final int a;
    public boolean a0;
    public final f6c b;
    public boolean b0;
    public final xf0 c;
    public boolean c0;
    public final ng4[] d;
    public int d0;
    public final TextView[] e;
    public boolean e0;
    public final boolean[] f;
    public int f0;
    public float g0;
    public final TextView h;
    public float h0;
    public float i0;
    public int j0;
    public int k0;
    public int l0;
    public int m0;
    public final TextView n;
    public int n0;
    public float o0;
    public ValueAnimator p0;
    public float q0;
    public final TextView r;
    public float r0;
    public final bn s;
    public float s0;
    public float t0;
    public float u0;
    public float v0;
    public final TextView w;
    public float w0;
    public final sg4 x;
    public float x0;
    public final sg4 y;
    public float y0;
    public boolean z0;

    public tg4(int i, f6c f6cVar, Context context) {
        super(context);
        this.d = new ng4[3];
        this.e = new TextView[3];
        this.f = new boolean[3];
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.R = new ArrayList();
        this.i0 = 1.0f;
        this.o0 = 1.0f;
        this.D0 = new Rect();
        this.E0 = new og4[4];
        int i2 = 0;
        this.J0 = new int[0];
        this.K0 = new int[0];
        this.L0 = new String[0];
        this.N0 = new Paint(1);
        this.O0 = new TextPaint(1);
        this.Q0 = new gg4(this, (byte) 0);
        this.a = i;
        this.b = f6cVar;
        setWillNotDraw(false);
        xf0 xf0Var = new xf0(context);
        this.c = xf0Var;
        xf0Var.setRoundRadius(cm.M(8.0f));
        addView(xf0Var);
        int i3 = j6c.A6;
        TextView textView = new TextView(context);
        z(textView, 15, i3);
        this.h = textView;
        v18.i(textView);
        textView.setTypeface(cm.o());
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView);
        int i4 = j6c.k9;
        TextView textView2 = new TextView(context);
        z(textView2, 13, i4);
        this.n = textView2;
        textView2.setSingleLine(true);
        addView(textView2);
        TextView textView3 = new TextView(context);
        z(textView3, 13, i4);
        this.r = textView3;
        textView3.setSingleLine(true);
        textView3.setCompoundDrawablePadding(cm.M(3.0f));
        Drawable mutate = context.getDrawable(2131232438).mutate();
        this.K = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(j6c.u0(i4, f6cVar), PorterDuff.Mode.SRC_IN));
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        textView3.setCompoundDrawables(mutate, null, null, null);
        addView(textView3);
        sg4 sg4Var = new sg4(i4, f6cVar, context);
        this.x = sg4Var;
        sg4Var.setSingleLine(true);
        sg4Var.setEllipsize(truncateAt);
        addView(sg4Var);
        sg4 sg4Var2 = new sg4(j6c.s6, f6cVar, context);
        this.y = sg4Var2;
        sg4Var2.setMaxLines(2);
        sg4Var2.setEllipsize(truncateAt);
        int i5 = j6c.D6;
        sg4Var2.setLinkTextColor(j6c.u0(i5, f6cVar));
        addView(sg4Var2);
        bn bnVar = new bn(context);
        bnVar.setCacheType(26);
        z(bnVar, 15, j6c.a9);
        this.s = bnVar;
        v18.i(bnVar);
        bnVar.setMaxLines(3);
        bnVar.setEllipsize(truncateAt);
        bnVar.setGravity(8388659);
        addView(bnVar);
        b6 b6Var = new b6(context, (byte) 13);
        this.L = b6Var;
        final ah4 ah4Var = new ah4(context, f6cVar);
        this.M = ah4Var;
        ah4Var.setMonoCopier(new hg4(this));
        ah4Var.setOnLinkPressListener(new li6(this) {
            public final tg4 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                ug7 ug7Var;
                boolean b;
                String url;
                byte b2 = r3;
                tg4 tg4Var = this.b;
                switch (b2) {
                    case 0:
                        pg4 pg4Var = tg4Var.S;
                        if (pg4Var != null && (ug7Var = tg4Var.T) != null) {
                            if (!((kz7) pg4Var).X1(ug7Var, clickableSpan)) {
                                ((kz7) tg4Var.S).v3.f(ah4Var, tg4Var.T, tg4Var.U, clickableSpan, false);
                                return;
                            }
                            return;
                        }
                        clickableSpan.onClick(tg4Var.M);
                        return;
                    default:
                        if (tg4Var.S != null && tg4Var.T != null) {
                            ah4 ah4Var2 = ah4Var;
                            ah4Var2.performHapticFeedback(0);
                            pg4 pg4Var2 = tg4Var.S;
                            ug7 ug7Var2 = tg4Var.T;
                            ArrayList arrayList = tg4Var.U;
                            kz7 kz7Var = (kz7) pg4Var2;
                            pz7 pz7Var = kz7Var.I3;
                            mz7 mz7Var = (mz7) pz7Var.Z.get(pz7.K1(kz7Var.r3, ug7Var2));
                            if (mz7Var != null) {
                                b = mz7Var.b();
                            } else {
                                b = pz7Var.Y.b();
                            }
                            if (!b) {
                                e08 e08Var = kz7Var.v3;
                                pz7 pz7Var2 = e08Var.a;
                                if (clickableSpan != null && pz7Var2.getParentActivity() != null) {
                                    if (clickableSpan instanceof grc) {
                                        if (!e08Var.c(ug7Var2, clickableSpan)) {
                                            e08Var.f(ah4Var2, ug7Var2, arrayList, clickableSpan, true);
                                            return;
                                        }
                                        return;
                                    } else if (clickableSpan instanceof hw4) {
                                        hw4 hw4Var = (hw4) clickableSpan;
                                        e08Var.j(ah4Var2, ug7Var2, arrayList, hw4Var, hw4Var.b);
                                        return;
                                    } else if (clickableSpan instanceof drc) {
                                        String url2 = ((drc) clickableSpan).getURL();
                                        if (url2 != null) {
                                            if (url2.startsWith("tel:")) {
                                                e08Var.l(ah4Var2, clickableSpan, url2.substring(4));
                                                return;
                                            } else if (url2.startsWith("tonaddress:")) {
                                                e08Var.m(ah4Var2, clickableSpan, url2.substring(11));
                                                return;
                                            } else if (url2.startsWith("card:")) {
                                                e08Var.i(ah4Var2, clickableSpan, url2.substring(5));
                                                return;
                                            } else if (!url2.startsWith("/") && !url2.startsWith("video") && !url2.startsWith("audio")) {
                                                if (url2.startsWith("@")) {
                                                    String substring = url2.substring(1);
                                                    zu1 d = e08Var.d(ah4Var2, clickableSpan);
                                                    TLObject c2 = e08Var.a().c2(substring);
                                                    so1 so1Var = new so1(e08Var, d, ah4Var2, substring, clickableSpan, (byte) 7);
                                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(pz7Var2.getCurrentAccount());
                                                    TL_account.checkUsername checkusername = new TL_account.checkUsername();
                                                    checkusername.username = substring;
                                                    d.b = new ww2(connectionsManager, connectionsManager.sendRequest(checkusername, new lp0(e08Var, c2, so1Var, substring, connectionsManager, d, (byte) 3)), (byte) 2);
                                                    d.d();
                                                    return;
                                                }
                                                e08Var.k(ah4Var2, ug7Var2, arrayList, clickableSpan, url2);
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        return;
                                    } else if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                        if (url.startsWith("tel:")) {
                                            e08Var.l(ah4Var2, clickableSpan, url.substring(4));
                                            return;
                                        } else {
                                            e08Var.k(ah4Var2, ug7Var2, arrayList, clickableSpan, url);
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
        ah4Var.setOnLinkLongPressListener(new li6(this) {
            public final tg4 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                ug7 ug7Var;
                boolean b;
                String url;
                byte b2 = r3;
                tg4 tg4Var = this.b;
                switch (b2) {
                    case 0:
                        pg4 pg4Var = tg4Var.S;
                        if (pg4Var != null && (ug7Var = tg4Var.T) != null) {
                            if (!((kz7) pg4Var).X1(ug7Var, clickableSpan)) {
                                ((kz7) tg4Var.S).v3.f(ah4Var, tg4Var.T, tg4Var.U, clickableSpan, false);
                                return;
                            }
                            return;
                        }
                        clickableSpan.onClick(tg4Var.M);
                        return;
                    default:
                        if (tg4Var.S != null && tg4Var.T != null) {
                            ah4 ah4Var2 = ah4Var;
                            ah4Var2.performHapticFeedback(0);
                            pg4 pg4Var2 = tg4Var.S;
                            ug7 ug7Var2 = tg4Var.T;
                            ArrayList arrayList = tg4Var.U;
                            kz7 kz7Var = (kz7) pg4Var2;
                            pz7 pz7Var = kz7Var.I3;
                            mz7 mz7Var = (mz7) pz7Var.Z.get(pz7.K1(kz7Var.r3, ug7Var2));
                            if (mz7Var != null) {
                                b = mz7Var.b();
                            } else {
                                b = pz7Var.Y.b();
                            }
                            if (!b) {
                                e08 e08Var = kz7Var.v3;
                                pz7 pz7Var2 = e08Var.a;
                                if (clickableSpan != null && pz7Var2.getParentActivity() != null) {
                                    if (clickableSpan instanceof grc) {
                                        if (!e08Var.c(ug7Var2, clickableSpan)) {
                                            e08Var.f(ah4Var2, ug7Var2, arrayList, clickableSpan, true);
                                            return;
                                        }
                                        return;
                                    } else if (clickableSpan instanceof hw4) {
                                        hw4 hw4Var = (hw4) clickableSpan;
                                        e08Var.j(ah4Var2, ug7Var2, arrayList, hw4Var, hw4Var.b);
                                        return;
                                    } else if (clickableSpan instanceof drc) {
                                        String url2 = ((drc) clickableSpan).getURL();
                                        if (url2 != null) {
                                            if (url2.startsWith("tel:")) {
                                                e08Var.l(ah4Var2, clickableSpan, url2.substring(4));
                                                return;
                                            } else if (url2.startsWith("tonaddress:")) {
                                                e08Var.m(ah4Var2, clickableSpan, url2.substring(11));
                                                return;
                                            } else if (url2.startsWith("card:")) {
                                                e08Var.i(ah4Var2, clickableSpan, url2.substring(5));
                                                return;
                                            } else if (!url2.startsWith("/") && !url2.startsWith("video") && !url2.startsWith("audio")) {
                                                if (url2.startsWith("@")) {
                                                    String substring = url2.substring(1);
                                                    zu1 d = e08Var.d(ah4Var2, clickableSpan);
                                                    TLObject c2 = e08Var.a().c2(substring);
                                                    so1 so1Var = new so1(e08Var, d, ah4Var2, substring, clickableSpan, (byte) 7);
                                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(pz7Var2.getCurrentAccount());
                                                    TL_account.checkUsername checkusername = new TL_account.checkUsername();
                                                    checkusername.username = substring;
                                                    d.b = new ww2(connectionsManager, connectionsManager.sendRequest(checkusername, new lp0(e08Var, c2, so1Var, substring, connectionsManager, d, (byte) 3)), (byte) 2);
                                                    d.d();
                                                    return;
                                                }
                                                e08Var.k(ah4Var2, ug7Var2, arrayList, clickableSpan, url2);
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        return;
                                    } else if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                        if (url.startsWith("tel:")) {
                                            e08Var.l(ah4Var2, clickableSpan, url.substring(4));
                                            return;
                                        } else {
                                            e08Var.k(ah4Var2, ug7Var2, arrayList, clickableSpan, url);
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
        ah4Var.setTextSize(1, hwa.S0);
        m7c.X(ah4Var, i3, f6cVar);
        ah4Var.setLinkTextColor(j6c.u0(i5, f6cVar));
        ah4Var.setIncludeFontPadding(false);
        ah4Var.setGravity(8388659);
        v18.i(ah4Var);
        b6Var.addView(ah4Var);
        addView(b6Var);
        int i6 = j6c.h6;
        TextView textView4 = new TextView(context);
        z(textView4, 15, i6);
        this.w = textView4;
        textView4.setText(on6.M0(2131744937, null));
        textView4.setSingleLine(true);
        addView(textView4);
        ld ldVar = new ld((byte) 20, context, this);
        this.O = ldVar;
        jg4 jg4Var = new jg4(context, (byte) 0);
        this.N = jg4Var;
        jg4Var.setHorizontalScrollBarEnabled(false);
        jg4Var.setLayoutDirection(0);
        jg4Var.addView(ldVar, new FrameLayout.LayoutParams(-2, -1));
        jg4Var.setVisibility(4);
        jg4Var.setOnScrollChangeListener(new cw(this, (byte) 1));
        addView(jg4Var);
        int i7 = 0;
        while (true) {
            ng4[] ng4VarArr = this.d;
            if (i7 >= ng4VarArr.length) {
                break;
            }
            ng4 ng4Var = new ng4(context);
            ng4VarArr[i7] = ng4Var;
            ng4Var.setRoundRadius(cm.M(8.0f));
            ng4Var.getImageReceiver().n1 = (byte) 1;
            addView(ng4Var);
            i7++;
        }
        while (true) {
            TextView[] textViewArr = this.e;
            if (i2 < textViewArr.length) {
                TextView lg4Var = new lg4(context);
                z(lg4Var, 12, j6c.A6);
                lg4Var.setTextColor(-1);
                lg4Var.setGravity(17);
                textViewArr[i2] = lg4Var;
                addView(lg4Var);
                i2++;
            } else {
                this.O0.setTextSize(cm.M(12.0f));
                this.O0.setTypeface(cm.o());
                this.O0.setColor(-1);
                a();
                return;
            }
        }
    }

    public static String E(ug7 ug7Var) {
        TLRPC.Document F0 = ug7Var.F0();
        if (ug7.Q4(ug7Var.k) && F0 != null) {
            ArrayList<TLRPC.DocumentAttribute> arrayList = F0.attributes;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i);
                i++;
                TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                if (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo) {
                    return cm.h0((int) documentAttribute2.duration, false, false);
                }
            }
        }
        return null;
    }

    public static java.lang.CharSequence F(int r2, android.text.TextPaint r3, java.lang.CharSequence r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tg4.F(int, android.text.TextPaint, java.lang.CharSequence):java.lang.CharSequence");
    }

    public static SpannableStringBuilder G(CharSequence charSequence, TextPaint textPaint, float f, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("￼ ");
        mq2 mq2Var = new mq2(2131232422, 0);
        mq2Var.c(Math.round(textPaint.getTextSize() * 1.15f));
        mq2Var.s = f;
        if (i != 0) {
            mq2Var.y = i;
        }
        spannableStringBuilder.setSpan(mq2Var, 0, 1, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    public static float c(ug7 ug7Var) {
        int i;
        int i2;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TLRPC.Document F0 = ug7Var.F0();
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
            TLRPC.Photo s = s(ug7Var);
            TLRPC.PhotoSize photoSize = null;
            if (s != null) {
                arrayList = s.sizes;
            } else if (F0 != null) {
                arrayList = F0.thumbs;
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                photoSize = kj4.x(arrayList, cm.a1(false), false, null, false);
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
        return cm.M(hwa.S0 + 44);
    }

    public static int n() {
        if (on6.a0) {
            return cm.M(14.0f);
        }
        return l();
    }

    public static boolean o(ug7 ug7Var) {
        if (ug7Var.I1 != null) {
            return true;
        }
        TLRPC.Photo s = s(ug7Var);
        if (s != null) {
            return !s.sizes.isEmpty();
        }
        TLRPC.Document F0 = ug7Var.F0();
        if (F0 != null && !F0.thumbs.isEmpty()) {
            return true;
        }
        return false;
    }

    public static TLRPC.Photo s(ug7 ug7Var) {
        TLRPC.Photo photo;
        TLRPC.WebPage webPage;
        TLRPC.Message message = ug7Var.k;
        if (message != null && message.rich_message != null) {
            return ug7.D1(message);
        }
        TLRPC.MessageMedia o1 = ug7.o1(message);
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
        return Math.max(11, hwa.S0 - 1);
    }

    public static float u(float f, float f2, float f3) {
        return Math.max(0.0f, Math.min(1.0f, (f - f2) / (f3 - f2)));
    }

    public static boolean y(defpackage.xf0 r13, defpackage.ug7 r14, int r15, boolean r16, java.lang.String r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tg4.y(xf0, ug7, int, boolean, java.lang.String, boolean):boolean");
    }

    public final float A(float f, float f2) {
        float f3 = this.o0;
        if (f3 >= 1.0f) {
            return f2;
        }
        return cm.U1(f, f2, f3);
    }

    public final void B() {
        ug7 ug7Var;
        float f;
        boolean z;
        pg4 pg4Var = this.S;
        if (pg4Var != null && (ug7Var = this.T) != null) {
            kz7 kz7Var = (kz7) pg4Var;
            pz7 pz7Var = kz7Var.I3;
            mz7 mz7Var = (mz7) pz7Var.Z.get(pz7.K1(kz7Var.r3, ug7Var));
            if (mz7Var == null) {
                mz7Var = pz7Var.Y;
            }
            float f2 = mz7Var.a;
            kz7 kz7Var2 = (kz7) this.S;
            mz7 mz7Var2 = (mz7) kz7Var2.I3.a0.get(pz7.K1(kz7Var2.r3, this.T));
            if (mz7Var2 != null) {
                f = mz7Var2.a;
            } else {
                f = 0.0f;
            }
            float max = Math.max(0.0f, Math.min(1.0f, f2));
            float max2 = Math.max(0.0f, Math.min(1.0f, f));
            if (this.g0 != max || this.h0 != max2) {
                this.g0 = max;
                this.h0 = max2;
                if (max >= 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.b0 && z != this.R0) {
                    this.R0 = z;
                    int i = 0;
                    while (true) {
                        ArrayList arrayList = this.R;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        ArrayList arrayList2 = this.P;
                        if (i >= arrayList2.size()) {
                            break;
                        }
                        if (ug7.Q4(((ug7) arrayList.get(i)).k)) {
                            ImageReceiver imageReceiver = ((xf0) arrayList2.get(i)).getImageReceiver();
                            imageReceiver.x0 = z;
                            if (z) {
                                imageReceiver.v0(false);
                            } else {
                                imageReceiver.w0();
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
        gg4 gg4Var = this.Q0;
        cm.r(gg4Var);
        if (isAttachedToWindow() && this.b0 && this.R0) {
            int i2 = 0;
            boolean z = false;
            while (true) {
                ArrayList arrayList = this.R;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ArrayList arrayList2 = this.P;
                if (i2 >= arrayList2.size()) {
                    break;
                }
                if (ug7.Q4(((ug7) arrayList.get(i2)).k)) {
                    gn l = ((xf0) arrayList2.get(i2)).getImageReceiver().l();
                    if (l != null && (i = l.d[4]) > 0) {
                        ((lg4) this.Q.get(i2)).d(cm.h0(Math.max(0, (i - l.o()) / 1000), false, false));
                    }
                    z = true;
                }
                i2++;
            }
            if (z) {
                cm.g3(gg4Var, 250L);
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
        i83 i83Var;
        if (this.T != null) {
            int i = this.H;
            String str = this.I;
            boolean z8 = this.J;
            v();
            if (i == this.H && TextUtils.equals(str, this.I) && z8 == this.J) {
                return;
            }
            boolean z9 = false;
            if (z8 != this.J) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z && isAttachedToWindow() && isLaidOut() && getHeight() > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            sg4 sg4Var = this.y;
            sg4 sg4Var2 = this.x;
            if (z3) {
                this.q0 = this.u0;
                this.r0 = this.v0;
                this.s0 = this.w0;
                this.t0 = this.x0;
                this.B0 = A(this.B0, this.A0);
                w();
                og4[] og4VarArr = this.E0;
                if (z2) {
                    og4VarArr[0] = og4.a(this.s);
                    og4 a = og4.a(this.L);
                    og4VarArr[1] = a;
                    if (a != null) {
                        a.c = true;
                    }
                }
                og4VarArr[2] = og4.a(sg4Var2);
                og4VarArr[3] = og4.a(sg4Var);
            }
            if (sg4Var.getVisibility() == 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (sg4Var2.getVisibility() == 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z2) {
                e();
            }
            g();
            if (z3 && !z4 && sg4Var.getVisibility() == 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.z0 = z6;
            if (z3 && !z5 && sg4Var2.getVisibility() == 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            this.C0 = z7;
            if (!z3) {
                i();
                requestLayout();
                return;
            }
            ValueAnimator valueAnimator = this.p0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.o0 = 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.p0 = ofFloat;
            ofFloat.addUpdateListener(new h12(this, (byte) 29));
            this.p0.addListener(new bk2(this, (byte) 23));
            if (this.z0 || this.C0) {
                z9 = true;
            }
            ValueAnimator valueAnimator2 = this.p0;
            if (z9) {
                j = 380;
            } else {
                j = 320;
            }
            valueAnimator2.setDuration(j);
            ValueAnimator valueAnimator3 = this.p0;
            if (z9) {
                i83Var = i83.f;
            } else {
                i83Var = i83.h;
            }
            valueAnimator3.setInterpolator(i83Var);
            this.p0.start();
            requestLayout();
        }
    }

    public final void a() {
        int i = this.I0;
        int i2 = hwa.S0;
        if (i == i2) {
            return;
        }
        this.I0 = i2;
        float f = (((i2 * 2.0f) + 13.0f) / 3.0f) * 0.8666667f;
        this.h.setTextSize(1, y40.A(i2, 2.0f, 13.0f, 3.0f));
        this.n.setTextSize(1, f);
        TextView textView = this.r;
        textView.setTextSize(1, f);
        float f2 = f / 13.0f;
        Drawable drawable = this.K;
        drawable.setBounds(0, 0, Math.round(drawable.getIntrinsicWidth() * f2), Math.round(drawable.getIntrinsicHeight() * f2));
        textView.setCompoundDrawables(drawable, null, null, null);
        this.s.setTextSize(1, t());
        this.M.setTextSize(1, hwa.S0);
        this.w.setTextSize(1, t());
        this.x.setTextSize(1, f);
        this.y.setTextSize(1, hwa.S0 - 1);
    }

    public final void b(boolean z) {
        int M = cm.M(8.0f);
        ng4[] ng4VarArr = this.d;
        if (!z) {
            ng4VarArr[0].getImageReceiver().q0(M, 0, 0, M);
            ng4VarArr[1].getImageReceiver().q0(0, M, 0, 0);
            ng4VarArr[2].getImageReceiver().q0(0, 0, M, 0);
            return;
        }
        for (ng4 ng4Var : ng4VarArr) {
            ng4Var.setRoundRadius(M);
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
        float f4 = this.M0;
        if (f4 == 0.0f) {
            super.dispatchDraw(canvas);
            k(canvas);
            j(canvas);
            return;
        }
        boolean z = on6.a0;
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
        int i = j6c.xi;
        f6c f6cVar = this.b;
        int u0 = j6c.u0(i, f6cVar);
        Paint paint = this.N0;
        paint.setColor(u0);
        float f6 = height;
        canvas.drawRect(f2, 0.0f, f, f6, paint);
        if (this.P0 == null) {
            Drawable mutate = getContext().getDrawable(2131232464).mutate();
            this.P0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        String M0 = on6.M0(2131747918, null);
        float f7 = 1.0f;
        float min = Math.min(1.0f, f4 / cm.M(88.0f));
        if (z) {
            f3 = 2.0f;
            M = width - (cm.M(88.0f) / 2.0f);
        } else {
            f3 = 2.0f;
            M = cm.M(88.0f) / 2.0f;
        }
        float f8 = f6 / f3;
        canvas.save();
        canvas.clipRect(f2, 0.0f, f, f6);
        float U1 = cm.U1(0.6f, 1.0f, min);
        if (min >= 1.0f) {
            f7 = 1.1f;
        }
        float f9 = U1 * f7;
        int M2 = cm.M(24.0f);
        canvas.save();
        canvas.scale(f9, f9, M, f8 - cm.M(8.0f));
        float f10 = M2 / f3;
        this.P0.setBounds((int) (M - f10), (int) ((f8 - cm.M(8.0f)) - f10), (int) (M + f10), (int) ((f8 - cm.M(8.0f)) + f10));
        int i2 = (int) (min * 255.0f);
        this.P0.setAlpha(i2);
        this.P0.draw(canvas);
        canvas.restore();
        TextPaint textPaint = this.O0;
        textPaint.setAlpha(i2);
        canvas.drawText(M0, M - (textPaint.measureText(M0) / f3), f8 + cm.M(18.0f), textPaint);
        canvas.restore();
        canvas.save();
        if (z) {
            f4 = -f4;
        }
        canvas.translate(f4, 0.0f);
        paint.setColor(j6c.u0(j6c.X5, f6cVar));
        canvas.drawRect(0.0f, 0.0f, width, f6, paint);
        super.dispatchDraw(canvas);
        k(canvas);
        j(canvas);
        canvas.restore();
    }

    public final void e() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tg4.e():void");
    }

    @Override
    public final void f(Canvas canvas, float f) {
        this.S0 = true;
        draw(canvas);
        this.S0 = false;
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tg4.g():void");
    }

    @Override
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public ArrayList<ug7> getMedia() {
        return this.R;
    }

    public ug7 getMessage() {
        return this.T;
    }

    public int getMorphHeight() {
        return Math.round(cm.X1(this.g0, this.j0, this.k0));
    }

    public float getProgress() {
        return this.g0;
    }

    public float getShowMoreBottom() {
        TextView textView = this.w;
        return (textView.getScaleY() * textView.getMeasuredHeight()) + textView.getY();
    }

    public final boolean h(ug7 ug7Var) {
        if (ug7.Q4(ug7Var.k) && !ug7Var.l4()) {
            boolean z = hwa.a;
            if (fk6.e(1024) && !ug7Var.C3() && !ug7Var.x2()) {
                if (!ug7Var.z0 && !ug7Var.y0) {
                    if (ug7Var.B() && bw3.q(this.a).d(ug7Var)) {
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
        ValueAnimator valueAnimator = this.p0;
        if (valueAnimator != null) {
            this.p0 = null;
            valueAnimator.cancel();
        }
        this.o0 = 1.0f;
        this.z0 = false;
        this.C0 = false;
        w();
    }

    public final void j(Canvas canvas) {
        if (this.e0 && !this.S0) {
            float X1 = cm.X1(this.g0, cm.M(14.0f), l());
            if (on6.a0) {
                canvas.drawLine(0.0f, getHeight() - 1, getWidth() - X1, getHeight() - 1, j6c.h0);
            } else {
                canvas.drawLine(X1, getHeight() - 1, getWidth(), getHeight() - 1, j6c.h0);
            }
        }
    }

    public final void k(Canvas canvas) {
        og4[] og4VarArr;
        if (this.o0 < 1.0f) {
            for (og4 og4Var : this.E0) {
                if (og4Var != null) {
                    Paint paint = og4Var.d;
                    Bitmap bitmap = og4Var.b;
                    View view = og4Var.a;
                    if (og4Var.e > 0.0f && !bitmap.isRecycled()) {
                        canvas.save();
                        canvas.translate(view.getLeft(), view.getTop());
                        canvas.concat(view.getMatrix());
                        paint.setAlpha((int) (Math.min(1.0f, og4Var.e) * 255.0f));
                        if (og4Var.c) {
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
        float f = this.o0;
        if (f >= 1.0f || this.E0[i] == null) {
            return 1.0f;
        }
        return f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        D(false);
        if (this.b0) {
            C();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i();
        cm.r(this.Q0);
    }

    @Override
    public final void onLayout(boolean r23, int r24, int r25, int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tg4.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        int M2;
        float M3;
        float M4;
        bn bnVar;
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
        float f = this.g0;
        if (this.W) {
            int M10 = cm.M(40.0f);
            if (this.d0 == 2) {
                M9 = cm.M(100.0f);
            } else {
                M9 = cm.M(72.0f);
            }
            M = M9 + M10;
        } else {
            M = cm.M(25.0f);
        }
        int i9 = size - M;
        int l = (size - l()) - cm.M(14.0f);
        TextView textView = this.n;
        int ceil = (int) Math.ceil(textView.getPaint().measureText(textView.getText().toString()));
        TextView textView2 = this.r;
        textView2.measure(0, 0);
        textView.measure(0, 0);
        if (textView2.getVisibility() == 8) {
            M2 = 0;
        } else {
            M2 = cm.M(10.0f) + textView2.getMeasuredWidth();
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(cm.M(140.0f), Integer.MIN_VALUE);
        sg4 sg4Var = this.x;
        sg4Var.measure(makeMeasureSpec, 0);
        float f2 = this.t0;
        if (sg4Var.getVisibility() == 8) {
            M3 = 0.0f;
        } else {
            M3 = cm.M(6.0f) + sg4Var.getMeasuredWidth();
        }
        this.x0 = A(f2, M3);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (cm.X1(f, ny6.y(Math.round(((((hwa.S0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f) + 12, i9, ceil) - Math.round(this.x0), ((l - ceil) - M2) - cm.M(8.0f)) / cm.U1(0.8666667f, 1.0f, this.g0))), Integer.MIN_VALUE);
        TextView textView3 = this.h;
        textView3.measure(makeMeasureSpec2, 0);
        this.l0 = cm.M(5.0f) + cm.M(10.0f) + Math.max(cm.M(Math.round(((((hwa.S0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f)), Math.max(textView.getMeasuredHeight(), Math.round(textView3.getMeasuredHeight() * 0.8666667f)));
        this.m0 = cm.M(4.0f) + cm.M(12.0f) + Math.max(cm.M(20.0f), Math.max(textView3.getMeasuredHeight(), Math.max(textView.getMeasuredHeight(), textView2.getMeasuredHeight())));
        int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(l, Integer.MIN_VALUE);
        sg4 sg4Var2 = this.y;
        sg4Var2.measure(makeMeasureSpec3, 0);
        if (sg4Var2.getVisibility() == 8) {
            M4 = 0.0f;
        } else {
            M4 = cm.M(6.0f) + sg4Var2.getMeasuredHeight();
        }
        this.y0 = M4;
        float A = A(this.s0, M4);
        this.w0 = A;
        int i10 = this.m0;
        this.n0 = i10;
        this.m0 = Math.round(A) + i10;
        int i11 = 1073741824;
        this.s.measure(View.MeasureSpec.makeMeasureSpec(i9, 1073741824), 0);
        this.u0 = A(this.q0, bnVar.getMeasuredHeight());
        int E = wz8.E(2.0f, cm.M(72.0f), 2);
        int M11 = cm.M(11.0f) + Math.round(this.u0) + this.l0;
        if (this.W) {
            i3 = cm.M(94.0f);
        } else {
            i3 = 0;
        }
        this.j0 = Math.max(M11, i3);
        int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(l, 1073741824);
        ah4 ah4Var = this.M;
        ah4Var.measure(makeMeasureSpec4, 0);
        if (this.a0) {
            i4 = ah4Var.getMeasuredHeight();
        } else {
            i4 = 0;
        }
        this.F0 = i4;
        Layout layout = ah4Var.getLayout();
        if (layout != null && layout.getLineCount() > 10) {
            i5 = layout.getLineBottom(9);
        } else {
            i5 = this.F0;
        }
        this.G0 = i5;
        if (i5 < this.F0) {
            z = true;
        } else {
            z = false;
        }
        float A2 = A(this.r0, Math.round(cm.X1(this.h0, i5, i6)));
        this.v0 = A2;
        int round = Math.round(A2);
        this.L.measure(View.MeasureSpec.makeMeasureSpec(l, 1073741824), View.MeasureSpec.makeMeasureSpec(round, 1073741824));
        TextView textView4 = this.w;
        textView4.measure(0, 0);
        int M12 = cm.M(4.0f) + Math.max(cm.M(20.0f), textView4.getMeasuredHeight());
        if (z) {
            i7 = Math.round((1.0f - this.h0) * M12);
        } else {
            i7 = 0;
        }
        ArrayList arrayList = this.R;
        int size2 = arrayList.size();
        if (this.J0.length != size2) {
            this.J0 = new int[size2];
            this.K0 = new int[size2];
        }
        if (size2 == 0) {
            this.H0 = 0;
        } else if (size2 == 1) {
            float c = c((ug7) arrayList.get(0));
            float f3 = l;
            float min = Math.min(f3 / c, Math.min(cm.M(420.0f), 1.25f * f3));
            this.K0[0] = (int) Math.min(f3, c * min);
            this.H0 = (int) Math.max(min, cm.M(120.0f));
        } else {
            float f4 = l;
            this.H0 = (int) Math.min(cm.M(220.0f), 0.75f * f4);
            int i12 = 0;
            int i13 = 0;
            while (i12 < size2) {
                float c2 = c((ug7) arrayList.get(i12));
                this.J0[i12] = i13;
                int[] iArr2 = this.K0;
                float f5 = this.H0;
                iArr2[i12] = (int) Math.min(f4, Math.max(f5 * 0.5f, Math.min(f5 * 1.6f, f5 * c2)));
                i13 = le9.w(4.0f, this.K0[i12], i13);
                i12++;
                i11 = 1073741824;
            }
        }
        int i14 = i11;
        this.N.measure(View.MeasureSpec.makeMeasureSpec(size, i14), View.MeasureSpec.makeMeasureSpec(this.H0, i14));
        int i15 = this.m0;
        boolean z2 = this.a0;
        if (z2) {
            i8 = round + i7;
        } else {
            i8 = 0;
        }
        int i16 = i8 + i15;
        if (this.H0 > 0) {
            int i17 = round + i7;
            if (z2) {
                i15 += i17;
                M8 = cm.M(8.0f);
            } else {
                M8 = cm.M(4.0f);
            }
            i16 = M8 + i15 + this.H0;
        }
        this.k0 = ny6.c(12.0f, i16, cm.M(hwa.S0 + 44));
        int M13 = cm.M(hwa.S0 + 20);
        this.c.measure(View.MeasureSpec.makeMeasureSpec(M13, 1073741824), View.MeasureSpec.makeMeasureSpec(M13, 1073741824));
        int i18 = 0;
        while (true) {
            ng4[] ng4VarArr = this.d;
            if (i18 >= ng4VarArr.length) {
                break;
            }
            int i19 = this.d0;
            if (i19 >= 3) {
                M6 = E;
            } else if (i19 == 2) {
                M6 = cm.M(48.0f);
            } else {
                M6 = cm.M(72.0f);
            }
            if (this.d0 >= 3 && i18 > 0) {
                M7 = E;
            } else {
                M7 = cm.M(72.0f);
            }
            if (i18 < this.d0) {
                if (i18 < this.K0.length && f > 0.0f) {
                    M6 = Math.round(cm.X1(f, M6, iArr[i18]));
                    M7 = Math.round(cm.X1(f, M7, this.H0));
                }
            }
            ng4VarArr[i18].measure(View.MeasureSpec.makeMeasureSpec(M6, 1073741824), View.MeasureSpec.makeMeasureSpec(M7, 1073741824));
            i18++;
        }
        for (TextView textView5 : this.e) {
            if (this.d0 == 2) {
                M5 = cm.M(40.0f);
            } else {
                M5 = cm.M(64.0f);
            }
            textView5.measure(View.MeasureSpec.makeMeasureSpec(M5, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cm.M(16.0f), 1073741824));
        }
        setMeasuredDimension(size, Math.round(cm.X1(f, this.j0, this.k0)));
    }

    public final boolean p(int i) {
        if (this.g0 >= 1.0f) {
            ArrayList arrayList = this.P;
            if (i < arrayList.size() && ((xf0) arrayList.get(i)).getImageReceiver().B()) {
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
        if (!this.b0) {
            ArrayList arrayList = this.R;
            if (!arrayList.isEmpty()) {
                ?? r2 = 1;
                this.b0 = true;
                if (this.L0.length != arrayList.size()) {
                    this.L0 = new String[arrayList.size()];
                }
                boolean z3 = false;
                int i = 0;
                while (i < arrayList.size()) {
                    String[] strArr = this.L0;
                    Point point = cm.q;
                    strArr[i] = ((int) (Math.min(point.x, point.y) / cm.p)) + "_" + ((int) (min * 1.34f));
                    ug7 ug7Var = (ug7) arrayList.get(i);
                    boolean h = h(ug7Var);
                    ArrayList arrayList2 = this.P;
                    if (h) {
                        xf0 xf0Var = (xf0) arrayList2.get(i);
                        String str = this.L0[i];
                        if (this.g0 >= 1.0f) {
                            z2 = r2;
                        } else {
                            z2 = z3;
                        }
                        TLRPC.Document F0 = ug7Var.F0();
                        qy5 qy5Var = null;
                        TLRPC.PhotoSize x = kj4.x(F0.thumbs, cm.a1(z3), z3, null, r2);
                        TLRPC.PhotoSize x2 = kj4.x(F0.thumbs, 40, z3, null, z3);
                        ImageReceiver imageReceiver = xf0Var.getImageReceiver();
                        imageReceiver.A0 = r2;
                        imageReceiver.x0 = z2;
                        imageReceiver.L(r2);
                        qy5 b = qy5.b(F0);
                        qy5 c = qy5.c(x, F0);
                        if (x2 != null && x2 != x) {
                            qy5Var = qy5.c(x2, F0);
                        }
                        imageReceiver.X(b, "g", c, str, qy5Var, nk4.q(str, "_b"), ug7Var.I1, F0.size, null, ug7Var, 0);
                        if (z2) {
                            imageReceiver.v0(false);
                        }
                    } else {
                        y((xf0) arrayList2.get(i), ug7Var, cm.a1(z3), false, this.L0[i], false);
                    }
                    i++;
                    r2 = 1;
                    z3 = false;
                }
                for (int i2 = 0; i2 < this.d0 && i2 < arrayList.size(); i2++) {
                    y(this.d[i2], (ug7) arrayList.get(i2), cm.a1(false), false, this.L0[i2], true);
                }
                if (this.g0 >= 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                this.R0 = z;
                C();
            }
        }
    }

    public final void r(View view, float f, float f2, float f3) {
        float f4;
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (on6.a0) {
            f4 = measuredWidth;
        } else {
            f4 = 0.0f;
        }
        view.setPivotX(f4);
        view.setPivotY(0.0f);
        view.setScaleX(f3);
        view.setScaleY(f3);
        if (on6.a0) {
            f = (getMeasuredWidth() - f) - measuredWidth;
        }
        int floor = (int) Math.floor(f);
        int floor2 = (int) Math.floor(f2);
        view.layout(floor, floor2, measuredWidth + floor, measuredHeight + floor2);
        view.setTranslationX(f - floor);
        view.setTranslationY(f2 - floor2);
    }

    public void setHost(pg4 pg4Var) {
        this.S = pg4Var;
    }

    public void setMessage(ug7 ug7Var) {
        x(ug7Var, null);
    }

    @Override
    public void setScrimHidden(boolean z) {
        if (this.T0 != z) {
            this.T0 = z;
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
    }

    public final void v() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tg4.v():void");
    }

    public final void w() {
        int i = 0;
        while (true) {
            og4[] og4VarArr = this.E0;
            if (i < og4VarArr.length) {
                og4 og4Var = og4VarArr[i];
                if (og4Var != null) {
                    og4Var.b.recycle();
                }
                og4VarArr[i] = null;
                i++;
            } else {
                return;
            }
        }
    }

    public final void x(ug7 ug7Var, ArrayList arrayList) {
        TLObject X1;
        String str;
        int i;
        uo7 uo7Var;
        int u0;
        CharSequence charSequence;
        String P;
        TextView textView;
        String str2;
        int i2;
        TextView[] textViewArr;
        ng4[] ng4VarArr;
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
        this.T = ug7Var;
        TLRPC.Message message = ug7Var.k;
        long B0 = ug7.B0(message);
        int i8 = (B0 > 0L ? 1 : (B0 == 0L ? 0 : -1));
        int i9 = this.a;
        if (i8 < 0) {
            X1 = ep7.s1(i9).M0(Long.valueOf(-B0));
        } else {
            X1 = ep7.s1(i9).X1(Long.valueOf(B0));
        }
        ld0 ld0Var = new ld0((f6c) null);
        if (X1 instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) X1;
            ld0Var.p(chat);
            str = chat.title;
            i = dg2.F(chat);
        } else if (X1 instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) X1;
            ld0Var.q(user);
            str = muc.r(user);
            i = muc.f(user);
        } else {
            str = "";
            i = 0;
        }
        f6c f6cVar = this.b;
        if (i < 7) {
            u0 = j6c.u0(j6c.l8[i], f6cVar);
        } else {
            vo7 vo7Var = ep7.s1(i9).K3;
            if (vo7Var != null) {
                uo7Var = vo7Var.d(i);
            } else {
                uo7Var = null;
            }
            if (uo7Var != null) {
                u0 = uo7Var.e(0, f6cVar);
            } else {
                u0 = j6c.u0(j6c.l8[0], f6cVar);
            }
        }
        this.f0 = u0;
        this.c.g(X1, ld0Var);
        ArrayList arrayList5 = ug7Var.a2;
        if (arrayList5 == null || arrayList5.isEmpty() || (charSequence = cm.y1(str, arrayList5, f6cVar)) == null) {
            charSequence = str;
        }
        TextView textView2 = this.h;
        textView2.setText(m14.m(charSequence, textView2.getPaint().getFontMetricsInt(), false, null, 0));
        long j = message.date;
        long currentTimeMillis = (System.currentTimeMillis() / 1000) - j;
        if (currentTimeMillis >= 3600 && currentTimeMillis < 86400) {
            P = on6.G((int) (currentTimeMillis / 3600), "ShortHoursAgo", new Object[0]);
        } else {
            P = on6.P(j);
        }
        this.n.setText(P);
        int i10 = message.views;
        if (i10 > 0) {
            str2 = on6.S(null, i10);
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
        this.V = arrayList4;
        boolean z6 = true;
        if (arrayList4 == null || arrayList4.size() <= 1) {
            arrayList4 = new ArrayList(1);
            arrayList4.add(ug7Var);
        }
        this.U = arrayList4;
        ArrayList arrayList6 = this.R;
        arrayList6.clear();
        int size = arrayList4.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList4.get(i11);
            i11++;
            ug7 ug7Var2 = (ug7) obj;
            if (o(ug7Var2)) {
                arrayList6.add(ug7Var2);
            }
        }
        i();
        v();
        e();
        g();
        this.d0 = 0;
        int i12 = 0;
        while (true) {
            textViewArr = this.e;
            if (i12 >= textViewArr.length) {
                break;
            }
            lg4 lg4Var = (lg4) textViewArr[i12];
            lg4Var.c(false, false);
            lg4Var.a = null;
            this.f[i12] = false;
            i12++;
        }
        int i13 = 0;
        while (true) {
            int size2 = arrayList4.size();
            ng4VarArr = this.d;
            if (i13 >= size2 || (i7 = this.d0) >= ng4VarArr.length) {
                break;
            }
            ng4 ng4Var = ng4VarArr[i7];
            ng4Var.setImageDrawable(null);
            if (y(ng4Var, (ug7) arrayList4.get(i13), cm.M(72.0f), true, "72_72", false)) {
                textViewArr[this.d0].setText(E((ug7) arrayList4.get(i13)));
                if (ug7.Q4(((ug7) arrayList4.get(i13)).k) && !h((ug7) arrayList4.get(i13))) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (ng4Var.K != z5) {
                    ng4Var.K = z5;
                    ng4Var.invalidate();
                }
                this.d0++;
            }
            i13++;
        }
        if (this.d0 > 0) {
            z = true;
        } else {
            z = false;
        }
        this.W = z;
        for (int i14 = 0; i14 < ng4VarArr.length; i14++) {
            ng4 ng4Var2 = ng4VarArr[i14];
            if (i14 < this.d0) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            ng4Var2.setVisibility(i6);
            if (i14 >= this.d0) {
                ng4VarArr[i14].setImageDrawable(null);
            }
        }
        if (this.d0 < 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c0 = z2;
        b(z2);
        for (int i15 = 0; i15 < textViewArr.length; i15++) {
            TextView textView4 = textViewArr[i15];
            if (i15 < this.d0 && !TextUtils.isEmpty(textView4.getText())) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            textView4.setVisibility(i5);
        }
        this.b0 = false;
        this.N.scrollTo(0, 0);
        while (true) {
            arrayList2 = this.P;
            int size3 = arrayList2.size();
            int size4 = arrayList6.size();
            arrayList3 = this.Q;
            if (size3 >= size4) {
                break;
            }
            ng4 ng4Var3 = new ng4(getContext());
            ng4Var3.setRoundRadius(cm.M(10.0f));
            ng4Var3.getImageReceiver().n1 = (byte) 2;
            ng4Var3.getImageReceiver().k1 = new hg4(this);
            ng4Var3.setTag(Integer.valueOf(arrayList2.size()));
            arrayList2.add(ng4Var3);
            ld ldVar = this.O;
            ldVar.addView(ng4Var3);
            lg4 lg4Var2 = new lg4(getContext());
            z(lg4Var2, 12, j6c.A6);
            lg4Var2.setTextColor(-1);
            lg4Var2.setGravity(17);
            lg4Var2.setTag(Integer.valueOf(arrayList3.size()));
            arrayList3.add(lg4Var2);
            ldVar.addView(lg4Var2);
        }
        int i16 = 0;
        while (i16 < arrayList2.size()) {
            xf0 xf0Var = (xf0) arrayList2.get(i16);
            TextView textView5 = (TextView) arrayList3.get(i16);
            xf0Var.setImageDrawable(null);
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
            xf0Var.setVisibility(i3);
            if (z3) {
                str3 = E((ug7) arrayList6.get(i16));
            } else {
                str3 = null;
            }
            lg4 lg4Var3 = (lg4) textView5;
            lg4Var3.c(false, false);
            lg4Var3.a = null;
            textView5.setText(str3);
            if (TextUtils.isEmpty(str3)) {
                i4 = 8;
            } else {
                i4 = 0;
            }
            textView5.setVisibility(i4);
            ng4 ng4Var4 = (ng4) xf0Var;
            if (z3 && ug7.Q4(((ug7) arrayList6.get(i16)).k) && !h((ug7) arrayList6.get(i16))) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (ng4Var4.K != z4) {
                ng4Var4.K = z4;
                ng4Var4.invalidate();
            }
            i16++;
            z6 = true;
        }
        cm.r(this.Q0);
        setContentDescription(str + ", " + ((Object) textView.getText()) + ", " + ((Object) this.s.getText()));
        pg4 pg4Var = this.S;
        if (pg4Var != null) {
            kz7 kz7Var = (kz7) pg4Var;
            pz7 pz7Var = kz7Var.I3;
            mz7 mz7Var = (mz7) pz7Var.Z.get(pz7.K1(kz7Var.r3, ug7Var));
            if (mz7Var == null) {
                mz7Var = pz7Var.Y;
            }
            this.g0 = Math.max(0.0f, Math.min(1.0f, mz7Var.a));
            kz7 kz7Var2 = (kz7) this.S;
            mz7 mz7Var2 = (mz7) kz7Var2.I3.a0.get(pz7.K1(kz7Var2.r3, ug7Var));
            if (mz7Var2 != null) {
                f = mz7Var2.a;
            } else {
                f = 0.0f;
            }
            this.h0 = Math.max(0.0f, Math.min(1.0f, f));
        }
        if (this.g0 > 0.0f) {
            q();
        }
        requestLayout();
    }

    public final void z(TextView textView, int i, int i2) {
        textView.setTextSize(1, i);
        m7c.X(textView, i2, this.b);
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
