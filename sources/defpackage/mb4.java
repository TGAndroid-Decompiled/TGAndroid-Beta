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
public final class mb4 extends FrameLayout implements gx5 {
    public static final int p0 = 0;
    public final yc E;
    public final ArrayList F;
    public final ArrayList G;
    public final ArrayList H;
    public jb4 I;
    public z77 J;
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
    public final atb b;
    public int b0;
    public final ne0 c;
    public int c0;
    public final ne0[] d;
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
    public final cb4 l0;
    public boolean m0;
    public final TextView n;
    public boolean n0;
    public boolean o0;
    public final fm r;
    public final TextView s;
    public final b6 w;
    public final sb4 x;
    public final fb4 y;

    public mb4(int i, atb atbVar, Context context) {
        super(context);
        int i2;
        this.d = new ne0[3];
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
        this.l0 = new cb4(this, (byte) 0);
        this.a = i;
        this.b = atbVar;
        setWillNotDraw(false);
        ne0 ne0Var = new ne0(context);
        this.c = ne0Var;
        ne0Var.setRoundRadius(gl.M(8.0f));
        addView(ne0Var);
        int i4 = etb.G6;
        TextView textView = new TextView(context);
        q(textView, 15, i4);
        this.f = textView;
        or7.i(textView);
        textView.setTypeface(gl.o());
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView);
        int i5 = etb.q9;
        TextView textView2 = new TextView(context);
        q(textView2, 13, i5);
        this.h = textView2;
        textView2.setSingleLine(true);
        addView(textView2);
        TextView textView3 = new TextView(context);
        q(textView3, 13, i5);
        this.n = textView3;
        textView3.setSingleLine(true);
        textView3.setCompoundDrawablePadding(gl.M(3.0f));
        Drawable mutate = context.getDrawable(2131232432).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(etb.v0(i5, atbVar), PorterDuff.Mode.SRC_IN));
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        textView3.setCompoundDrawables(mutate, null, null, null);
        addView(textView3);
        fm fmVar = new fm(context);
        fmVar.setCacheType(26);
        q(fmVar, 15, etb.g9);
        this.r = fmVar;
        or7.i(fmVar);
        fmVar.setMaxLines(3);
        fmVar.setEllipsize(truncateAt);
        if (ue6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        fmVar.setGravity(i2 | 48);
        addView(fmVar);
        b6 b6Var = new b6(context, (byte) 13);
        this.w = b6Var;
        final sb4 sb4Var = new sb4(context, atbVar);
        this.x = sb4Var;
        sb4Var.setMonoCopier(new db4(this));
        sb4Var.setOnLinkPressListener(new s96(this) {
            public final mb4 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                z77 z77Var;
                boolean b;
                String url;
                byte b2 = r3;
                mb4 mb4Var = this.b;
                switch (b2) {
                    case 0:
                        jb4 jb4Var = mb4Var.I;
                        if (jb4Var != null && (z77Var = mb4Var.J) != null) {
                            if (!((dq7) jb4Var).T1(z77Var, clickableSpan)) {
                                ((dq7) mb4Var.I).q3.f(sb4Var, mb4Var.J, mb4Var.K, clickableSpan, false);
                                return;
                            }
                            return;
                        }
                        clickableSpan.onClick(mb4Var.x);
                        return;
                    default:
                        if (mb4Var.I != null && mb4Var.J != null) {
                            sb4 sb4Var2 = sb4Var;
                            sb4Var2.performHapticFeedback(0);
                            jb4 jb4Var2 = mb4Var.I;
                            z77 z77Var2 = mb4Var.J;
                            ArrayList arrayList = mb4Var.K;
                            dq7 dq7Var = (dq7) jb4Var2;
                            hq7 hq7Var = dq7Var.v3;
                            fq7 fq7Var = (fq7) hq7Var.V.get(hq7.Y0(dq7Var.n3, z77Var2));
                            if (fq7Var != null) {
                                b = fq7Var.b();
                            } else {
                                b = hq7Var.U.b();
                            }
                            if (!b) {
                                qq7 qq7Var = dq7Var.q3;
                                hq7 hq7Var2 = qq7Var.a;
                                if (clickableSpan != null && hq7Var2.getParentActivity() != null) {
                                    if (clickableSpan instanceof odc) {
                                        if (!qq7Var.c(z77Var2, clickableSpan)) {
                                            qq7Var.f(sb4Var2, z77Var2, arrayList, clickableSpan, true);
                                            return;
                                        }
                                        return;
                                    } else if (clickableSpan instanceof mq4) {
                                        mq4 mq4Var = (mq4) clickableSpan;
                                        qq7Var.j(sb4Var2, z77Var2, arrayList, mq4Var, mq4Var.b);
                                        return;
                                    } else if (clickableSpan instanceof ldc) {
                                        String url2 = ((ldc) clickableSpan).getURL();
                                        if (url2 != null) {
                                            if (url2.startsWith("tel:")) {
                                                qq7Var.l(sb4Var2, clickableSpan, url2.substring(4));
                                                return;
                                            } else if (url2.startsWith("tonaddress:")) {
                                                qq7Var.m(sb4Var2, clickableSpan, url2.substring(11));
                                                return;
                                            } else if (url2.startsWith("card:")) {
                                                qq7Var.i(sb4Var2, clickableSpan, url2.substring(5));
                                                return;
                                            } else if (!url2.startsWith("/") && !url2.startsWith("video") && !url2.startsWith("audio")) {
                                                if (url2.startsWith("@")) {
                                                    String substring = url2.substring(1);
                                                    pt1 d = qq7Var.d(sb4Var2, clickableSpan);
                                                    TLObject c2 = qq7Var.a().c2(substring);
                                                    dn1 dn1Var = new dn1(qq7Var, d, sb4Var2, substring, clickableSpan, (byte) 7);
                                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(hq7Var2.getCurrentAccount());
                                                    TL_account.checkUsername checkusername = new TL_account.checkUsername();
                                                    checkusername.username = substring;
                                                    d.b = new du2(connectionsManager, connectionsManager.sendRequest(checkusername, new xn0(qq7Var, c2, dn1Var, substring, connectionsManager, d, (byte) 3)), (byte) 2);
                                                    d.d();
                                                    return;
                                                }
                                                qq7Var.k(sb4Var2, z77Var2, arrayList, clickableSpan, url2);
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        return;
                                    } else if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                        if (url.startsWith("tel:")) {
                                            qq7Var.l(sb4Var2, clickableSpan, url.substring(4));
                                            return;
                                        } else {
                                            qq7Var.k(sb4Var2, z77Var2, arrayList, clickableSpan, url);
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
        sb4Var.setOnLinkLongPressListener(new s96(this) {
            public final mb4 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                z77 z77Var;
                boolean b;
                String url;
                byte b2 = r3;
                mb4 mb4Var = this.b;
                switch (b2) {
                    case 0:
                        jb4 jb4Var = mb4Var.I;
                        if (jb4Var != null && (z77Var = mb4Var.J) != null) {
                            if (!((dq7) jb4Var).T1(z77Var, clickableSpan)) {
                                ((dq7) mb4Var.I).q3.f(sb4Var, mb4Var.J, mb4Var.K, clickableSpan, false);
                                return;
                            }
                            return;
                        }
                        clickableSpan.onClick(mb4Var.x);
                        return;
                    default:
                        if (mb4Var.I != null && mb4Var.J != null) {
                            sb4 sb4Var2 = sb4Var;
                            sb4Var2.performHapticFeedback(0);
                            jb4 jb4Var2 = mb4Var.I;
                            z77 z77Var2 = mb4Var.J;
                            ArrayList arrayList = mb4Var.K;
                            dq7 dq7Var = (dq7) jb4Var2;
                            hq7 hq7Var = dq7Var.v3;
                            fq7 fq7Var = (fq7) hq7Var.V.get(hq7.Y0(dq7Var.n3, z77Var2));
                            if (fq7Var != null) {
                                b = fq7Var.b();
                            } else {
                                b = hq7Var.U.b();
                            }
                            if (!b) {
                                qq7 qq7Var = dq7Var.q3;
                                hq7 hq7Var2 = qq7Var.a;
                                if (clickableSpan != null && hq7Var2.getParentActivity() != null) {
                                    if (clickableSpan instanceof odc) {
                                        if (!qq7Var.c(z77Var2, clickableSpan)) {
                                            qq7Var.f(sb4Var2, z77Var2, arrayList, clickableSpan, true);
                                            return;
                                        }
                                        return;
                                    } else if (clickableSpan instanceof mq4) {
                                        mq4 mq4Var = (mq4) clickableSpan;
                                        qq7Var.j(sb4Var2, z77Var2, arrayList, mq4Var, mq4Var.b);
                                        return;
                                    } else if (clickableSpan instanceof ldc) {
                                        String url2 = ((ldc) clickableSpan).getURL();
                                        if (url2 != null) {
                                            if (url2.startsWith("tel:")) {
                                                qq7Var.l(sb4Var2, clickableSpan, url2.substring(4));
                                                return;
                                            } else if (url2.startsWith("tonaddress:")) {
                                                qq7Var.m(sb4Var2, clickableSpan, url2.substring(11));
                                                return;
                                            } else if (url2.startsWith("card:")) {
                                                qq7Var.i(sb4Var2, clickableSpan, url2.substring(5));
                                                return;
                                            } else if (!url2.startsWith("/") && !url2.startsWith("video") && !url2.startsWith("audio")) {
                                                if (url2.startsWith("@")) {
                                                    String substring = url2.substring(1);
                                                    pt1 d = qq7Var.d(sb4Var2, clickableSpan);
                                                    TLObject c2 = qq7Var.a().c2(substring);
                                                    dn1 dn1Var = new dn1(qq7Var, d, sb4Var2, substring, clickableSpan, (byte) 7);
                                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(hq7Var2.getCurrentAccount());
                                                    TL_account.checkUsername checkusername = new TL_account.checkUsername();
                                                    checkusername.username = substring;
                                                    d.b = new du2(connectionsManager, connectionsManager.sendRequest(checkusername, new xn0(qq7Var, c2, dn1Var, substring, connectionsManager, d, (byte) 3)), (byte) 2);
                                                    d.d();
                                                    return;
                                                }
                                                qq7Var.k(sb4Var2, z77Var2, arrayList, clickableSpan, url2);
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        return;
                                    } else if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                        if (url.startsWith("tel:")) {
                                            qq7Var.l(sb4Var2, clickableSpan, url.substring(4));
                                            return;
                                        } else {
                                            qq7Var.k(sb4Var2, z77Var2, arrayList, clickableSpan, url);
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
        sb4Var.setTextSize(16.0f);
        cub.X(sb4Var, i4, atbVar);
        sb4Var.setLinkTextColor(etb.v0(etb.J6, atbVar));
        sb4Var.setIncludeFontPadding(false);
        sb4Var.setGravity((ue6.a0 ? 5 : 3) | 48);
        or7.i(sb4Var);
        b6Var.addView(sb4Var);
        addView(b6Var);
        int i6 = etb.n6;
        TextView textView4 = new TextView(context);
        q(textView4, 15, i6);
        this.s = textView4;
        textView4.setText(ue6.M0(2131745054, null));
        textView4.setSingleLine(true);
        addView(textView4);
        yc ycVar = new yc((byte) 20, context, this);
        this.E = ycVar;
        fb4 fb4Var = new fb4(context, (byte) 0);
        this.y = fb4Var;
        fb4Var.setHorizontalScrollBarEnabled(false);
        fb4Var.setLayoutDirection(0);
        fb4Var.addView(ycVar, new FrameLayout.LayoutParams(-2, -1));
        fb4Var.setVisibility(4);
        fb4Var.setOnScrollChangeListener(new cv(this, (byte) 1));
        addView(fb4Var);
        int i7 = 0;
        while (true) {
            ne0[] ne0VarArr = this.d;
            if (i7 >= ne0VarArr.length) {
                break;
            }
            ne0 ne0Var2 = new ne0(context);
            ne0VarArr[i7] = ne0Var2;
            ne0Var2.setRoundRadius(gl.M(8.0f));
            ne0Var2.getImageReceiver().l1 = (byte) 1;
            addView(ne0Var2);
            i7++;
        }
        while (true) {
            TextView[] textViewArr = this.e;
            if (i3 < textViewArr.length) {
                gb4 g = g(context);
                textViewArr[i3] = g;
                addView(g);
                i3++;
            } else {
                this.j0.setTextSize(gl.M(12.0f));
                this.j0.setTypeface(gl.o());
                this.j0.setColor(-1);
                return;
            }
        }
    }

    public static float b(z77 z77Var) {
        int i;
        int i2;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TLRPC.Document F0 = z77Var.F0();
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
            TLRPC.Photo m = m(z77Var);
            TLRPC.PhotoSize photoSize = null;
            if (m != null) {
                arrayList = m.sizes;
            } else if (F0 != null) {
                arrayList = F0.thumbs;
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                photoSize = ud4.x(arrayList, gl.Z0(false), false, null, false);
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
        if (ue6.a0) {
            f = 14.0f;
        } else {
            f = 60.0f;
        }
        return gl.M(f);
    }

    public static boolean i(z77 z77Var) {
        if (z77Var.I1 != null) {
            return true;
        }
        TLRPC.Photo m = m(z77Var);
        if (m != null) {
            return !m.sizes.isEmpty();
        }
        TLRPC.Document F0 = z77Var.F0();
        if (F0 != null && !F0.thumbs.isEmpty()) {
            return true;
        }
        return false;
    }

    public static TLRPC.Photo m(z77 z77Var) {
        TLRPC.Photo photo;
        TLRPC.WebPage webPage;
        TLRPC.Message message = z77Var.k;
        if (message != null && message.rich_message != null) {
            return z77.C1(message);
        }
        TLRPC.MessageMedia n1 = z77.n1(message);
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

    public static boolean p(defpackage.ne0 r13, defpackage.z77 r14, int r15, boolean r16, java.lang.String r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mb4.p(ne0, z77, int, boolean, java.lang.String, boolean):boolean");
    }

    public static String t(z77 z77Var) {
        TLRPC.Document F0 = z77Var.F0();
        if (z77.K4(z77Var.k) && F0 != null) {
            ArrayList<TLRPC.DocumentAttribute> arrayList = F0.attributes;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i);
                i++;
                TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                if (documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo) {
                    return gl.h0((int) documentAttribute2.duration, false, false);
                }
            }
        }
        return null;
    }

    public static java.lang.CharSequence u(int r2, android.text.TextPaint r3, java.lang.CharSequence r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mb4.u(int, android.text.TextPaint, java.lang.CharSequence):java.lang.CharSequence");
    }

    public final void a(boolean z) {
        int M = gl.M(8.0f);
        ne0[] ne0VarArr = this.d;
        if (!z) {
            ne0VarArr[0].getImageReceiver().r0(M, 0, 0, M);
            ne0VarArr[1].getImageReceiver().r0(0, M, 0, 0);
            ne0VarArr[2].getImageReceiver().r0(0, 0, M, 0);
            return;
        }
        for (ne0 ne0Var : ne0VarArr) {
            ne0Var.setRoundRadius(M);
        }
    }

    public final boolean c(z77 z77Var) {
        if (z77.K4(z77Var.k) && !z77Var.g4()) {
            boolean z = wja.a;
            if (mb6.e(1024) && !z77Var.x3() && !z77Var.t2()) {
                if (!z77Var.z0 && !z77Var.y0) {
                    if (z77Var.B() && sr3.q(this.a).d(z77Var)) {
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
            float V1 = gl.V1(this.S, gl.M(14.0f), gl.M(60.0f));
            if (ue6.a0) {
                canvas.drawLine(0.0f, getHeight() - 1, getWidth() - V1, getHeight() - 1, etb.j0);
            } else {
                canvas.drawLine(V1, getHeight() - 1, getWidth(), getHeight() - 1, etb.j0);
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
        boolean z = ue6.a0;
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
        int i = etb.Fi;
        atb atbVar = this.b;
        int v0 = etb.v0(i, atbVar);
        Paint paint = this.i0;
        paint.setColor(v0);
        float f6 = height;
        canvas.drawRect(f2, 0.0f, f, f6, paint);
        if (this.k0 == null) {
            Drawable mutate = getContext().getDrawable(2131232456).mutate();
            this.k0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        String M0 = ue6.M0(2131747986, null);
        float f7 = 1.0f;
        float min = Math.min(1.0f, f4 / gl.M(88.0f));
        if (z) {
            f3 = 2.0f;
            M = width - (gl.M(88.0f) / 2.0f);
        } else {
            f3 = 2.0f;
            M = gl.M(88.0f) / 2.0f;
        }
        float f8 = f6 / f3;
        canvas.save();
        canvas.clipRect(f2, 0.0f, f, f6);
        float S1 = gl.S1(0.6f, 1.0f, min);
        if (min >= 1.0f) {
            f7 = 1.1f;
        }
        float f9 = S1 * f7;
        int M2 = gl.M(24.0f);
        canvas.save();
        canvas.scale(f9, f9, M, f8 - gl.M(8.0f));
        float f10 = M2 / f3;
        this.k0.setBounds((int) (M - f10), (int) ((f8 - gl.M(8.0f)) - f10), (int) (M + f10), (int) ((f8 - gl.M(8.0f)) + f10));
        int i2 = (int) (min * 255.0f);
        this.k0.setAlpha(i2);
        this.k0.draw(canvas);
        canvas.restore();
        TextPaint textPaint = this.j0;
        textPaint.setAlpha(i2);
        canvas.drawText(M0, M - (textPaint.measureText(M0) / f3), f8 + gl.M(18.0f), textPaint);
        canvas.restore();
        canvas.save();
        if (z) {
            f4 = -f4;
        }
        canvas.translate(f4, 0.0f);
        paint.setColor(etb.v0(etb.d6, atbVar));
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

    public final gb4 g(Context context) {
        ?? textView = new TextView(context);
        q(textView, 12, etb.G6);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
        textView.setBackground(etb.b0(gl.M(4.0f), Integer.MIN_VALUE));
        return textView;
    }

    @Override
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public ArrayList<z77> getMedia() {
        return this.H;
    }

    public z77 getMessage() {
        return this.J;
    }

    public int getMorphHeight() {
        return Math.round(gl.V1(this.S, this.V, this.W));
    }

    public float getProgress() {
        return this.S;
    }

    public final boolean j(int i) {
        if (this.S >= 1.0f) {
            ArrayList arrayList = this.F;
            if (i < arrayList.size() && ((ne0) arrayList.get(i)).getImageReceiver().C()) {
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
                    Point point = gl.q;
                    strArr[i] = ((int) (Math.min(point.x, point.y) / gl.p)) + "_" + ((int) (min * 1.34f));
                    z77 z77Var = (z77) arrayList.get(i);
                    boolean c = c(z77Var);
                    ArrayList arrayList2 = this.F;
                    if (c) {
                        ne0 ne0Var = (ne0) arrayList2.get(i);
                        String str = this.g0[i];
                        if (this.S >= 1.0f) {
                            z2 = r2;
                        } else {
                            z2 = z3;
                        }
                        TLRPC.Document F0 = z77Var.F0();
                        iq5 iq5Var = null;
                        TLRPC.PhotoSize x = ud4.x(F0.thumbs, gl.Z0(z3), z3, null, r2);
                        TLRPC.PhotoSize x2 = ud4.x(F0.thumbs, 40, z3, null, z3);
                        ImageReceiver imageReceiver = ne0Var.getImageReceiver();
                        imageReceiver.x0 = r2;
                        imageReceiver.u0 = z2;
                        imageReceiver.M(r2);
                        iq5 b = iq5.b(F0);
                        iq5 c2 = iq5.c(x, F0);
                        if (x2 != null && x2 != x) {
                            iq5Var = iq5.c(x2, F0);
                        }
                        imageReceiver.Y(b, "g", c2, str, iq5Var, nf4.p(str, "_b"), z77Var.I1, F0.size, null, z77Var, 0);
                        if (z2) {
                            imageReceiver.w0(false);
                        }
                    } else {
                        p((ne0) arrayList2.get(i), z77Var, gl.Z0(z3), false, this.g0[i], false);
                    }
                    i++;
                    r2 = 1;
                    z3 = false;
                }
                for (int i2 = 0; i2 < this.P && i2 < arrayList.size(); i2++) {
                    p(this.d[i2], (z77) arrayList.get(i2), gl.Z0(false), false, this.g0[i2], true);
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
        if (ue6.a0) {
            f4 = measuredWidth;
        } else {
            f4 = 0.0f;
        }
        view.setPivotX(f4);
        view.setPivotY(0.0f);
        view.setScaleX(f3);
        view.setScaleY(f3);
        if (ue6.a0) {
            f = (getMeasuredWidth() - f) - measuredWidth;
        }
        int floor = (int) Math.floor(f);
        int floor2 = (int) Math.floor(f2);
        view.layout(floor, floor2, measuredWidth + floor, measuredHeight + floor2);
        view.setTranslationX(f - floor);
        view.setTranslationY(f2 - floor2);
    }

    public final void o(defpackage.z77 r35, java.util.ArrayList r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mb4.o(z77, java.util.ArrayList):void");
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
        gl.r(this.l0);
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
        boolean z4 = ue6.a0;
        int M3 = gl.M(18.0f);
        ne0 ne0Var = this.c;
        ne0Var.setRoundRadius(M3);
        l(ne0Var, gl.M(14.0f), gl.V1(f6, gl.M(10.0f), gl.M(12.0f)), gl.S1(16.0f, 36.0f, f6) / 36.0f);
        float f7 = 1.0f;
        float S1 = gl.S1(0.8666667f, 1.0f, this.S);
        TextView textView = this.f;
        textView.setTextColor(yn2.f(f6, etb.v0(etb.G6, this.b), this.R));
        l(textView, gl.V1(f6, gl.M(36.0f), gl.M(60.0f)), gl.V1(f6, gl.M(18.0f), gl.M(22.0f)) - ((textView.getMeasuredHeight() * S1) / 2.0f), S1);
        float M4 = gl.M(36.0f);
        View view = this.h;
        float S12 = gl.S1(M4 + (textView.getMeasuredWidth() * S1) + gl.M(6.0f), (measuredWidth2 - gl.M(14.0f)) - view.getMeasuredWidth(), f6);
        l(view, S12, gl.V1(f6, gl.M(18.0f), gl.M(22.0f)) - (view.getMeasuredHeight() / 2.0f), 1.0f);
        float S13 = gl.S1(0.7f, 1.0f, f6);
        float M5 = S12 - gl.M(10.0f);
        View view2 = this.n;
        l(view2, M5 - view2.getMeasuredWidth(), ((view.getMeasuredHeight() - view2.getMeasuredHeight()) / 2.0f) + (gl.V1(f6, gl.M(18.0f), gl.M(22.0f)) - (view.getMeasuredHeight() / 2.0f)), 1.0f);
        if (ue6.a0) {
            measuredWidth = 0.0f;
        } else {
            measuredWidth = view2.getMeasuredWidth();
        }
        view2.setPivotX(measuredWidth);
        view2.setPivotY(view2.getMeasuredHeight() / 2.0f);
        view2.setScaleX(S13);
        view2.setScaleY(S13);
        view2.setAlpha(f6);
        float V1 = gl.V1(f6, gl.M(14.0f), gl.M(60.0f));
        float V12 = gl.V1(f6, gl.M(31.0f), gl.M(36.0f));
        float n = n(f6, 0.0f, 0.6f);
        float n2 = n(f6, 0.3f, 1.0f);
        float S14 = gl.S1(1.0f, 1.0666667f, f6);
        View view3 = this.r;
        l(view3, V1, V12, S14);
        if (n < 1.0f) {
            i5 = 0;
        } else {
            i5 = 4;
        }
        view3.setVisibility(i5);
        view3.setAlpha((1.0f - n) * this.U);
        float S15 = gl.S1(0.875f, 1.0f, f6);
        View view4 = this.w;
        l(view4, V1, V12, S15);
        sb4 sb4Var = this.x;
        sb4Var.layout(0, 0, sb4Var.getMeasuredWidth(), sb4Var.getMeasuredHeight());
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
        float M6 = ((gl.M(4.0f) + view4.getMeasuredHeight()) * S15) + V12;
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
            i8 = Math.round((1.0f - this.T) * gl.M(24.0f));
        } else {
            i8 = 0;
        }
        int measuredHeight = view4.getMeasuredHeight() + i8;
        float f8 = 8.0f;
        if (this.M) {
            M = gl.M(8.0f) + gl.M(36.0f) + measuredHeight;
        } else {
            M = gl.M(40.0f);
        }
        fb4 fb4Var = this.y;
        fb4Var.layout(0, M, measuredWidth2, fb4Var.getMeasuredHeight() + M);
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
        fb4Var.setVisibility(i9);
        if (z3) {
            k();
        }
        int i12 = 0;
        while (true) {
            ArrayList arrayList = this.F;
            if (i12 >= arrayList.size()) {
                break;
            }
            ne0 ne0Var2 = (ne0) arrayList.get(i12);
            if (i12 < this.P) {
                if (j(i12)) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
            } else {
                f4 = f6;
            }
            ne0Var2.setAlpha(f4);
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
        ne0[] ne0VarArr = this.d;
        if (i11 > 0) {
            int i14 = 0;
            while (i14 < this.P) {
                ne0VarArr[i14].setRoundRadius(Math.round(gl.V1(f6, gl.M(f8), gl.M(10.0f))));
                i14++;
                f8 = 8.0f;
            }
        }
        int i15 = 2;
        if (z4) {
            i10 = gl.M(11.0f);
        } else {
            int M7 = measuredWidth2 - gl.M(11.0f);
            if (this.P == 2) {
                M2 = gl.M(100.0f);
            } else {
                M2 = gl.M(72.0f);
            }
            i10 = M7 - M2;
        }
        int M8 = gl.M(10.0f);
        int M9 = gl.M(72.0f);
        int D = zo8.D(2.0f, gl.M(72.0f), 2);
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
                y = nm9.y(52.0f, i16, i10);
            }
            if (i11 > 0 && i16 < this.e0.length) {
                y = gl.S1(y, (h() + this.e0[i16]) - fb4Var.getScrollX(), f6);
                f9 = gl.S1(f9, M, f6);
            }
            ne0 ne0Var3 = ne0VarArr[i16];
            int round = Math.round(y);
            int round2 = Math.round(f9);
            ne0Var3.layout(round, round2, ne0Var3.getMeasuredWidth() + round, ne0Var3.getMeasuredHeight() + round2);
            if (j(i16)) {
                f3 = 0.0f;
            } else {
                f3 = f2;
            }
            ne0Var3.setAlpha(f3);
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
                ne0 ne0Var4 = ne0VarArr[i18];
                int right = ne0Var4.getRight() - gl.M(4.0f);
                int bottom = ne0Var4.getBottom() - gl.M(4.0f);
                textView3.layout(right - textView3.getMeasuredWidth(), bottom - gl.M(16.0f), right, bottom);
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
            int M8 = gl.M(40.0f);
            if (this.P == 2) {
                M7 = gl.M(100.0f);
            } else {
                M7 = gl.M(72.0f);
            }
            M = M7 + M8;
        } else {
            M = gl.M(25.0f);
        }
        int i10 = size - M;
        TextView textView = this.h;
        int ceil = (int) Math.ceil(textView.getPaint().measureText(textView.getText().toString()));
        int i11 = 1073741824;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i10, 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(gl.M(57.0f), Integer.MIN_VALUE);
        fm fmVar = this.r;
        fmVar.measure(makeMeasureSpec, makeMeasureSpec2);
        this.a0 = Math.max(1, Math.min(3, fmVar.getLineCount()));
        fmVar.measure(View.MeasureSpec.makeMeasureSpec(i10, 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(this.a0 * 19), 1073741824));
        int D = zo8.D(2.0f, gl.M(72.0f), 2);
        int M9 = gl.M((this.a0 * 19) + 42);
        if (this.L) {
            i3 = gl.M(94.0f);
        } else {
            i3 = 0;
        }
        this.V = Math.max(M9, i3);
        int M10 = size - gl.M(74.0f);
        int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(M10, 1073741824);
        sb4 sb4Var = this.x;
        sb4Var.measure(makeMeasureSpec3, 0);
        if (this.M) {
            i4 = sb4Var.getMeasuredHeight();
        } else {
            i4 = 0;
        }
        this.b0 = i4;
        Layout layout = sb4Var.getLayout();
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
        int round = Math.round(gl.V1(this.T, i5, i6));
        this.w.measure(View.MeasureSpec.makeMeasureSpec(M10, 1073741824), View.MeasureSpec.makeMeasureSpec(round, 1073741824));
        this.s.measure(0, View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), 1073741824));
        if (z) {
            i7 = Math.round((1.0f - this.T) * gl.M(24.0f));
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
            float b = b((z77) arrayList.get(0));
            float f2 = M10;
            i8 = 0;
            float min = Math.min(f2 / b, Math.min(gl.M(420.0f), f2 * 1.25f));
            this.f0[0] = (int) Math.min(f2, b * min);
            this.d0 = (int) Math.max(min, gl.M(120.0f));
        } else {
            i8 = 0;
            float f3 = M10;
            this.d0 = (int) Math.min(gl.M(220.0f), 0.75f * f3);
            int i12 = 0;
            int i13 = 0;
            while (i12 < size2) {
                float b2 = b((z77) arrayList.get(i12));
                this.e0[i12] = i13;
                int[] iArr2 = this.f0;
                int i14 = i12;
                float f4 = this.d0;
                iArr2[i14] = (int) Math.min(f3, Math.max(f4 * 0.5f, Math.min(f4 * 1.6f, f4 * b2)));
                i13 = nm9.v(4.0f, this.f0[i14], i13);
                i12 = i14 + 1;
                size2 = size2;
                round = round;
                i11 = 1073741824;
            }
        }
        int i15 = round;
        int i16 = i11;
        this.y.measure(View.MeasureSpec.makeMeasureSpec(size, i16), View.MeasureSpec.makeMeasureSpec(this.d0, i16));
        int M11 = gl.M(36.0f);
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
                M6 = gl.M(8.0f) + gl.M(36.0f) + i18;
            } else {
                M6 = gl.M(40.0f);
            }
            i17 = M6 + this.d0;
        }
        this.W = rw6.e(12.0f, i17, gl.M(60.0f));
        int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(gl.M(18.0f), 1073741824);
        TextView textView2 = this.n;
        int i19 = i8;
        textView2.measure(i19, makeMeasureSpec4);
        textView.measure(i19, View.MeasureSpec.makeMeasureSpec(gl.M(18.0f), 1073741824));
        if (textView2.getVisibility() == 8) {
            M2 = 0;
        } else {
            M2 = gl.M(10.0f) + textView2.getMeasuredWidth();
        }
        this.f.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (gl.V1(f, rw6.y(28.0f, i10, ceil), ((M10 - ceil) - M2) - gl.M(8.0f)) / gl.S1(0.8666667f, 1.0f, this.S))), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), 1073741824));
        this.c.measure(View.MeasureSpec.makeMeasureSpec(gl.M(36.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(36.0f), 1073741824));
        int i20 = 0;
        while (true) {
            ne0[] ne0VarArr = this.d;
            if (i20 >= ne0VarArr.length) {
                break;
            }
            int i21 = this.P;
            if (i21 >= 3) {
                M4 = D;
            } else if (i21 == 2) {
                M4 = gl.M(48.0f);
            } else {
                M4 = gl.M(72.0f);
            }
            if (this.P >= 3 && i20 > 0) {
                M5 = D;
            } else {
                M5 = gl.M(72.0f);
            }
            if (i20 < this.P) {
                if (i20 < this.f0.length && f > 0.0f) {
                    M4 = Math.round(gl.V1(f, M4, iArr[i20]));
                    M5 = Math.round(gl.V1(f, M5, this.d0));
                }
            }
            ne0VarArr[i20].measure(View.MeasureSpec.makeMeasureSpec(M4, 1073741824), View.MeasureSpec.makeMeasureSpec(M5, 1073741824));
            i20++;
        }
        for (TextView textView3 : this.e) {
            if (this.P == 2) {
                M3 = gl.M(40.0f);
            } else {
                M3 = gl.M(64.0f);
            }
            textView3.measure(View.MeasureSpec.makeMeasureSpec(M3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(16.0f), 1073741824));
        }
        setMeasuredDimension(size, Math.round(gl.V1(f, this.V, this.W)));
    }

    public final void q(TextView textView, int i, int i2) {
        textView.setTextSize(i);
        cub.X(textView, i2, this.b);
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
        z77 z77Var;
        float f;
        boolean z;
        jb4 jb4Var = this.I;
        if (jb4Var != null && (z77Var = this.J) != null) {
            dq7 dq7Var = (dq7) jb4Var;
            hq7 hq7Var = dq7Var.v3;
            fq7 fq7Var = (fq7) hq7Var.V.get(hq7.Y0(dq7Var.n3, z77Var));
            if (fq7Var == null) {
                fq7Var = hq7Var.U;
            }
            float f2 = fq7Var.a;
            dq7 dq7Var2 = (dq7) this.I;
            fq7 fq7Var2 = (fq7) dq7Var2.v3.W.get(hq7.Y0(dq7Var2.n3, this.J));
            if (fq7Var2 != null) {
                f = fq7Var2.a;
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
                        if (z77.K4(((z77) arrayList.get(i)).k)) {
                            ImageReceiver imageReceiver = ((ne0) arrayList2.get(i)).getImageReceiver();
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
        cb4 cb4Var = this.l0;
        gl.r(cb4Var);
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
                if (z77.K4(((z77) arrayList.get(i2)).k)) {
                    km m = ((ne0) arrayList2.get(i2)).getImageReceiver().m();
                    if (m != null && (i = m.d[4]) > 0) {
                        int max = Math.max(0, (i - m.o()) / 1000);
                        gb4 gb4Var = (gb4) this.G.get(i2);
                        String h0 = gl.h0(max, false, false);
                        if (!gb4Var.a) {
                            gb4Var.a = true;
                            Drawable mutate = gb4Var.getContext().getResources().getDrawable(2131232824).mutate();
                            mutate.setBounds(0, 0, gl.M(14.0f), gl.M(14.0f));
                            gb4Var.setCompoundDrawablePadding(gl.M(2.0f));
                            gb4Var.setCompoundDrawables(mutate, null, null, null);
                        }
                        if (!TextUtils.equals(gb4Var.getText(), h0)) {
                            float measureText = gb4Var.getPaint().measureText(h0) + gb4Var.getCompoundPaddingLeft() + gb4Var.getCompoundPaddingRight();
                            if (gb4Var.getWidth() > 0 && measureText <= gb4Var.getWidth()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            gb4Var.b = z;
                            gb4Var.setText(h0);
                            gb4Var.b = false;
                        }
                    }
                    z2 = true;
                }
                i2++;
            }
            if (z2) {
                gl.e3(cb4Var, 250L);
            }
        }
    }

    public void setHost(jb4 jb4Var) {
        this.I = jb4Var;
    }

    public void setMessage(z77 z77Var) {
        o(z77Var, null);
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
