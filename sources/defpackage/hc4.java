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
public final class hc4 extends FrameLayout implements by5 {
    public static final int s0 = 0;
    public final ac4 E;
    public final gd F;
    public final ArrayList G;
    public final ArrayList H;
    public final ArrayList I;
    public ec4 J;
    public t87 K;
    public ArrayList L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public int Q;
    public boolean R;
    public int S;
    public float T;
    public float U;
    public float V;
    public int W;
    public final int a;
    public int a0;
    public final stb b;
    public int b0;
    public final af0 c;
    public int c0;
    public final af0[] d;
    public int d0;
    public final TextView[] e;
    public int e0;
    public final TextView f;
    public int f0;
    public int g0;
    public final TextView h;
    public int[] h0;
    public int[] i0;
    public String[] j0;
    public float k0;
    public final Paint l0;
    public final TextPaint m0;
    public final TextView n;
    public Drawable n0;
    public final xb4 o0;
    public boolean p0;
    public boolean q0;
    public final nm r;
    public boolean r0;
    public final TextView s;
    public final Drawable w;
    public final b6 x;
    public final nc4 y;

    public hc4(int i, stb stbVar, Context context) {
        super(context);
        this.d = new af0[3];
        this.e = new TextView[2];
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.V = 1.0f;
        int i2 = 0;
        this.h0 = new int[0];
        this.i0 = new int[0];
        this.j0 = new String[0];
        this.l0 = new Paint(1);
        this.m0 = new TextPaint(1);
        this.o0 = new xb4(this, (byte) 0);
        this.a = i;
        this.b = stbVar;
        setWillNotDraw(false);
        af0 af0Var = new af0(context);
        this.c = af0Var;
        af0Var.setRoundRadius(ol.M(8.0f));
        addView(af0Var);
        int i3 = xtb.G6;
        TextView textView = new TextView(context);
        t(textView, 15, i3);
        this.f = textView;
        es7.i(textView);
        textView.setTypeface(ol.o());
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView);
        int i4 = xtb.q9;
        TextView textView2 = new TextView(context);
        t(textView2, 13, i4);
        this.h = textView2;
        textView2.setSingleLine(true);
        addView(textView2);
        TextView textView3 = new TextView(context);
        t(textView3, 13, i4);
        this.n = textView3;
        textView3.setSingleLine(true);
        textView3.setCompoundDrawablePadding(ol.M(3.0f));
        Drawable mutate = context.getDrawable(2131232432).mutate();
        this.w = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(xtb.v0(i4, stbVar), PorterDuff.Mode.SRC_IN));
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        textView3.setCompoundDrawables(mutate, null, null, null);
        addView(textView3);
        nm nmVar = new nm(context);
        nmVar.setCacheType(26);
        t(nmVar, 15, xtb.g9);
        this.r = nmVar;
        es7.i(nmVar);
        nmVar.setMaxLines(3);
        nmVar.setEllipsize(truncateAt);
        nmVar.setGravity(8388659);
        addView(nmVar);
        b6 b6Var = new b6(context, (byte) 13);
        this.x = b6Var;
        final nc4 nc4Var = new nc4(context, stbVar);
        this.y = nc4Var;
        nc4Var.setMonoCopier(new yb4(this));
        nc4Var.setOnLinkPressListener(new ma6(this) {
            public final hc4 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                t87 t87Var;
                boolean b;
                String url;
                byte b2 = r3;
                hc4 hc4Var = this.b;
                switch (b2) {
                    case 0:
                        ec4 ec4Var = hc4Var.J;
                        if (ec4Var != null && (t87Var = hc4Var.K) != null) {
                            if (!((tq7) ec4Var).U1(t87Var, clickableSpan)) {
                                ((tq7) hc4Var.J).q3.f(nc4Var, hc4Var.K, hc4Var.L, clickableSpan, false);
                                return;
                            }
                            return;
                        }
                        clickableSpan.onClick(hc4Var.y);
                        return;
                    default:
                        if (hc4Var.J != null && hc4Var.K != null) {
                            nc4 nc4Var2 = nc4Var;
                            nc4Var2.performHapticFeedback(0);
                            ec4 ec4Var2 = hc4Var.J;
                            t87 t87Var2 = hc4Var.K;
                            ArrayList arrayList = hc4Var.L;
                            tq7 tq7Var = (tq7) ec4Var2;
                            xq7 xq7Var = tq7Var.v3;
                            vq7 vq7Var = (vq7) xq7Var.W.get(xq7.a1(tq7Var.n3, t87Var2));
                            if (vq7Var != null) {
                                b = vq7Var.b();
                            } else {
                                b = xq7Var.V.b();
                            }
                            if (!b) {
                                gr7 gr7Var = tq7Var.q3;
                                xq7 xq7Var2 = gr7Var.a;
                                if (clickableSpan != null && xq7Var2.getParentActivity() != null) {
                                    if (clickableSpan instanceof jec) {
                                        if (!gr7Var.c(t87Var2, clickableSpan)) {
                                            gr7Var.f(nc4Var2, t87Var2, arrayList, clickableSpan, true);
                                            return;
                                        }
                                        return;
                                    } else if (clickableSpan instanceof gr4) {
                                        gr4 gr4Var = (gr4) clickableSpan;
                                        gr7Var.j(nc4Var2, t87Var2, arrayList, gr4Var, gr4Var.b);
                                        return;
                                    } else if (clickableSpan instanceof gec) {
                                        String url2 = ((gec) clickableSpan).getURL();
                                        if (url2 != null) {
                                            if (url2.startsWith("tel:")) {
                                                gr7Var.l(nc4Var2, clickableSpan, url2.substring(4));
                                                return;
                                            } else if (url2.startsWith("tonaddress:")) {
                                                gr7Var.m(nc4Var2, clickableSpan, url2.substring(11));
                                                return;
                                            } else if (url2.startsWith("card:")) {
                                                gr7Var.i(nc4Var2, clickableSpan, url2.substring(5));
                                                return;
                                            } else if (!url2.startsWith("/") && !url2.startsWith("video") && !url2.startsWith("audio")) {
                                                if (url2.startsWith("@")) {
                                                    String substring = url2.substring(1);
                                                    cu1 d = gr7Var.d(nc4Var2, clickableSpan);
                                                    TLObject c2 = gr7Var.a().c2(substring);
                                                    qn1 qn1Var = new qn1(gr7Var, d, nc4Var2, substring, clickableSpan, (byte) 7);
                                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(xq7Var2.getCurrentAccount());
                                                    TL_account.checkUsername checkusername = new TL_account.checkUsername();
                                                    checkusername.username = substring;
                                                    d.b = new wu2(connectionsManager, connectionsManager.sendRequest(checkusername, new jo0(gr7Var, c2, qn1Var, substring, connectionsManager, d, (byte) 3)), (byte) 2);
                                                    d.d();
                                                    return;
                                                }
                                                gr7Var.k(nc4Var2, t87Var2, arrayList, clickableSpan, url2);
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        return;
                                    } else if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                        if (url.startsWith("tel:")) {
                                            gr7Var.l(nc4Var2, clickableSpan, url.substring(4));
                                            return;
                                        } else {
                                            gr7Var.k(nc4Var2, t87Var2, arrayList, clickableSpan, url);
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
        nc4Var.setOnLinkLongPressListener(new ma6(this) {
            public final hc4 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                t87 t87Var;
                boolean b;
                String url;
                byte b2 = r3;
                hc4 hc4Var = this.b;
                switch (b2) {
                    case 0:
                        ec4 ec4Var = hc4Var.J;
                        if (ec4Var != null && (t87Var = hc4Var.K) != null) {
                            if (!((tq7) ec4Var).U1(t87Var, clickableSpan)) {
                                ((tq7) hc4Var.J).q3.f(nc4Var, hc4Var.K, hc4Var.L, clickableSpan, false);
                                return;
                            }
                            return;
                        }
                        clickableSpan.onClick(hc4Var.y);
                        return;
                    default:
                        if (hc4Var.J != null && hc4Var.K != null) {
                            nc4 nc4Var2 = nc4Var;
                            nc4Var2.performHapticFeedback(0);
                            ec4 ec4Var2 = hc4Var.J;
                            t87 t87Var2 = hc4Var.K;
                            ArrayList arrayList = hc4Var.L;
                            tq7 tq7Var = (tq7) ec4Var2;
                            xq7 xq7Var = tq7Var.v3;
                            vq7 vq7Var = (vq7) xq7Var.W.get(xq7.a1(tq7Var.n3, t87Var2));
                            if (vq7Var != null) {
                                b = vq7Var.b();
                            } else {
                                b = xq7Var.V.b();
                            }
                            if (!b) {
                                gr7 gr7Var = tq7Var.q3;
                                xq7 xq7Var2 = gr7Var.a;
                                if (clickableSpan != null && xq7Var2.getParentActivity() != null) {
                                    if (clickableSpan instanceof jec) {
                                        if (!gr7Var.c(t87Var2, clickableSpan)) {
                                            gr7Var.f(nc4Var2, t87Var2, arrayList, clickableSpan, true);
                                            return;
                                        }
                                        return;
                                    } else if (clickableSpan instanceof gr4) {
                                        gr4 gr4Var = (gr4) clickableSpan;
                                        gr7Var.j(nc4Var2, t87Var2, arrayList, gr4Var, gr4Var.b);
                                        return;
                                    } else if (clickableSpan instanceof gec) {
                                        String url2 = ((gec) clickableSpan).getURL();
                                        if (url2 != null) {
                                            if (url2.startsWith("tel:")) {
                                                gr7Var.l(nc4Var2, clickableSpan, url2.substring(4));
                                                return;
                                            } else if (url2.startsWith("tonaddress:")) {
                                                gr7Var.m(nc4Var2, clickableSpan, url2.substring(11));
                                                return;
                                            } else if (url2.startsWith("card:")) {
                                                gr7Var.i(nc4Var2, clickableSpan, url2.substring(5));
                                                return;
                                            } else if (!url2.startsWith("/") && !url2.startsWith("video") && !url2.startsWith("audio")) {
                                                if (url2.startsWith("@")) {
                                                    String substring = url2.substring(1);
                                                    cu1 d = gr7Var.d(nc4Var2, clickableSpan);
                                                    TLObject c2 = gr7Var.a().c2(substring);
                                                    qn1 qn1Var = new qn1(gr7Var, d, nc4Var2, substring, clickableSpan, (byte) 7);
                                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(xq7Var2.getCurrentAccount());
                                                    TL_account.checkUsername checkusername = new TL_account.checkUsername();
                                                    checkusername.username = substring;
                                                    d.b = new wu2(connectionsManager, connectionsManager.sendRequest(checkusername, new jo0(gr7Var, c2, qn1Var, substring, connectionsManager, d, (byte) 3)), (byte) 2);
                                                    d.d();
                                                    return;
                                                }
                                                gr7Var.k(nc4Var2, t87Var2, arrayList, clickableSpan, url2);
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        return;
                                    } else if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                        if (url.startsWith("tel:")) {
                                            gr7Var.l(nc4Var2, clickableSpan, url.substring(4));
                                            return;
                                        } else {
                                            gr7Var.k(nc4Var2, t87Var2, arrayList, clickableSpan, url);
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
        nc4Var.setTextSize(1, mka.R0);
        vub.X(nc4Var, i3, stbVar);
        nc4Var.setLinkTextColor(xtb.v0(xtb.J6, stbVar));
        nc4Var.setIncludeFontPadding(false);
        nc4Var.setGravity(8388659);
        es7.i(nc4Var);
        b6Var.addView(nc4Var);
        addView(b6Var);
        int i5 = xtb.n6;
        TextView textView4 = new TextView(context);
        t(textView4, 15, i5);
        this.s = textView4;
        textView4.setText(pf6.M0(2131745054, null));
        textView4.setSingleLine(true);
        addView(textView4);
        gd gdVar = new gd((byte) 20, context, this);
        this.F = gdVar;
        ac4 ac4Var = new ac4(context, (byte) 0);
        this.E = ac4Var;
        ac4Var.setHorizontalScrollBarEnabled(false);
        ac4Var.setLayoutDirection(0);
        ac4Var.addView(gdVar, new FrameLayout.LayoutParams(-2, -1));
        ac4Var.setVisibility(4);
        ac4Var.setOnScrollChangeListener(new pv(this, (byte) 1));
        addView(ac4Var);
        int i6 = 0;
        while (true) {
            af0[] af0VarArr = this.d;
            if (i6 >= af0VarArr.length) {
                break;
            }
            af0 af0Var2 = new af0(context);
            af0VarArr[i6] = af0Var2;
            af0Var2.setRoundRadius(ol.M(8.0f));
            af0Var2.getImageReceiver().l1 = (byte) 1;
            addView(af0Var2);
            i6++;
        }
        while (true) {
            TextView[] textViewArr = this.e;
            if (i2 < textViewArr.length) {
                bc4 h = h(context);
                textViewArr[i2] = h;
                addView(h);
                i2++;
            } else {
                this.m0.setTextSize(ol.M(12.0f));
                this.m0.setTypeface(ol.o());
                this.m0.setColor(-1);
                a();
                return;
            }
        }
    }

    public static float c(t87 t87Var) {
        int i;
        int i2;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TLRPC.Document F0 = t87Var.F0();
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
            TLRPC.Photo o = o(t87Var);
            TLRPC.PhotoSize photoSize = null;
            if (o != null) {
                arrayList = o.sizes;
            } else if (F0 != null) {
                arrayList = F0.thumbs;
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                photoSize = qe4.x(arrayList, ol.Z0(false), false, null, false);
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

    public static int i() {
        return ol.M(mka.R0 + 44);
    }

    public static int j() {
        if (pf6.a0) {
            return ol.M(14.0f);
        }
        return i();
    }

    public static boolean k(t87 t87Var) {
        if (t87Var.I1 != null) {
            return true;
        }
        TLRPC.Photo o = o(t87Var);
        if (o != null) {
            return !o.sizes.isEmpty();
        }
        TLRPC.Document F0 = t87Var.F0();
        if (F0 != null && !F0.thumbs.isEmpty()) {
            return true;
        }
        return false;
    }

    public static TLRPC.Photo o(t87 t87Var) {
        TLRPC.Photo photo;
        TLRPC.WebPage webPage;
        TLRPC.Message message = t87Var.k;
        if (message != null && message.rich_message != null) {
            return t87.C1(message);
        }
        TLRPC.MessageMedia n1 = t87.n1(message);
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

    public static int p() {
        return Math.max(11, mka.R0 - 1);
    }

    public static float q(float f, float f2, float f3) {
        return Math.max(0.0f, Math.min(1.0f, (f - f2) / (f3 - f2)));
    }

    public static boolean s(defpackage.af0 r13, defpackage.t87 r14, int r15, boolean r16, java.lang.String r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc4.s(af0, t87, int, boolean, java.lang.String, boolean):boolean");
    }

    public static String w(t87 t87Var) {
        TLRPC.Document F0 = t87Var.F0();
        if (t87.K4(t87Var.k) && F0 != null) {
            ArrayList<TLRPC.DocumentAttribute> arrayList = F0.attributes;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i);
                i++;
                TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                if (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo) {
                    return ol.h0((int) documentAttribute2.duration, false, false);
                }
            }
        }
        return null;
    }

    public static java.lang.CharSequence x(int r2, android.text.TextPaint r3, java.lang.CharSequence r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc4.x(int, android.text.TextPaint, java.lang.CharSequence):java.lang.CharSequence");
    }

    public final void a() {
        int i = this.g0;
        int i2 = mka.R0;
        if (i == i2) {
            return;
        }
        this.g0 = i2;
        float f = (((i2 * 2.0f) + 13.0f) / 3.0f) * 0.8666667f;
        this.f.setTextSize(1, z00.z(i2, 2.0f, 13.0f, 3.0f));
        this.h.setTextSize(1, f);
        TextView textView = this.n;
        textView.setTextSize(1, f);
        float f2 = f / 13.0f;
        Drawable drawable = this.w;
        drawable.setBounds(0, 0, Math.round(drawable.getIntrinsicWidth() * f2), Math.round(drawable.getIntrinsicHeight() * f2));
        textView.setCompoundDrawables(drawable, null, null, null);
        this.r.setTextSize(1, p());
        this.y.setTextSize(1, mka.R0);
        this.s.setTextSize(1, p());
    }

    public final void b(boolean z) {
        int M = ol.M(8.0f);
        af0[] af0VarArr = this.d;
        if (!z) {
            af0VarArr[0].getImageReceiver().r0(M, 0, 0, M);
            af0VarArr[1].getImageReceiver().r0(0, M, 0, 0);
            af0VarArr[2].getImageReceiver().r0(0, 0, M, 0);
            return;
        }
        for (af0 af0Var : af0VarArr) {
            af0Var.setRoundRadius(M);
        }
    }

    public final boolean d(t87 t87Var) {
        if (t87.K4(t87Var.k) && !t87Var.g4()) {
            boolean z = mka.a;
            if (gc6.e(1024) && !t87Var.x3() && !t87Var.t2()) {
                if (!t87Var.z0 && !t87Var.y0) {
                    if (t87Var.B() && ms3.q(this.a).d(t87Var)) {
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

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float M;
        float f4 = this.k0;
        if (f4 == 0.0f) {
            super.dispatchDraw(canvas);
            g(canvas);
            return;
        }
        boolean z = pf6.a0;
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
        int i = xtb.Fi;
        stb stbVar = this.b;
        int v0 = xtb.v0(i, stbVar);
        Paint paint = this.l0;
        paint.setColor(v0);
        float f6 = height;
        canvas.drawRect(f2, 0.0f, f, f6, paint);
        if (this.n0 == null) {
            Drawable mutate = getContext().getDrawable(2131232456).mutate();
            this.n0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        String M0 = pf6.M0(2131747986, null);
        float f7 = 1.0f;
        float min = Math.min(1.0f, f4 / ol.M(88.0f));
        if (z) {
            f3 = 2.0f;
            M = width - (ol.M(88.0f) / 2.0f);
        } else {
            f3 = 2.0f;
            M = ol.M(88.0f) / 2.0f;
        }
        float f8 = f6 / f3;
        canvas.save();
        canvas.clipRect(f2, 0.0f, f, f6);
        float S1 = ol.S1(0.6f, 1.0f, min);
        if (min >= 1.0f) {
            f7 = 1.1f;
        }
        float f9 = S1 * f7;
        int M2 = ol.M(24.0f);
        canvas.save();
        canvas.scale(f9, f9, M, f8 - ol.M(8.0f));
        float f10 = M2 / f3;
        this.n0.setBounds((int) (M - f10), (int) ((f8 - ol.M(8.0f)) - f10), (int) (M + f10), (int) ((f8 - ol.M(8.0f)) + f10));
        int i2 = (int) (min * 255.0f);
        this.n0.setAlpha(i2);
        this.n0.draw(canvas);
        canvas.restore();
        TextPaint textPaint = this.m0;
        textPaint.setAlpha(i2);
        canvas.drawText(M0, M - (textPaint.measureText(M0) / f3), f8 + ol.M(18.0f), textPaint);
        canvas.restore();
        canvas.save();
        if (z) {
            f4 = -f4;
        }
        canvas.translate(f4, 0.0f);
        paint.setColor(xtb.v0(xtb.d6, stbVar));
        canvas.drawRect(0.0f, 0.0f, width, f6, paint);
        super.dispatchDraw(canvas);
        g(canvas);
        canvas.restore();
    }

    @Override
    public final void e(RectF rectF) {
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    @Override
    public final void f(Canvas canvas, float f) {
        this.q0 = true;
        draw(canvas);
        this.q0 = false;
    }

    public final void g(Canvas canvas) {
        if (this.R && !this.q0) {
            float V1 = ol.V1(this.T, ol.M(14.0f), i());
            if (pf6.a0) {
                canvas.drawLine(0.0f, getHeight() - 1, getWidth() - V1, getHeight() - 1, xtb.j0);
            } else {
                canvas.drawLine(V1, getHeight() - 1, getWidth(), getHeight() - 1, xtb.j0);
            }
        }
    }

    @Override
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public ArrayList<t87> getMedia() {
        return this.I;
    }

    public t87 getMessage() {
        return this.K;
    }

    public int getMorphHeight() {
        return Math.round(ol.V1(this.T, this.W, this.a0));
    }

    public float getProgress() {
        return this.T;
    }

    public final bc4 h(Context context) {
        ?? textView = new TextView(context);
        t(textView, 12, xtb.G6);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
        textView.setBackground(xtb.b0(ol.M(4.0f), Integer.MIN_VALUE));
        return textView;
    }

    public final boolean l(int i) {
        if (this.T >= 1.0f) {
            ArrayList arrayList = this.G;
            if (i < arrayList.size() && ((af0) arrayList.get(i)).getImageReceiver().C()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void m() {
        boolean z;
        int min;
        boolean z2;
        if (!this.O) {
            ArrayList arrayList = this.I;
            if (!arrayList.isEmpty()) {
                ?? r2 = 1;
                this.O = true;
                if (this.j0.length != arrayList.size()) {
                    this.j0 = new String[arrayList.size()];
                }
                boolean z3 = false;
                int i = 0;
                while (i < arrayList.size()) {
                    String[] strArr = this.j0;
                    Point point = ol.q;
                    strArr[i] = ((int) (Math.min(point.x, point.y) / ol.p)) + "_" + ((int) (min * 1.34f));
                    t87 t87Var = (t87) arrayList.get(i);
                    boolean d = d(t87Var);
                    ArrayList arrayList2 = this.G;
                    if (d) {
                        af0 af0Var = (af0) arrayList2.get(i);
                        String str = this.j0[i];
                        if (this.T >= 1.0f) {
                            z2 = r2;
                        } else {
                            z2 = z3;
                        }
                        TLRPC.Document F0 = t87Var.F0();
                        dr5 dr5Var = null;
                        TLRPC.PhotoSize x = qe4.x(F0.thumbs, ol.Z0(z3), z3, null, r2);
                        TLRPC.PhotoSize x2 = qe4.x(F0.thumbs, 40, z3, null, z3);
                        ImageReceiver imageReceiver = af0Var.getImageReceiver();
                        imageReceiver.x0 = r2;
                        imageReceiver.u0 = z2;
                        imageReceiver.M(r2);
                        dr5 b = dr5.b(F0);
                        dr5 c = dr5.c(x, F0);
                        if (x2 != null && x2 != x) {
                            dr5Var = dr5.c(x2, F0);
                        }
                        imageReceiver.Y(b, "g", c, str, dr5Var, jg4.o(str, "_b"), t87Var.I1, F0.size, null, t87Var, 0);
                        if (z2) {
                            imageReceiver.w0(false);
                        }
                    } else {
                        s((af0) arrayList2.get(i), t87Var, ol.Z0(z3), false, this.j0[i], false);
                    }
                    i++;
                    r2 = 1;
                    z3 = false;
                }
                for (int i2 = 0; i2 < this.Q && i2 < arrayList.size(); i2++) {
                    s(this.d[i2], (t87) arrayList.get(i2), ol.Z0(false), false, this.j0[i2], true);
                }
                if (this.T >= 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                this.p0 = z;
                v();
            }
        }
    }

    public final void n(View view, float f, float f2, float f3) {
        float f4;
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (pf6.a0) {
            f4 = measuredWidth;
        } else {
            f4 = 0.0f;
        }
        view.setPivotX(f4);
        view.setPivotY(0.0f);
        view.setScaleX(f3);
        view.setScaleY(f3);
        if (pf6.a0) {
            f = (getMeasuredWidth() - f) - measuredWidth;
        }
        int floor = (int) Math.floor(f);
        int floor2 = (int) Math.floor(f2);
        view.layout(floor, floor2, measuredWidth + floor, measuredHeight + floor2);
        view.setTranslationX(f - floor);
        view.setTranslationY(f2 - floor2);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.O) {
            v();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ol.r(this.o0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int round;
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
        float y;
        float f2;
        float f3;
        float f4;
        int measuredWidth2 = getMeasuredWidth();
        float f5 = this.T;
        boolean z4 = pf6.a0;
        float round2 = Math.round(((((mka.R0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f);
        int M3 = ol.M(round2);
        View view = this.h;
        int measuredHeight = view.getMeasuredHeight();
        TextView textView = this.f;
        float max = (Math.max(M3, Math.max(measuredHeight, Math.round(textView.getMeasuredHeight() * 0.8666667f))) / 2.0f) + ol.M(10.0f);
        int M4 = ol.M(20.0f);
        int measuredHeight2 = textView.getMeasuredHeight();
        int measuredHeight3 = view.getMeasuredHeight();
        View view2 = this.n;
        float S1 = ol.S1(max, (Math.max(M4, Math.max(measuredHeight2, Math.max(measuredHeight3, view2.getMeasuredHeight()))) / 2.0f) + ol.M(12.0f), f5);
        float f6 = mka.R0 + 20;
        int i11 = 2;
        af0 af0Var = this.c;
        af0Var.setRoundRadius(ol.M(f6) / 2);
        n(af0Var, ol.M(14.0f), ol.S1(max - (ol.M(round2) / 2.0f), ol.M(12.0f), f5), ol.S1(round2, f6, f5) / f6);
        float f7 = 1.0f;
        float S12 = ol.S1(0.8666667f, 1.0f, this.T);
        int M5 = ol.M(round + 20);
        int i12 = i();
        textView.setTextColor(lo2.f(f5, xtb.v0(xtb.G6, this.b), this.S));
        n(textView, ol.V1(f5, M5, i12), S1 - ((textView.getMeasuredHeight() * S12) / 2.0f), S12);
        float S13 = ol.S1(M5 + (textView.getMeasuredWidth() * S12) + ol.M(6.0f), (measuredWidth2 - ol.M(14.0f)) - view.getMeasuredWidth(), f5);
        float measuredHeight4 = S1 - (view.getMeasuredHeight() / 2.0f);
        n(view, S13, measuredHeight4, 1.0f);
        float S14 = ol.S1(0.7f, 1.0f, f5);
        n(view2, (S13 - ol.M(10.0f)) - view2.getMeasuredWidth(), ((view.getMeasuredHeight() - view2.getMeasuredHeight()) / 2.0f) + measuredHeight4, 1.0f);
        if (pf6.a0) {
            measuredWidth = 0.0f;
        } else {
            measuredWidth = view2.getMeasuredWidth();
        }
        view2.setPivotX(measuredWidth);
        view2.setPivotY(view2.getMeasuredHeight() / 2.0f);
        view2.setScaleX(S14);
        view2.setScaleY(S14);
        view2.setAlpha(f5);
        float V1 = ol.V1(f5, ol.M(14.0f), i12);
        float V12 = ol.V1(f5, this.b0, this.c0);
        float q = q(f5, 0.0f, 0.6f);
        float q2 = q(f5, 0.3f, 1.0f);
        float S15 = ol.S1(1.0f, mka.R0 / p(), f5);
        View view3 = this.r;
        n(view3, V1, V12, S15);
        if (q < 1.0f) {
            i5 = 0;
        } else {
            i5 = 4;
        }
        view3.setVisibility(i5);
        view3.setAlpha((1.0f - q) * this.V);
        float S16 = ol.S1(p() / mka.R0, 1.0f, f5);
        View view4 = this.x;
        n(view4, V1, V12, S16);
        nc4 nc4Var = this.y;
        nc4Var.layout(0, 0, nc4Var.getMeasuredWidth(), nc4Var.getMeasuredHeight());
        view4.setAlpha(q2);
        if (this.N && q2 > 0.0f) {
            i6 = 0;
        } else {
            i6 = 4;
        }
        view4.setVisibility(i6);
        boolean z5 = true;
        if (this.e0 < this.d0) {
            z2 = true;
        } else {
            z2 = false;
        }
        float M6 = ((ol.M(4.0f) + view4.getMeasuredHeight()) * S16) + V12;
        View view5 = this.s;
        n(view5, V1, M6, 1.0f);
        if (z2) {
            f = (1.0f - this.U) * q2;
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
            i8 = Math.round((1.0f - this.U) * (ol.M(4.0f) + Math.max(ol.M(20.0f), view5.getMeasuredHeight())));
        } else {
            i8 = 0;
        }
        int measuredHeight5 = view4.getMeasuredHeight() + i8;
        boolean z6 = this.N;
        int i13 = this.c0;
        if (z6) {
            i13 += measuredHeight5;
            M = ol.M(8.0f);
        } else {
            M = ol.M(4.0f);
        }
        int i14 = M + i13;
        ac4 ac4Var = this.E;
        ac4Var.layout(0, i14, measuredWidth2, ac4Var.getMeasuredHeight() + i14);
        int i15 = (f5 > 0.0f ? 1 : (f5 == 0.0f ? 0 : -1));
        if (i15 > 0 && !this.I.isEmpty()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            i9 = 0;
        } else {
            i9 = 4;
        }
        ac4Var.setVisibility(i9);
        if (z3) {
            m();
        }
        int i16 = 0;
        while (true) {
            ArrayList arrayList = this.G;
            if (i16 >= arrayList.size()) {
                break;
            }
            af0 af0Var2 = (af0) arrayList.get(i16);
            if (i16 < this.Q) {
                if (l(i16)) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
            } else {
                f3 = f5;
            }
            af0Var2.setAlpha(f3);
            TextView textView2 = (TextView) this.H.get(i16);
            if (i16 < this.Q) {
                f4 = q(f5, 0.6f, 1.0f);
            } else {
                f4 = f5;
            }
            textView2.setAlpha(f4);
            i16++;
        }
        int i17 = 3;
        if (i15 <= 0 && this.Q >= 3) {
            z5 = false;
        }
        if (z5 != this.P) {
            this.P = z5;
            b(z5);
        }
        af0[] af0VarArr = this.d;
        if (i15 > 0) {
            int i18 = 0;
            while (i18 < this.Q) {
                af0VarArr[i18].setRoundRadius(Math.round(ol.V1(f5, ol.M(8.0f), ol.M(10.0f))));
                i18++;
                f7 = f7;
            }
        }
        float f8 = f7;
        if (z4) {
            i10 = ol.M(11.0f);
        } else {
            int M7 = measuredWidth2 - ol.M(11.0f);
            if (this.Q == 2) {
                M2 = ol.M(100.0f);
            } else {
                M2 = ol.M(72.0f);
            }
            i10 = M7 - M2;
        }
        int M8 = ol.M(10.0f);
        int M9 = ol.M(72.0f);
        int D = op8.D(2.0f, ol.M(72.0f), 2);
        int i19 = 0;
        while (true) {
            int i20 = this.Q;
            if (i19 >= i20) {
                break;
            }
            float f9 = M8;
            if (i20 >= i17) {
                if (i19 == 0) {
                    y = i10;
                } else {
                    y = (i10 + M9) - D;
                }
                if (i19 == i11) {
                    f9 = (M8 + M9) - D;
                }
            } else {
                y = dn9.y(52.0f, i19, i10);
            }
            if (i15 > 0 && i19 < this.h0.length) {
                y = ol.S1(y, (j() + this.h0[i19]) - ac4Var.getScrollX(), f5);
                f9 = ol.S1(f9, i14, f5);
            }
            af0 af0Var3 = af0VarArr[i19];
            int round3 = Math.round(y);
            int round4 = Math.round(f9);
            af0Var3.layout(round3, round4, af0Var3.getMeasuredWidth() + round3, af0Var3.getMeasuredHeight() + round4);
            if (l(i19)) {
                f2 = 0.0f;
            } else {
                f2 = f8;
            }
            af0Var3.setAlpha(f2);
            i19++;
            i17 = 3;
            i11 = 2;
        }
        int i21 = 0;
        while (true) {
            TextView[] textViewArr = this.e;
            if (i21 < textViewArr.length) {
                TextView textView3 = textViewArr[i21];
                af0 af0Var4 = af0VarArr[i21];
                int right = af0Var4.getRight() - ol.M(4.0f);
                int bottom = af0Var4.getBottom() - ol.M(4.0f);
                textView3.layout(right - textView3.getMeasuredWidth(), bottom - ol.M(16.0f), right, bottom);
                textView3.setAlpha(f8 - q(f5, 0.0f, 0.4f));
                i21++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        int M2;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z;
        int i7;
        int i8;
        TextView[] textViewArr;
        int M3;
        int M4;
        int M5;
        int[] iArr;
        int M6;
        int M7;
        int size = View.MeasureSpec.getSize(i);
        float f = this.T;
        if (this.M) {
            int M8 = ol.M(40.0f);
            if (this.Q == 2) {
                M7 = ol.M(100.0f);
            } else {
                M7 = ol.M(72.0f);
            }
            M = M7 + M8;
        } else {
            M = ol.M(25.0f);
        }
        int i9 = size - M;
        int i10 = (size - i()) - ol.M(14.0f);
        TextView textView = this.h;
        int ceil = (int) Math.ceil(textView.getPaint().measureText(textView.getText().toString()));
        TextView textView2 = this.n;
        textView2.measure(0, 0);
        textView.measure(0, 0);
        if (textView2.getVisibility() == 8) {
            M2 = 0;
        } else {
            M2 = ol.M(10.0f) + textView2.getMeasuredWidth();
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (ol.V1(f, ny6.x(Math.round(((((mka.R0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f) + 12, i9, ceil), ((i10 - ceil) - M2) - ol.M(8.0f)) / ol.S1(0.8666667f, 1.0f, this.T))), Integer.MIN_VALUE);
        TextView textView3 = this.f;
        textView3.measure(makeMeasureSpec, 0);
        this.b0 = ol.M(5.0f) + ol.M(10.0f) + Math.max(ol.M(Math.round(((((mka.R0 * 2.0f) + 13.0f) / 3.0f) * 16.0f) / 15.0f)), Math.max(textView.getMeasuredHeight(), Math.round(textView3.getMeasuredHeight() * 0.8666667f)));
        this.c0 = ol.M(4.0f) + ol.M(12.0f) + Math.max(ol.M(20.0f), Math.max(textView3.getMeasuredHeight(), Math.max(textView.getMeasuredHeight(), textView2.getMeasuredHeight())));
        int i11 = 1073741824;
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i9, 1073741824);
        nm nmVar = this.r;
        nmVar.measure(makeMeasureSpec2, 0);
        int D = op8.D(2.0f, ol.M(72.0f), 2);
        int M9 = ol.M(11.0f) + nmVar.getMeasuredHeight() + this.b0;
        if (this.M) {
            i3 = ol.M(94.0f);
        } else {
            i3 = 0;
        }
        this.W = Math.max(M9, i3);
        int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i10, 1073741824);
        nc4 nc4Var = this.y;
        nc4Var.measure(makeMeasureSpec3, 0);
        if (this.N) {
            i4 = nc4Var.getMeasuredHeight();
        } else {
            i4 = 0;
        }
        this.d0 = i4;
        Layout layout = nc4Var.getLayout();
        if (layout != null && layout.getLineCount() > 10) {
            i5 = layout.getLineBottom(9);
        } else {
            i5 = this.d0;
        }
        this.e0 = i5;
        if (i5 < this.d0) {
            z = true;
        } else {
            z = false;
        }
        int round = Math.round(ol.V1(this.U, i5, i6));
        this.x.measure(View.MeasureSpec.makeMeasureSpec(i10, 1073741824), View.MeasureSpec.makeMeasureSpec(round, 1073741824));
        TextView textView4 = this.s;
        textView4.measure(0, 0);
        int M10 = ol.M(4.0f) + Math.max(ol.M(20.0f), textView4.getMeasuredHeight());
        if (z) {
            i7 = Math.round((1.0f - this.U) * M10);
        } else {
            i7 = 0;
        }
        ArrayList arrayList = this.I;
        int size2 = arrayList.size();
        if (this.h0.length != size2) {
            this.h0 = new int[size2];
            this.i0 = new int[size2];
        }
        if (size2 == 0) {
            this.f0 = 0;
        } else if (size2 == 1) {
            float c = c((t87) arrayList.get(0));
            float f2 = i10;
            float min = Math.min(f2 / c, Math.min(ol.M(420.0f), 1.25f * f2));
            this.i0[0] = (int) Math.min(f2, c * min);
            this.f0 = (int) Math.max(min, ol.M(120.0f));
        } else {
            float f3 = i10;
            this.f0 = (int) Math.min(ol.M(220.0f), 0.75f * f3);
            int i12 = 0;
            int i13 = 0;
            while (i12 < size2) {
                float c2 = c((t87) arrayList.get(i12));
                this.h0[i12] = i13;
                int[] iArr2 = this.i0;
                float f4 = this.f0;
                iArr2[i12] = (int) Math.min(f3, Math.max(f4 * 0.5f, Math.min(f4 * 1.6f, f4 * c2)));
                i13 = dn9.w(4.0f, this.i0[i12], i13);
                i12++;
                i11 = 1073741824;
            }
        }
        int i14 = i11;
        this.E.measure(View.MeasureSpec.makeMeasureSpec(size, i14), View.MeasureSpec.makeMeasureSpec(this.f0, i14));
        int i15 = this.c0;
        boolean z2 = this.N;
        if (z2) {
            i8 = round + i7;
        } else {
            i8 = 0;
        }
        int i16 = i8 + i15;
        if (this.f0 > 0) {
            int i17 = round + i7;
            if (z2) {
                i15 += i17;
                M6 = ol.M(8.0f);
            } else {
                M6 = ol.M(4.0f);
            }
            i16 = M6 + i15 + this.f0;
        }
        this.a0 = ny6.e(12.0f, i16, ol.M(mka.R0 + 44));
        int M11 = ol.M(mka.R0 + 20);
        this.c.measure(View.MeasureSpec.makeMeasureSpec(M11, 1073741824), View.MeasureSpec.makeMeasureSpec(M11, 1073741824));
        int i18 = 0;
        while (true) {
            af0[] af0VarArr = this.d;
            if (i18 >= af0VarArr.length) {
                break;
            }
            int i19 = this.Q;
            if (i19 >= 3) {
                M4 = D;
            } else if (i19 == 2) {
                M4 = ol.M(48.0f);
            } else {
                M4 = ol.M(72.0f);
            }
            if (this.Q >= 3 && i18 > 0) {
                M5 = D;
            } else {
                M5 = ol.M(72.0f);
            }
            if (i18 < this.Q) {
                if (i18 < this.i0.length && f > 0.0f) {
                    M4 = Math.round(ol.V1(f, M4, iArr[i18]));
                    M5 = Math.round(ol.V1(f, M5, this.f0));
                }
            }
            af0VarArr[i18].measure(View.MeasureSpec.makeMeasureSpec(M4, 1073741824), View.MeasureSpec.makeMeasureSpec(M5, 1073741824));
            i18++;
        }
        for (TextView textView5 : this.e) {
            if (this.Q == 2) {
                M3 = ol.M(40.0f);
            } else {
                M3 = ol.M(64.0f);
            }
            textView5.measure(View.MeasureSpec.makeMeasureSpec(M3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ol.M(16.0f), 1073741824));
        }
        setMeasuredDimension(size, Math.round(ol.V1(f, this.W, this.a0)));
    }

    public final void r(defpackage.t87 r35, java.util.ArrayList r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc4.r(t87, java.util.ArrayList):void");
    }

    public void setHost(ec4 ec4Var) {
        this.J = ec4Var;
    }

    public void setMessage(t87 t87Var) {
        r(t87Var, null);
    }

    @Override
    public void setScrimHidden(boolean z) {
        if (this.r0 != z) {
            this.r0 = z;
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
    }

    public final void t(TextView textView, int i, int i2) {
        textView.setTextSize(1, i);
        vub.X(textView, i2, this.b);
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

    public final void u() {
        t87 t87Var;
        float f;
        boolean z;
        ec4 ec4Var = this.J;
        if (ec4Var != null && (t87Var = this.K) != null) {
            tq7 tq7Var = (tq7) ec4Var;
            xq7 xq7Var = tq7Var.v3;
            vq7 vq7Var = (vq7) xq7Var.W.get(xq7.a1(tq7Var.n3, t87Var));
            if (vq7Var == null) {
                vq7Var = xq7Var.V;
            }
            float f2 = vq7Var.a;
            tq7 tq7Var2 = (tq7) this.J;
            vq7 vq7Var2 = (vq7) tq7Var2.v3.X.get(xq7.a1(tq7Var2.n3, this.K));
            if (vq7Var2 != null) {
                f = vq7Var2.a;
            } else {
                f = 0.0f;
            }
            float max = Math.max(0.0f, Math.min(1.0f, f2));
            float max2 = Math.max(0.0f, Math.min(1.0f, f));
            if (this.T != max || this.U != max2) {
                this.T = max;
                this.U = max2;
                if (max >= 1.0f) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.O && z != this.p0) {
                    this.p0 = z;
                    int i = 0;
                    while (true) {
                        ArrayList arrayList = this.I;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        ArrayList arrayList2 = this.G;
                        if (i >= arrayList2.size()) {
                            break;
                        }
                        if (t87.K4(((t87) arrayList.get(i)).k)) {
                            ImageReceiver imageReceiver = ((af0) arrayList2.get(i)).getImageReceiver();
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

    public final void v() {
        int i;
        boolean z;
        xb4 xb4Var = this.o0;
        ol.r(xb4Var);
        if (isAttachedToWindow() && this.O) {
            int i2 = 0;
            boolean z2 = false;
            while (true) {
                ArrayList arrayList = this.I;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ArrayList arrayList2 = this.G;
                if (i2 >= arrayList2.size()) {
                    break;
                }
                if (t87.K4(((t87) arrayList.get(i2)).k)) {
                    sm m = ((af0) arrayList2.get(i2)).getImageReceiver().m();
                    if (m != null && (i = m.d[4]) > 0) {
                        int max = Math.max(0, (i - m.o()) / 1000);
                        bc4 bc4Var = (bc4) this.H.get(i2);
                        String h0 = ol.h0(max, false, false);
                        if (!bc4Var.a) {
                            bc4Var.a = true;
                            Drawable mutate = bc4Var.getContext().getResources().getDrawable(2131232824).mutate();
                            mutate.setBounds(0, 0, ol.M(14.0f), ol.M(14.0f));
                            bc4Var.setCompoundDrawablePadding(ol.M(2.0f));
                            bc4Var.setCompoundDrawables(mutate, null, null, null);
                        }
                        if (!TextUtils.equals(bc4Var.getText(), h0)) {
                            float measureText = bc4Var.getPaint().measureText(h0) + bc4Var.getCompoundPaddingLeft() + bc4Var.getCompoundPaddingRight();
                            if (bc4Var.getWidth() > 0 && measureText <= bc4Var.getWidth()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            bc4Var.b = z;
                            bc4Var.setText(h0);
                            bc4Var.b = false;
                        }
                    }
                    z2 = true;
                }
                i2++;
            }
            if (z2) {
                ol.e3(xb4Var, 250L);
            }
        }
    }
}
