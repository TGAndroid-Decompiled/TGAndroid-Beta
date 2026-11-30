package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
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
public final class ra4 extends FrameLayout implements iw5 {
    public static final int p0 = 0;
    public final zc E;
    public final ArrayList F;
    public final ArrayList G;
    public final ArrayList H;
    public oa4 I;
    public a77 J;
    public ArrayList K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public int P;
    public boolean Q;
    public int R;
    public float S;
    public float T;
    public float U;
    public int V;
    public int W;
    public final int a;
    public int a0;
    public final trb b;
    public int b0;
    public final de0 c;
    public int c0;
    public final de0[] d;
    public int d0;
    public final TextView[] e;
    public int[] e0;
    public final TextView f;
    public int[] f0;
    public String[] g0;
    public final TextView h;
    public float h0;
    public final Paint i0;
    public final TextPaint j0;
    public Drawable k0;
    public final ha4 l0;
    public boolean m0;
    public final TextView n;
    public boolean n0;
    public boolean o0;
    public final gm r;
    public final TextView s;
    public final b6 w;
    public final xa4 x;
    public final ka4 y;

    public ra4(int i, trb trbVar, Context context) {
        super(context);
        int i2;
        this.d = new de0[3];
        this.e = new TextView[2];
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.U = 1.0f;
        int i3 = 0;
        this.e0 = new int[0];
        this.f0 = new int[0];
        this.g0 = new String[0];
        this.i0 = new Paint(1);
        this.j0 = new TextPaint(1);
        this.l0 = new ha4(this, (byte) 0);
        this.a = i;
        this.b = trbVar;
        setWillNotDraw(false);
        de0 de0Var = new de0(context);
        this.c = de0Var;
        de0Var.setRoundRadius(hl.M(8.0f));
        addView(de0Var);
        int i4 = xrb.G6;
        TextView textView = new TextView(context);
        q(textView, 15, i4);
        this.f = textView;
        lq7.i(textView);
        textView.setTypeface(hl.o());
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView);
        int i5 = xrb.q9;
        TextView textView2 = new TextView(context);
        q(textView2, 13, i5);
        this.h = textView2;
        textView2.setSingleLine(true);
        addView(textView2);
        TextView textView3 = new TextView(context);
        q(textView3, 13, i5);
        this.n = textView3;
        textView3.setSingleLine(true);
        textView3.setCompoundDrawablePadding(hl.M(3.0f));
        Drawable mutate = context.getDrawable(2131232432).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(xrb.v0(i5, trbVar), PorterDuff.Mode.SRC_IN));
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        textView3.setCompoundDrawables(mutate, null, null, null);
        addView(textView3);
        gm gmVar = new gm(context);
        gmVar.setCacheType(26);
        q(gmVar, 15, xrb.g9);
        this.r = gmVar;
        lq7.i(gmVar);
        gmVar.setMaxLines(3);
        gmVar.setEllipsize(truncateAt);
        if (xd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        gmVar.setGravity(i2 | 48);
        addView(gmVar);
        b6 b6Var = new b6(context, (byte) 13);
        this.w = b6Var;
        final xa4 xa4Var = new xa4(context, trbVar);
        this.x = xa4Var;
        xa4Var.setMonoCopier(new ia4(this));
        xa4Var.setOnLinkPressListener(new u86(this) {
            public final ra4 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                a77 a77Var;
                boolean b;
                String url;
                byte b2 = r3;
                ra4 ra4Var = this.b;
                switch (b2) {
                    case 0:
                        oa4 oa4Var = ra4Var.I;
                        if (oa4Var != null && (a77Var = ra4Var.J) != null) {
                            if (!((ap7) oa4Var).Q1(a77Var, clickableSpan)) {
                                ((ap7) ra4Var.I).q3.f(xa4Var, ra4Var.J, ra4Var.K, clickableSpan, false);
                                return;
                            }
                            return;
                        }
                        clickableSpan.onClick(ra4Var.x);
                        return;
                    default:
                        if (ra4Var.I != null && ra4Var.J != null) {
                            xa4 xa4Var2 = xa4Var;
                            xa4Var2.performHapticFeedback(0);
                            oa4 oa4Var2 = ra4Var.I;
                            a77 a77Var2 = ra4Var.J;
                            ArrayList arrayList = ra4Var.K;
                            ap7 ap7Var = (ap7) oa4Var2;
                            ep7 ep7Var = ap7Var.v3;
                            cp7 cp7Var = (cp7) ep7Var.V.get(ep7.N0(ap7Var.n3, a77Var2));
                            if (cp7Var != null) {
                                b = cp7Var.b();
                            } else {
                                b = ep7Var.U.b();
                            }
                            if (!b) {
                                np7 np7Var = ap7Var.q3;
                                ep7 ep7Var2 = np7Var.a;
                                if (clickableSpan != null && ep7Var2.getParentActivity() != null) {
                                    if (clickableSpan instanceof hcc) {
                                        if (!np7Var.c(a77Var2, clickableSpan)) {
                                            np7Var.f(xa4Var2, a77Var2, arrayList, clickableSpan, true);
                                            return;
                                        }
                                        return;
                                    } else if (clickableSpan instanceof qp4) {
                                        qp4 qp4Var = (qp4) clickableSpan;
                                        np7Var.j(xa4Var2, a77Var2, arrayList, qp4Var, qp4Var.b);
                                        return;
                                    } else if (clickableSpan instanceof ecc) {
                                        String url2 = ((ecc) clickableSpan).getURL();
                                        if (url2 != null) {
                                            if (url2.startsWith("tel:")) {
                                                np7Var.l(xa4Var2, clickableSpan, url2.substring(4));
                                                return;
                                            } else if (url2.startsWith("tonaddress:")) {
                                                np7Var.m(xa4Var2, clickableSpan, url2.substring(11));
                                                return;
                                            } else if (url2.startsWith("card:")) {
                                                np7Var.i(xa4Var2, clickableSpan, url2.substring(5));
                                                return;
                                            } else if (!url2.startsWith("/") && !url2.startsWith("video") && !url2.startsWith("audio")) {
                                                if (url2.startsWith("@")) {
                                                    String substring = url2.substring(1);
                                                    dt1 d = np7Var.d(xa4Var2, clickableSpan);
                                                    TLObject c2 = np7Var.a().c2(substring);
                                                    rm1 rm1Var = new rm1(np7Var, d, xa4Var2, substring, clickableSpan, (byte) 7);
                                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ep7Var2.getCurrentAccount());
                                                    TL_account.checkUsername checkusername = new TL_account.checkUsername();
                                                    checkusername.username = substring;
                                                    d.b = new kt2(connectionsManager, connectionsManager.sendRequest(checkusername, new mn0(np7Var, c2, rm1Var, substring, connectionsManager, d, (byte) 3)), (byte) 2);
                                                    d.d();
                                                    return;
                                                }
                                                np7Var.k(xa4Var2, a77Var2, arrayList, clickableSpan, url2);
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        return;
                                    } else if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                        if (url.startsWith("tel:")) {
                                            np7Var.l(xa4Var2, clickableSpan, url.substring(4));
                                            return;
                                        } else {
                                            np7Var.k(xa4Var2, a77Var2, arrayList, clickableSpan, url);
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
        xa4Var.setOnLinkLongPressListener(new u86(this) {
            public final ra4 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                a77 a77Var;
                boolean b;
                String url;
                byte b2 = r3;
                ra4 ra4Var = this.b;
                switch (b2) {
                    case 0:
                        oa4 oa4Var = ra4Var.I;
                        if (oa4Var != null && (a77Var = ra4Var.J) != null) {
                            if (!((ap7) oa4Var).Q1(a77Var, clickableSpan)) {
                                ((ap7) ra4Var.I).q3.f(xa4Var, ra4Var.J, ra4Var.K, clickableSpan, false);
                                return;
                            }
                            return;
                        }
                        clickableSpan.onClick(ra4Var.x);
                        return;
                    default:
                        if (ra4Var.I != null && ra4Var.J != null) {
                            xa4 xa4Var2 = xa4Var;
                            xa4Var2.performHapticFeedback(0);
                            oa4 oa4Var2 = ra4Var.I;
                            a77 a77Var2 = ra4Var.J;
                            ArrayList arrayList = ra4Var.K;
                            ap7 ap7Var = (ap7) oa4Var2;
                            ep7 ep7Var = ap7Var.v3;
                            cp7 cp7Var = (cp7) ep7Var.V.get(ep7.N0(ap7Var.n3, a77Var2));
                            if (cp7Var != null) {
                                b = cp7Var.b();
                            } else {
                                b = ep7Var.U.b();
                            }
                            if (!b) {
                                np7 np7Var = ap7Var.q3;
                                ep7 ep7Var2 = np7Var.a;
                                if (clickableSpan != null && ep7Var2.getParentActivity() != null) {
                                    if (clickableSpan instanceof hcc) {
                                        if (!np7Var.c(a77Var2, clickableSpan)) {
                                            np7Var.f(xa4Var2, a77Var2, arrayList, clickableSpan, true);
                                            return;
                                        }
                                        return;
                                    } else if (clickableSpan instanceof qp4) {
                                        qp4 qp4Var = (qp4) clickableSpan;
                                        np7Var.j(xa4Var2, a77Var2, arrayList, qp4Var, qp4Var.b);
                                        return;
                                    } else if (clickableSpan instanceof ecc) {
                                        String url2 = ((ecc) clickableSpan).getURL();
                                        if (url2 != null) {
                                            if (url2.startsWith("tel:")) {
                                                np7Var.l(xa4Var2, clickableSpan, url2.substring(4));
                                                return;
                                            } else if (url2.startsWith("tonaddress:")) {
                                                np7Var.m(xa4Var2, clickableSpan, url2.substring(11));
                                                return;
                                            } else if (url2.startsWith("card:")) {
                                                np7Var.i(xa4Var2, clickableSpan, url2.substring(5));
                                                return;
                                            } else if (!url2.startsWith("/") && !url2.startsWith("video") && !url2.startsWith("audio")) {
                                                if (url2.startsWith("@")) {
                                                    String substring = url2.substring(1);
                                                    dt1 d = np7Var.d(xa4Var2, clickableSpan);
                                                    TLObject c2 = np7Var.a().c2(substring);
                                                    rm1 rm1Var = new rm1(np7Var, d, xa4Var2, substring, clickableSpan, (byte) 7);
                                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ep7Var2.getCurrentAccount());
                                                    TL_account.checkUsername checkusername = new TL_account.checkUsername();
                                                    checkusername.username = substring;
                                                    d.b = new kt2(connectionsManager, connectionsManager.sendRequest(checkusername, new mn0(np7Var, c2, rm1Var, substring, connectionsManager, d, (byte) 3)), (byte) 2);
                                                    d.d();
                                                    return;
                                                }
                                                np7Var.k(xa4Var2, a77Var2, arrayList, clickableSpan, url2);
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        return;
                                    } else if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                        if (url.startsWith("tel:")) {
                                            np7Var.l(xa4Var2, clickableSpan, url.substring(4));
                                            return;
                                        } else {
                                            np7Var.k(xa4Var2, a77Var2, arrayList, clickableSpan, url);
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
        xa4Var.setTextSize(16.0f);
        vsb.X(xa4Var, i4, trbVar);
        xa4Var.setLinkTextColor(xrb.v0(xrb.J6, trbVar));
        xa4Var.setIncludeFontPadding(false);
        xa4Var.setGravity((xd6.a0 ? 5 : 3) | 48);
        lq7.i(xa4Var);
        b6Var.addView(xa4Var);
        addView(b6Var);
        int i6 = xrb.n6;
        TextView textView4 = new TextView(context);
        q(textView4, 15, i6);
        this.s = textView4;
        textView4.setText(xd6.M0(2131745059, null));
        textView4.setSingleLine(true);
        addView(textView4);
        zc zcVar = new zc((byte) 20, context, this);
        this.E = zcVar;
        ka4 ka4Var = new ka4(context, (byte) 0);
        this.y = ka4Var;
        ka4Var.setHorizontalScrollBarEnabled(false);
        ka4Var.setLayoutDirection(0);
        ka4Var.addView(zcVar, new FrameLayout.LayoutParams(-2, -1));
        ka4Var.setVisibility(4);
        ka4Var.setOnScrollChangeListener(new dv(this, (byte) 1));
        addView(ka4Var);
        int i7 = 0;
        while (true) {
            de0[] de0VarArr = this.d;
            if (i7 >= de0VarArr.length) {
                break;
            }
            de0 de0Var2 = new de0(context);
            de0VarArr[i7] = de0Var2;
            de0Var2.setRoundRadius(hl.M(8.0f));
            de0Var2.getImageReceiver().l1 = (byte) 1;
            addView(de0Var2);
            i7++;
        }
        while (true) {
            TextView[] textViewArr = this.e;
            if (i3 < textViewArr.length) {
                la4 g = g(context);
                textViewArr[i3] = g;
                addView(g);
                i3++;
            } else {
                this.j0.setTextSize(hl.M(12.0f));
                this.j0.setTypeface(hl.o());
                this.j0.setColor(-1);
                return;
            }
        }
    }

    public static float b(a77 a77Var) {
        int i;
        int i2;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TLRPC.Document F0 = a77Var.F0();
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
            TLRPC.Photo m = m(a77Var);
            TLRPC.PhotoSize photoSize = null;
            if (m != null) {
                arrayList = m.sizes;
            } else if (F0 != null) {
                arrayList = F0.thumbs;
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                photoSize = zc4.x(arrayList, hl.Z0(false), false, null, false);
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

    public static int h() {
        float f;
        if (xd6.a0) {
            f = 14.0f;
        } else {
            f = 60.0f;
        }
        return hl.M(f);
    }

    public static boolean i(a77 a77Var) {
        if (a77Var.I1 != null) {
            return true;
        }
        TLRPC.Photo m = m(a77Var);
        if (m != null) {
            return !m.sizes.isEmpty();
        }
        TLRPC.Document F0 = a77Var.F0();
        if (F0 != null && !F0.thumbs.isEmpty()) {
            return true;
        }
        return false;
    }

    public static TLRPC.Photo m(a77 a77Var) {
        TLRPC.Photo photo;
        TLRPC.WebPage webPage;
        TLRPC.Message message = a77Var.k;
        if (message != null && message.rich_message != null) {
            return a77.C1(message);
        }
        TLRPC.MessageMedia n1 = a77.n1(message);
        if (n1 != null) {
            photo = n1.photo;
        } else {
            photo = null;
        }
        if (photo == null && n1 != null && (webPage = n1.webpage) != null) {
            return webPage.photo;
        }
        return photo;
    }

    public static float n(float f, float f2, float f3) {
        return Math.max(0.0f, Math.min(1.0f, (f - f2) / (f3 - f2)));
    }

    public static boolean p(defpackage.de0 r13, defpackage.a77 r14, int r15, boolean r16, java.lang.String r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ra4.p(de0, a77, int, boolean, java.lang.String, boolean):boolean");
    }

    public static String t(a77 a77Var) {
        TLRPC.Document F0 = a77Var.F0();
        if (a77.K4(a77Var.k) && F0 != null) {
            ArrayList<TLRPC.DocumentAttribute> arrayList = F0.attributes;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i);
                i++;
                TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                if (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo) {
                    return hl.h0((int) documentAttribute2.duration, false, false);
                }
            }
        }
        return null;
    }

    public static java.lang.CharSequence u(int r2, android.text.TextPaint r3, java.lang.CharSequence r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ra4.u(int, android.text.TextPaint, java.lang.CharSequence):java.lang.CharSequence");
    }

    public final void a(boolean z) {
        int M = hl.M(8.0f);
        de0[] de0VarArr = this.d;
        if (!z) {
            de0VarArr[0].getImageReceiver().r0(M, 0, 0, M);
            de0VarArr[1].getImageReceiver().r0(0, M, 0, 0);
            de0VarArr[2].getImageReceiver().r0(0, 0, M, 0);
            return;
        }
        for (de0 de0Var : de0VarArr) {
            de0Var.setRoundRadius(M);
        }
    }

    public final boolean c(a77 a77Var) {
        if (a77.K4(a77Var.k) && !a77Var.g4()) {
            boolean z = qia.a;
            if (oa6.e(1024) && !a77Var.x3() && !a77Var.t2()) {
                if (!a77Var.z0 && !a77Var.y0) {
                    if (a77Var.B() && yq3.q(this.a).d(a77Var)) {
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

    public final void d(Canvas canvas) {
        if (this.Q && !this.n0) {
            float V1 = hl.V1(this.S, hl.M(14.0f), hl.M(60.0f));
            if (xd6.a0) {
                canvas.drawLine(0.0f, getHeight() - 1, getWidth() - V1, getHeight() - 1, xrb.j0);
            } else {
                canvas.drawLine(V1, getHeight() - 1, getWidth(), getHeight() - 1, xrb.j0);
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float M;
        float f4 = this.h0;
        if (f4 == 0.0f) {
            super.dispatchDraw(canvas);
            d(canvas);
            return;
        }
        boolean z = xd6.a0;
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
        int i = xrb.Fi;
        trb trbVar = this.b;
        int v0 = xrb.v0(i, trbVar);
        Paint paint = this.i0;
        paint.setColor(v0);
        float f6 = height;
        canvas.drawRect(f2, 0.0f, f, f6, paint);
        if (this.k0 == null) {
            Drawable mutate = getContext().getDrawable(2131232455).mutate();
            this.k0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        String M0 = xd6.M0(2131747989, null);
        float f7 = 1.0f;
        float min = Math.min(1.0f, f4 / hl.M(88.0f));
        if (z) {
            f3 = 2.0f;
            M = width - (hl.M(88.0f) / 2.0f);
        } else {
            f3 = 2.0f;
            M = hl.M(88.0f) / 2.0f;
        }
        float f8 = f6 / f3;
        canvas.save();
        canvas.clipRect(f2, 0.0f, f, f6);
        float S1 = hl.S1(0.6f, 1.0f, min);
        if (min >= 1.0f) {
            f7 = 1.1f;
        }
        float f9 = S1 * f7;
        int M2 = hl.M(24.0f);
        canvas.save();
        canvas.scale(f9, f9, M, f8 - hl.M(8.0f));
        float f10 = M2 / f3;
        this.k0.setBounds((int) (M - f10), (int) ((f8 - hl.M(8.0f)) - f10), (int) (M + f10), (int) ((f8 - hl.M(8.0f)) + f10));
        int i2 = (int) (min * 255.0f);
        this.k0.setAlpha(i2);
        this.k0.draw(canvas);
        canvas.restore();
        TextPaint textPaint = this.j0;
        textPaint.setAlpha(i2);
        canvas.drawText(M0, M - (textPaint.measureText(M0) / f3), f8 + hl.M(18.0f), textPaint);
        canvas.restore();
        canvas.save();
        if (z) {
            f4 = -f4;
        }
        canvas.translate(f4, 0.0f);
        paint.setColor(xrb.v0(xrb.d6, trbVar));
        canvas.drawRect(0.0f, 0.0f, width, f6, paint);
        super.dispatchDraw(canvas);
        d(canvas);
        canvas.restore();
    }

    @Override
    public final void e(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final void f(Canvas canvas, float f) {
        this.n0 = true;
        draw(canvas);
        this.n0 = false;
    }

    public final la4 g(Context context) {
        ?? textView = new TextView(context);
        q(textView, 12, xrb.G6);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setPadding(hl.M(4.0f), 0, hl.M(4.0f), 0);
        textView.setBackground(xrb.b0(hl.M(4.0f), Integer.MIN_VALUE));
        return textView;
    }

    @Override
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public ArrayList<a77> getMedia() {
        return this.H;
    }

    public a77 getMessage() {
        return this.J;
    }

    public int getMorphHeight() {
        return Math.round(hl.V1(this.S, this.V, this.W));
    }

    public float getProgress() {
        return this.S;
    }

    public final boolean j(int i) {
        if (this.S >= 1.0f) {
            ArrayList arrayList = this.F;
            if (i < arrayList.size() && ((de0) arrayList.get(i)).getImageReceiver().C()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void k() {
        boolean z;
        int min;
        boolean z2;
        if (!this.N) {
            ArrayList arrayList = this.H;
            if (!arrayList.isEmpty()) {
                ?? r2 = 1;
                this.N = true;
                if (this.g0.length != arrayList.size()) {
                    this.g0 = new String[arrayList.size()];
                }
                boolean z3 = false;
                int i = 0;
                while (i < arrayList.size()) {
                    String[] strArr = this.g0;
                    Point point = hl.q;
                    strArr[i] = ((int) (Math.min(point.x, point.y) / hl.p)) + "_" + ((int) (min * 1.34f));
                    a77 a77Var = (a77) arrayList.get(i);
                    boolean c = c(a77Var);
                    ArrayList arrayList2 = this.F;
                    if (c) {
                        de0 de0Var = (de0) arrayList2.get(i);
                        String str = this.g0[i];
                        if (this.S >= 1.0f) {
                            z2 = r2;
                        } else {
                            z2 = z3;
                        }
                        TLRPC.Document F0 = a77Var.F0();
                        mp5 mp5Var = null;
                        TLRPC.PhotoSize x = zc4.x(F0.thumbs, hl.Z0(z3), z3, null, r2);
                        TLRPC.PhotoSize x2 = zc4.x(F0.thumbs, 40, z3, null, z3);
                        ImageReceiver imageReceiver = de0Var.getImageReceiver();
                        imageReceiver.x0 = r2;
                        imageReceiver.u0 = z2;
                        imageReceiver.M(r2);
                        mp5 b = mp5.b(F0);
                        mp5 c2 = mp5.c(x, F0);
                        if (x2 != null && x2 != x) {
                            mp5Var = mp5.c(x2, F0);
                        }
                        imageReceiver.Y(b, "g", c2, str, mp5Var, se4.p(str, "_b"), a77Var.I1, F0.size, null, a77Var, 0);
                        if (z2) {
                            imageReceiver.w0(false);
                        }
                    } else {
                        p((de0) arrayList2.get(i), a77Var, hl.Z0(z3), false, this.g0[i], false);
                    }
                    i++;
                    r2 = 1;
                    z3 = false;
                }
                for (int i2 = 0; i2 < this.P && i2 < arrayList.size(); i2++) {
                    p(this.d[i2], (a77) arrayList.get(i2), hl.Z0(false), false, this.g0[i2], true);
                }
                if (this.S >= 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                this.m0 = z;
                s();
            }
        }
    }

    public final void l(View view, float f, float f2, float f3) {
        float f4;
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (xd6.a0) {
            f4 = measuredWidth;
        } else {
            f4 = 0.0f;
        }
        view.setPivotX(f4);
        view.setPivotY(0.0f);
        view.setScaleX(f3);
        view.setScaleY(f3);
        if (xd6.a0) {
            f = (getMeasuredWidth() - f) - measuredWidth;
        }
        int floor = (int) Math.floor(f);
        int floor2 = (int) Math.floor(f2);
        view.layout(floor, floor2, measuredWidth + floor, measuredHeight + floor2);
        view.setTranslationX(f - floor);
        view.setTranslationY(f2 - floor2);
    }

    public final void o(defpackage.a77 r35, java.util.ArrayList r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ra4.o(a77, java.util.ArrayList):void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.N) {
            s();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hl.r(this.l0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float measuredWidth;
        int i5;
        int i6;
        boolean z2;
        float f;
        int i7;
        int i8;
        int M;
        boolean z3;
        int i9;
        int M2;
        int i10;
        float f2;
        float y;
        float f3;
        float f4;
        float f5;
        int measuredWidth2 = getMeasuredWidth();
        float f6 = this.S;
        boolean z4 = xd6.a0;
        int M3 = hl.M(18.0f);
        de0 de0Var = this.c;
        de0Var.setRoundRadius(M3);
        l(de0Var, hl.M(14.0f), hl.V1(f6, hl.M(10.0f), hl.M(12.0f)), hl.S1(16.0f, 36.0f, f6) / 36.0f);
        float f7 = 1.0f;
        float S1 = hl.S1(0.8666667f, 1.0f, this.S);
        TextView textView = this.f;
        textView.setTextColor(fn2.f(f6, xrb.v0(xrb.G6, this.b), this.R));
        l(textView, hl.V1(f6, hl.M(36.0f), hl.M(60.0f)), hl.V1(f6, hl.M(18.0f), hl.M(22.0f)) - ((textView.getMeasuredHeight() * S1) / 2.0f), S1);
        float M4 = hl.M(36.0f);
        View view = this.h;
        float S12 = hl.S1(M4 + (textView.getMeasuredWidth() * S1) + hl.M(6.0f), (measuredWidth2 - hl.M(14.0f)) - view.getMeasuredWidth(), f6);
        l(view, S12, hl.V1(f6, hl.M(18.0f), hl.M(22.0f)) - (view.getMeasuredHeight() / 2.0f), 1.0f);
        float S13 = hl.S1(0.7f, 1.0f, f6);
        float M5 = S12 - hl.M(10.0f);
        View view2 = this.n;
        l(view2, M5 - view2.getMeasuredWidth(), ((view.getMeasuredHeight() - view2.getMeasuredHeight()) / 2.0f) + (hl.V1(f6, hl.M(18.0f), hl.M(22.0f)) - (view.getMeasuredHeight() / 2.0f)), 1.0f);
        if (xd6.a0) {
            measuredWidth = 0.0f;
        } else {
            measuredWidth = view2.getMeasuredWidth();
        }
        view2.setPivotX(measuredWidth);
        view2.setPivotY(view2.getMeasuredHeight() / 2.0f);
        view2.setScaleX(S13);
        view2.setScaleY(S13);
        view2.setAlpha(f6);
        float V1 = hl.V1(f6, hl.M(14.0f), hl.M(60.0f));
        float V12 = hl.V1(f6, hl.M(31.0f), hl.M(36.0f));
        float n = n(f6, 0.0f, 0.6f);
        float n2 = n(f6, 0.3f, 1.0f);
        float S14 = hl.S1(1.0f, 1.0666667f, f6);
        View view3 = this.r;
        l(view3, V1, V12, S14);
        if (n < 1.0f) {
            i5 = 0;
        } else {
            i5 = 4;
        }
        view3.setVisibility(i5);
        view3.setAlpha((1.0f - n) * this.U);
        float S15 = hl.S1(0.875f, 1.0f, f6);
        View view4 = this.w;
        l(view4, V1, V12, S15);
        xa4 xa4Var = this.x;
        xa4Var.layout(0, 0, xa4Var.getMeasuredWidth(), xa4Var.getMeasuredHeight());
        view4.setAlpha(n2);
        if (this.M && n2 > 0.0f) {
            i6 = 0;
        } else {
            i6 = 4;
        }
        view4.setVisibility(i6);
        boolean z5 = true;
        if (this.c0 < this.b0) {
            z2 = true;
        } else {
            z2 = false;
        }
        float M6 = ((hl.M(4.0f) + view4.getMeasuredHeight()) * S15) + V12;
        View view5 = this.s;
        l(view5, V1, M6, 1.0f);
        if (z2) {
            f = (1.0f - this.T) * n2;
        } else {
            f = 0.0f;
        }
        view5.setAlpha(f);
        if (f > 0.0f) {
            i7 = 0;
        } else {
            i7 = 4;
        }
        view5.setVisibility(i7);
        if (z2) {
            i8 = Math.round((1.0f - this.T) * hl.M(24.0f));
        } else {
            i8 = 0;
        }
        int measuredHeight = view4.getMeasuredHeight() + i8;
        float f8 = 8.0f;
        if (this.M) {
            M = hl.M(8.0f) + hl.M(36.0f) + measuredHeight;
        } else {
            M = hl.M(40.0f);
        }
        ka4 ka4Var = this.y;
        ka4Var.layout(0, M, measuredWidth2, ka4Var.getMeasuredHeight() + M);
        int i11 = (f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1));
        if (i11 > 0 && !this.H.isEmpty()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            i9 = 0;
        } else {
            i9 = 4;
        }
        ka4Var.setVisibility(i9);
        if (z3) {
            k();
        }
        int i12 = 0;
        while (true) {
            ArrayList arrayList = this.F;
            if (i12 >= arrayList.size()) {
                break;
            }
            de0 de0Var2 = (de0) arrayList.get(i12);
            if (i12 < this.P) {
                if (j(i12)) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
            } else {
                f4 = f6;
            }
            de0Var2.setAlpha(f4);
            TextView textView2 = (TextView) this.G.get(i12);
            if (i12 < this.P) {
                f5 = n(f6, 0.6f, 1.0f);
            } else {
                f5 = f6;
            }
            textView2.setAlpha(f5);
            i12++;
        }
        int i13 = 3;
        if (i11 <= 0 && this.P >= 3) {
            z5 = false;
        }
        if (z5 != this.O) {
            this.O = z5;
            a(z5);
        }
        de0[] de0VarArr = this.d;
        if (i11 > 0) {
            int i14 = 0;
            while (i14 < this.P) {
                de0VarArr[i14].setRoundRadius(Math.round(hl.V1(f6, hl.M(f8), hl.M(10.0f))));
                i14++;
                f8 = 8.0f;
            }
        }
        int i15 = 2;
        if (z4) {
            i10 = hl.M(11.0f);
        } else {
            int M7 = measuredWidth2 - hl.M(11.0f);
            if (this.P == 2) {
                M2 = hl.M(100.0f);
            } else {
                M2 = hl.M(72.0f);
            }
            i10 = M7 - M2;
        }
        int M8 = hl.M(10.0f);
        int M9 = hl.M(72.0f);
        int D = tn8.D(2.0f, hl.M(72.0f), 2);
        int i16 = 0;
        while (true) {
            int i17 = this.P;
            f2 = f7;
            if (i16 >= i17) {
                break;
            }
            float f9 = M8;
            if (i17 >= i13) {
                if (i16 == 0) {
                    y = i10;
                } else {
                    y = (i10 + M9) - D;
                }
                if (i16 == i15) {
                    f9 = (M8 + M9) - D;
                }
            } else {
                y = jl9.y(52.0f, i16, i10);
            }
            if (i11 > 0 && i16 < this.e0.length) {
                y = hl.S1(y, (h() + this.e0[i16]) - ka4Var.getScrollX(), f6);
                f9 = hl.S1(f9, M, f6);
            }
            de0 de0Var3 = de0VarArr[i16];
            int round = Math.round(y);
            int round2 = Math.round(f9);
            de0Var3.layout(round, round2, de0Var3.getMeasuredWidth() + round, de0Var3.getMeasuredHeight() + round2);
            if (j(i16)) {
                f3 = 0.0f;
            } else {
                f3 = f2;
            }
            de0Var3.setAlpha(f3);
            i16++;
            f7 = f2;
            i13 = 3;
            i15 = 2;
        }
        int i18 = 0;
        while (true) {
            TextView[] textViewArr = this.e;
            if (i18 < textViewArr.length) {
                TextView textView3 = textViewArr[i18];
                de0 de0Var4 = de0VarArr[i18];
                int right = de0Var4.getRight() - hl.M(4.0f);
                int bottom = de0Var4.getBottom() - hl.M(4.0f);
                textView3.layout(right - textView3.getMeasuredWidth(), bottom - hl.M(16.0f), right, bottom);
                textView3.setAlpha(f2 - n(f6, 0.0f, 0.4f));
                i18++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z;
        int i7;
        int i8;
        int i9;
        int M2;
        TextView[] textViewArr;
        int M3;
        int M4;
        int M5;
        int[] iArr;
        int M6;
        int M7;
        int size = View.MeasureSpec.getSize(i);
        float f = this.S;
        if (this.L) {
            int M8 = hl.M(40.0f);
            if (this.P == 2) {
                M7 = hl.M(100.0f);
            } else {
                M7 = hl.M(72.0f);
            }
            M = M7 + M8;
        } else {
            M = hl.M(25.0f);
        }
        int i10 = size - M;
        TextView textView = this.h;
        int ceil = (int) Math.ceil(textView.getPaint().measureText(textView.getText().toString()));
        int i11 = 1073741824;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i10, 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(hl.M(57.0f), Integer.MIN_VALUE);
        gm gmVar = this.r;
        gmVar.measure(makeMeasureSpec, makeMeasureSpec2);
        this.a0 = Math.max(1, Math.min(3, gmVar.getLineCount()));
        gmVar.measure(View.MeasureSpec.makeMeasureSpec(i10, 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(this.a0 * 19), 1073741824));
        int D = tn8.D(2.0f, hl.M(72.0f), 2);
        int M9 = hl.M((this.a0 * 19) + 42);
        if (this.L) {
            i3 = hl.M(94.0f);
        } else {
            i3 = 0;
        }
        this.V = Math.max(M9, i3);
        int M10 = size - hl.M(74.0f);
        int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(M10, 1073741824);
        xa4 xa4Var = this.x;
        xa4Var.measure(makeMeasureSpec3, 0);
        if (this.M) {
            i4 = xa4Var.getMeasuredHeight();
        } else {
            i4 = 0;
        }
        this.b0 = i4;
        Layout layout = xa4Var.getLayout();
        if (layout != null && layout.getLineCount() > 10) {
            i5 = layout.getLineBottom(9);
        } else {
            i5 = this.b0;
        }
        this.c0 = i5;
        if (i5 < this.b0) {
            z = true;
        } else {
            z = false;
        }
        int round = Math.round(hl.V1(this.T, i5, i6));
        this.w.measure(View.MeasureSpec.makeMeasureSpec(M10, 1073741824), View.MeasureSpec.makeMeasureSpec(round, 1073741824));
        this.s.measure(0, View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), 1073741824));
        if (z) {
            i7 = Math.round((1.0f - this.T) * hl.M(24.0f));
        } else {
            i7 = 0;
        }
        ArrayList arrayList = this.H;
        int size2 = arrayList.size();
        if (this.e0.length != size2) {
            this.e0 = new int[size2];
            this.f0 = new int[size2];
        }
        if (size2 == 0) {
            this.d0 = 0;
            i8 = 0;
        } else if (size2 == 1) {
            float b = b((a77) arrayList.get(0));
            float f2 = M10;
            i8 = 0;
            float min = Math.min(f2 / b, Math.min(hl.M(420.0f), f2 * 1.25f));
            this.f0[0] = (int) Math.min(f2, b * min);
            this.d0 = (int) Math.max(min, hl.M(120.0f));
        } else {
            i8 = 0;
            float f3 = M10;
            this.d0 = (int) Math.min(hl.M(220.0f), 0.75f * f3);
            int i12 = 0;
            int i13 = 0;
            while (i12 < size2) {
                float b2 = b((a77) arrayList.get(i12));
                this.e0[i12] = i13;
                int[] iArr2 = this.f0;
                int i14 = i12;
                float f4 = this.d0;
                iArr2[i14] = (int) Math.min(f3, Math.max(f4 * 0.5f, Math.min(f4 * 1.6f, f4 * b2)));
                i13 = jl9.v(4.0f, this.f0[i14], i13);
                i12 = i14 + 1;
                size2 = size2;
                round = round;
                i11 = 1073741824;
            }
        }
        int i15 = round;
        int i16 = i11;
        this.y.measure(View.MeasureSpec.makeMeasureSpec(size, i16), View.MeasureSpec.makeMeasureSpec(this.d0, i16));
        int M11 = hl.M(36.0f);
        boolean z2 = this.M;
        if (z2) {
            i9 = i15 + i7;
        } else {
            i9 = i8;
        }
        int i17 = M11 + i9;
        if (this.d0 > 0) {
            int i18 = i15 + i7;
            if (z2) {
                M6 = hl.M(8.0f) + hl.M(36.0f) + i18;
            } else {
                M6 = hl.M(40.0f);
            }
            i17 = M6 + this.d0;
        }
        this.W = uv6.e(12.0f, i17, hl.M(60.0f));
        int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(hl.M(18.0f), 1073741824);
        TextView textView2 = this.n;
        int i19 = i8;
        textView2.measure(i19, makeMeasureSpec4);
        textView.measure(i19, View.MeasureSpec.makeMeasureSpec(hl.M(18.0f), 1073741824));
        if (textView2.getVisibility() == 8) {
            M2 = 0;
        } else {
            M2 = hl.M(10.0f) + textView2.getMeasuredWidth();
        }
        this.f.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (hl.V1(f, uv6.y(28.0f, i10, ceil), ((M10 - ceil) - M2) - hl.M(8.0f)) / hl.S1(0.8666667f, 1.0f, this.S))), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), 1073741824));
        this.c.measure(View.MeasureSpec.makeMeasureSpec(hl.M(36.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(36.0f), 1073741824));
        int i20 = 0;
        while (true) {
            de0[] de0VarArr = this.d;
            if (i20 >= de0VarArr.length) {
                break;
            }
            int i21 = this.P;
            if (i21 >= 3) {
                M4 = D;
            } else if (i21 == 2) {
                M4 = hl.M(48.0f);
            } else {
                M4 = hl.M(72.0f);
            }
            if (this.P >= 3 && i20 > 0) {
                M5 = D;
            } else {
                M5 = hl.M(72.0f);
            }
            if (i20 < this.P) {
                if (i20 < this.f0.length && f > 0.0f) {
                    M4 = Math.round(hl.V1(f, M4, iArr[i20]));
                    M5 = Math.round(hl.V1(f, M5, this.d0));
                }
            }
            de0VarArr[i20].measure(View.MeasureSpec.makeMeasureSpec(M4, 1073741824), View.MeasureSpec.makeMeasureSpec(M5, 1073741824));
            i20++;
        }
        for (TextView textView3 : this.e) {
            if (this.P == 2) {
                M3 = hl.M(40.0f);
            } else {
                M3 = hl.M(64.0f);
            }
            textView3.measure(View.MeasureSpec.makeMeasureSpec(M3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hl.M(16.0f), 1073741824));
        }
        setMeasuredDimension(size, Math.round(hl.V1(f, this.V, this.W)));
    }

    public final void q(TextView textView, int i, int i2) {
        textView.setTextSize(i);
        vsb.X(textView, i2, this.b);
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

    public final void r() {
        a77 a77Var;
        float f;
        boolean z;
        oa4 oa4Var = this.I;
        if (oa4Var != null && (a77Var = this.J) != null) {
            ap7 ap7Var = (ap7) oa4Var;
            ep7 ep7Var = ap7Var.v3;
            cp7 cp7Var = (cp7) ep7Var.V.get(ep7.N0(ap7Var.n3, a77Var));
            if (cp7Var == null) {
                cp7Var = ep7Var.U;
            }
            float f2 = cp7Var.a;
            ap7 ap7Var2 = (ap7) this.I;
            cp7 cp7Var2 = (cp7) ap7Var2.v3.W.get(ep7.N0(ap7Var2.n3, this.J));
            if (cp7Var2 != null) {
                f = cp7Var2.a;
            } else {
                f = 0.0f;
            }
            float max = Math.max(0.0f, Math.min(1.0f, f2));
            float max2 = Math.max(0.0f, Math.min(1.0f, f));
            if (this.S != max || this.T != max2) {
                this.S = max;
                this.T = max2;
                if (max >= 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.N && z != this.m0) {
                    this.m0 = z;
                    int i = 0;
                    while (true) {
                        ArrayList arrayList = this.H;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        ArrayList arrayList2 = this.F;
                        if (i >= arrayList2.size()) {
                            break;
                        }
                        if (a77.K4(((a77) arrayList.get(i)).k)) {
                            ImageReceiver imageReceiver = ((de0) arrayList2.get(i)).getImageReceiver();
                            imageReceiver.u0 = z;
                            if (z) {
                                imageReceiver.w0(false);
                            } else {
                                imageReceiver.x0();
                            }
                        }
                        i++;
                    }
                }
                requestLayout();
                invalidate();
            }
        }
    }

    public final void s() {
        int i;
        boolean z;
        ha4 ha4Var = this.l0;
        hl.r(ha4Var);
        if (isAttachedToWindow() && this.N) {
            int i2 = 0;
            boolean z2 = false;
            while (true) {
                ArrayList arrayList = this.H;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ArrayList arrayList2 = this.F;
                if (i2 >= arrayList2.size()) {
                    break;
                }
                if (a77.K4(((a77) arrayList.get(i2)).k)) {
                    lm m = ((de0) arrayList2.get(i2)).getImageReceiver().m();
                    if (m != null && (i = m.d[4]) > 0) {
                        int max = Math.max(0, (i - m.o()) / 1000);
                        la4 la4Var = (la4) this.G.get(i2);
                        String h0 = hl.h0(max, false, false);
                        if (!la4Var.a) {
                            la4Var.a = true;
                            Drawable mutate = la4Var.getContext().getResources().getDrawable(2131232823).mutate();
                            mutate.setBounds(0, 0, hl.M(14.0f), hl.M(14.0f));
                            la4Var.setCompoundDrawablePadding(hl.M(2.0f));
                            la4Var.setCompoundDrawables(mutate, null, null, null);
                        }
                        if (!TextUtils.equals(la4Var.getText(), h0)) {
                            float measureText = la4Var.getPaint().measureText(h0) + la4Var.getCompoundPaddingLeft() + la4Var.getCompoundPaddingRight();
                            if (la4Var.getWidth() > 0 && measureText <= la4Var.getWidth()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            la4Var.b = z;
                            la4Var.setText(h0);
                            la4Var.b = false;
                        }
                    }
                    z2 = true;
                }
                i2++;
            }
            if (z2) {
                hl.e3(ha4Var, 250L);
            }
        }
    }

    public void setHost(oa4 oa4Var) {
        this.I = oa4Var;
    }

    public void setMessage(a77 a77Var) {
        o(a77Var, null);
    }

    @Override
    public void setScrimHidden(boolean z) {
        if (this.o0 != z) {
            this.o0 = z;
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
    }
}
