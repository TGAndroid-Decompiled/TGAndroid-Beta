package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.Shader;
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
public final class la4 extends FrameLayout implements fv5 {
    public static final int o0 = 0;
    public final yc E;
    public final ArrayList F;
    public final ArrayList G;
    public final ArrayList H;
    public ia4 I;
    public y57 J;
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
    public final kqb b;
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
    public final ba4 l0;
    public boolean m0;
    public final TextView n;
    public boolean n0;
    public final fm r;
    public final TextView s;
    public final b6 w;
    public final ra4 x;
    public final ea4 y;

    public la4(int i, kqb kqbVar, Context context) {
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
        this.l0 = new ba4(this, (byte) 0);
        this.a = i;
        this.b = kqbVar;
        setWillNotDraw(false);
        de0 de0Var = new de0(context);
        this.c = de0Var;
        de0Var.setRoundRadius(gl.M(8.0f));
        addView(de0Var);
        int i4 = pqb.G6;
        TextView textView = new TextView(context);
        r(textView, 15, i4);
        this.f = textView;
        ep7.i(textView);
        textView.setTypeface(gl.o());
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        addView(textView);
        int i5 = pqb.q9;
        TextView textView2 = new TextView(context);
        r(textView2, 13, i5);
        this.h = textView2;
        textView2.setSingleLine(true);
        addView(textView2);
        TextView textView3 = new TextView(context);
        r(textView3, 13, i5);
        this.n = textView3;
        textView3.setSingleLine(true);
        textView3.setCompoundDrawablePadding(gl.M(3.0f));
        Drawable mutate = context.getDrawable(2131232432).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(pqb.v0(i5, kqbVar), PorterDuff.Mode.SRC_IN));
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        textView3.setCompoundDrawables(mutate, null, null, null);
        addView(textView3);
        fm fmVar = new fm(context);
        fmVar.setCacheType(26);
        r(fmVar, 15, pqb.g9);
        this.r = fmVar;
        ep7.i(fmVar);
        fmVar.setMaxLines(3);
        fmVar.setEllipsize(truncateAt);
        if (sc6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        fmVar.setGravity(i2 | 48);
        addView(fmVar);
        b6 b6Var = new b6(context, (byte) 13);
        this.w = b6Var;
        final ra4 ra4Var = new ra4(context, kqbVar);
        this.x = ra4Var;
        ra4Var.setMonoCopier(new ca4(this));
        ra4Var.setOnLinkPressListener(new r76(this) {
            public final la4 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                y57 y57Var;
                boolean b;
                String url;
                byte b2 = r3;
                la4 la4Var = this.b;
                switch (b2) {
                    case 0:
                        ia4 ia4Var = la4Var.I;
                        if (ia4Var != null && (y57Var = la4Var.J) != null) {
                            if (!((vn7) ia4Var).Q1(y57Var, clickableSpan)) {
                                ((vn7) la4Var.I).q3.f(ra4Var, la4Var.J, la4Var.K, clickableSpan, false);
                                return;
                            }
                            return;
                        }
                        clickableSpan.onClick(la4Var.x);
                        return;
                    default:
                        if (la4Var.I != null && la4Var.J != null) {
                            ra4 ra4Var2 = ra4Var;
                            ra4Var2.performHapticFeedback(0);
                            ia4 ia4Var2 = la4Var.I;
                            y57 y57Var2 = la4Var.J;
                            ArrayList arrayList = la4Var.K;
                            vn7 vn7Var = (vn7) ia4Var2;
                            zn7 zn7Var = vn7Var.t3;
                            xn7 xn7Var = (xn7) zn7Var.V.get(zn7.E0(vn7Var.n3, y57Var2));
                            if (xn7Var != null) {
                                b = xn7Var.b();
                            } else {
                                b = zn7Var.U.b();
                            }
                            if (!b) {
                                go7 go7Var = vn7Var.q3;
                                zn7 zn7Var2 = go7Var.a;
                                if (clickableSpan != null && zn7Var2.getParentActivity() != null) {
                                    if (clickableSpan instanceof abc) {
                                        if (!go7Var.c(y57Var2, clickableSpan)) {
                                            go7Var.f(ra4Var2, y57Var2, arrayList, clickableSpan, true);
                                            return;
                                        }
                                        return;
                                    } else if (clickableSpan instanceof lp4) {
                                        lp4 lp4Var = (lp4) clickableSpan;
                                        go7Var.j(ra4Var2, y57Var2, arrayList, lp4Var, lp4Var.b);
                                        return;
                                    } else if (clickableSpan instanceof xac) {
                                        String url2 = ((xac) clickableSpan).getURL();
                                        if (url2 != null) {
                                            if (url2.startsWith("tel:")) {
                                                go7Var.l(ra4Var2, clickableSpan, url2.substring(4));
                                                return;
                                            } else if (url2.startsWith("tonaddress:")) {
                                                go7Var.m(ra4Var2, clickableSpan, url2.substring(11));
                                                return;
                                            } else if (url2.startsWith("card:")) {
                                                go7Var.i(ra4Var2, clickableSpan, url2.substring(5));
                                                return;
                                            } else if (!url2.startsWith("/") && !url2.startsWith("video") && !url2.startsWith("audio")) {
                                                if (url2.startsWith("@")) {
                                                    String substring = url2.substring(1);
                                                    dt1 d = go7Var.d(ra4Var2, clickableSpan);
                                                    TLObject c2 = go7Var.a().c2(substring);
                                                    rm1 rm1Var = new rm1(go7Var, d, ra4Var2, substring, clickableSpan, (byte) 7);
                                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(zn7Var2.getCurrentAccount());
                                                    TL_account.checkUsername checkusername = new TL_account.checkUsername();
                                                    checkusername.username = substring;
                                                    d.b = new jt2(connectionsManager, connectionsManager.sendRequest(checkusername, new mn0(go7Var, c2, rm1Var, substring, connectionsManager, d, (byte) 3)), (byte) 2);
                                                    d.d();
                                                    return;
                                                }
                                                go7Var.k(ra4Var2, y57Var2, arrayList, clickableSpan, url2);
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        return;
                                    } else if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                        if (url.startsWith("tel:")) {
                                            go7Var.l(ra4Var2, clickableSpan, url.substring(4));
                                            return;
                                        } else {
                                            go7Var.k(ra4Var2, y57Var2, arrayList, clickableSpan, url);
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
        ra4Var.setOnLinkLongPressListener(new r76(this) {
            public final la4 b;

            {
                this.b = this;
            }

            @Override
            public final void a(ClickableSpan clickableSpan) {
                y57 y57Var;
                boolean b;
                String url;
                byte b2 = r3;
                la4 la4Var = this.b;
                switch (b2) {
                    case 0:
                        ia4 ia4Var = la4Var.I;
                        if (ia4Var != null && (y57Var = la4Var.J) != null) {
                            if (!((vn7) ia4Var).Q1(y57Var, clickableSpan)) {
                                ((vn7) la4Var.I).q3.f(ra4Var, la4Var.J, la4Var.K, clickableSpan, false);
                                return;
                            }
                            return;
                        }
                        clickableSpan.onClick(la4Var.x);
                        return;
                    default:
                        if (la4Var.I != null && la4Var.J != null) {
                            ra4 ra4Var2 = ra4Var;
                            ra4Var2.performHapticFeedback(0);
                            ia4 ia4Var2 = la4Var.I;
                            y57 y57Var2 = la4Var.J;
                            ArrayList arrayList = la4Var.K;
                            vn7 vn7Var = (vn7) ia4Var2;
                            zn7 zn7Var = vn7Var.t3;
                            xn7 xn7Var = (xn7) zn7Var.V.get(zn7.E0(vn7Var.n3, y57Var2));
                            if (xn7Var != null) {
                                b = xn7Var.b();
                            } else {
                                b = zn7Var.U.b();
                            }
                            if (!b) {
                                go7 go7Var = vn7Var.q3;
                                zn7 zn7Var2 = go7Var.a;
                                if (clickableSpan != null && zn7Var2.getParentActivity() != null) {
                                    if (clickableSpan instanceof abc) {
                                        if (!go7Var.c(y57Var2, clickableSpan)) {
                                            go7Var.f(ra4Var2, y57Var2, arrayList, clickableSpan, true);
                                            return;
                                        }
                                        return;
                                    } else if (clickableSpan instanceof lp4) {
                                        lp4 lp4Var = (lp4) clickableSpan;
                                        go7Var.j(ra4Var2, y57Var2, arrayList, lp4Var, lp4Var.b);
                                        return;
                                    } else if (clickableSpan instanceof xac) {
                                        String url2 = ((xac) clickableSpan).getURL();
                                        if (url2 != null) {
                                            if (url2.startsWith("tel:")) {
                                                go7Var.l(ra4Var2, clickableSpan, url2.substring(4));
                                                return;
                                            } else if (url2.startsWith("tonaddress:")) {
                                                go7Var.m(ra4Var2, clickableSpan, url2.substring(11));
                                                return;
                                            } else if (url2.startsWith("card:")) {
                                                go7Var.i(ra4Var2, clickableSpan, url2.substring(5));
                                                return;
                                            } else if (!url2.startsWith("/") && !url2.startsWith("video") && !url2.startsWith("audio")) {
                                                if (url2.startsWith("@")) {
                                                    String substring = url2.substring(1);
                                                    dt1 d = go7Var.d(ra4Var2, clickableSpan);
                                                    TLObject c2 = go7Var.a().c2(substring);
                                                    rm1 rm1Var = new rm1(go7Var, d, ra4Var2, substring, clickableSpan, (byte) 7);
                                                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(zn7Var2.getCurrentAccount());
                                                    TL_account.checkUsername checkusername = new TL_account.checkUsername();
                                                    checkusername.username = substring;
                                                    d.b = new jt2(connectionsManager, connectionsManager.sendRequest(checkusername, new mn0(go7Var, c2, rm1Var, substring, connectionsManager, d, (byte) 3)), (byte) 2);
                                                    d.d();
                                                    return;
                                                }
                                                go7Var.k(ra4Var2, y57Var2, arrayList, clickableSpan, url2);
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                        return;
                                    } else if ((clickableSpan instanceof URLSpan) && (url = ((URLSpan) clickableSpan).getURL()) != null) {
                                        if (url.startsWith("tel:")) {
                                            go7Var.l(ra4Var2, clickableSpan, url.substring(4));
                                            return;
                                        } else {
                                            go7Var.k(ra4Var2, y57Var2, arrayList, clickableSpan, url);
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
        ra4Var.setTextSize(16.0f);
        nrb.X(ra4Var, i4, kqbVar);
        ra4Var.setLinkTextColor(pqb.v0(pqb.J6, kqbVar));
        ra4Var.setIncludeFontPadding(false);
        ra4Var.setGravity((sc6.a0 ? 5 : 3) | 48);
        ep7.i(ra4Var);
        b6Var.addView(ra4Var);
        addView(b6Var);
        int i6 = pqb.n6;
        TextView textView4 = new TextView(context);
        r(textView4, 15, i6);
        this.s = textView4;
        textView4.setText(sc6.M0(2131745059, null));
        textView4.setSingleLine(true);
        addView(textView4);
        yc ycVar = new yc((byte) 20, context, this);
        this.E = ycVar;
        ea4 ea4Var = new ea4(context, (byte) 0);
        this.y = ea4Var;
        ea4Var.setHorizontalScrollBarEnabled(false);
        ea4Var.setLayoutDirection(0);
        ea4Var.addView(ycVar, new FrameLayout.LayoutParams(-2, -1));
        ea4Var.setVisibility(4);
        ea4Var.setOnScrollChangeListener(new dv(this, (byte) 1));
        addView(ea4Var);
        int i7 = 0;
        while (true) {
            de0[] de0VarArr = this.d;
            if (i7 >= de0VarArr.length) {
                break;
            }
            de0 de0Var2 = new de0(context);
            de0VarArr[i7] = de0Var2;
            de0Var2.setRoundRadius(gl.M(8.0f));
            de0Var2.getImageReceiver().l1 = (byte) 1;
            addView(de0Var2);
            i7++;
        }
        while (true) {
            TextView[] textViewArr = this.e;
            if (i3 < textViewArr.length) {
                fa4 g = g(context);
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

    public static float b(y57 y57Var) {
        int i;
        int i2;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TLRPC.Document F0 = y57Var.F0();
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
            TLRPC.Photo m = m(y57Var);
            TLRPC.PhotoSize photoSize = null;
            if (m != null) {
                arrayList = m.sizes;
            } else if (F0 != null) {
                arrayList = F0.thumbs;
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                photoSize = tc4.x(arrayList, gl.Z0(false), false, null, false);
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
        if (sc6.a0) {
            f = 14.0f;
        } else {
            f = 60.0f;
        }
        return gl.M(f);
    }

    public static boolean i(y57 y57Var) {
        if (y57Var.I1 != null) {
            return true;
        }
        TLRPC.Photo m = m(y57Var);
        if (m != null) {
            return !m.sizes.isEmpty();
        }
        TLRPC.Document F0 = y57Var.F0();
        if (F0 != null && !F0.thumbs.isEmpty()) {
            return true;
        }
        return false;
    }

    public static TLRPC.Photo m(y57 y57Var) {
        TLRPC.Photo photo;
        TLRPC.WebPage webPage;
        TLRPC.Message message = y57Var.k;
        if (message != null && message.rich_message != null) {
            return y57.C1(message);
        }
        TLRPC.MessageMedia n1 = y57.n1(message);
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

    public static void o(View view, float f) {
        Shader.TileMode tileMode;
        RenderEffect createBlurEffect;
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        float M = gl.M(10.0f) * f;
        if (M >= 1.0f) {
            tileMode = Shader.TileMode.DECAL;
            createBlurEffect = RenderEffect.createBlurEffect(M, M, tileMode);
        } else {
            createBlurEffect = null;
        }
        view.setRenderEffect(createBlurEffect);
    }

    public static boolean q(defpackage.de0 r13, defpackage.y57 r14, int r15, boolean r16, java.lang.String r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.la4.q(de0, y57, int, boolean, java.lang.String, boolean):boolean");
    }

    public static String u(y57 y57Var) {
        TLRPC.Document F0 = y57Var.F0();
        if (y57.K4(y57Var.k) && F0 != null) {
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

    public static java.lang.CharSequence v(int r2, android.text.TextPaint r3, java.lang.CharSequence r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.la4.v(int, android.text.TextPaint, java.lang.CharSequence):java.lang.CharSequence");
    }

    public final void a(boolean z) {
        int M = gl.M(8.0f);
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

    public final boolean c(y57 y57Var) {
        if (y57.K4(y57Var.k) && !y57Var.g4()) {
            boolean z = kha.a;
            if (l96.e(1024) && !y57Var.x3() && !y57Var.t2()) {
                if (!y57Var.z0 && !y57Var.y0) {
                    if (y57Var.B() && vq3.q(this.a).d(y57Var)) {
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
        if (this.Q && !this.m0) {
            float V1 = gl.V1(this.S, gl.M(14.0f), gl.M(60.0f));
            if (sc6.a0) {
                canvas.drawLine(0.0f, getHeight() - 1, getWidth() - V1, getHeight() - 1, pqb.j0);
            } else {
                canvas.drawLine(V1, getHeight() - 1, getWidth(), getHeight() - 1, pqb.j0);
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
        boolean z = sc6.a0;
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
        int i = pqb.Fi;
        kqb kqbVar = this.b;
        int v0 = pqb.v0(i, kqbVar);
        Paint paint = this.i0;
        paint.setColor(v0);
        float f6 = height;
        canvas.drawRect(f2, 0.0f, f, f6, paint);
        if (this.k0 == null) {
            Drawable mutate = getContext().getDrawable(2131232455).mutate();
            this.k0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        String M0 = sc6.M0(2131747989, null);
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
        paint.setColor(pqb.v0(pqb.d6, kqbVar));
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
        this.m0 = true;
        draw(canvas);
        this.m0 = false;
    }

    public final fa4 g(Context context) {
        ?? textView = new TextView(context);
        r(textView, 12, pqb.G6);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
        textView.setBackground(pqb.b0(gl.M(4.0f), Integer.MIN_VALUE));
        return textView;
    }

    @Override
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public ArrayList<y57> getMedia() {
        return this.H;
    }

    public y57 getMessage() {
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
            if (i < arrayList.size() && ((de0) arrayList.get(i)).getImageReceiver().C()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void k() {
        int min;
        if (!this.N) {
            ArrayList arrayList = this.H;
            if (!arrayList.isEmpty()) {
                this.N = true;
                if (this.g0.length != arrayList.size()) {
                    this.g0 = new String[arrayList.size()];
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    String[] strArr = this.g0;
                    Point point = gl.q;
                    strArr[i] = ((int) (Math.min(point.x, point.y) / gl.p)) + "_" + ((int) (min * 1.34f));
                    y57 y57Var = (y57) arrayList.get(i);
                    boolean c = c(y57Var);
                    ArrayList arrayList2 = this.F;
                    if (c) {
                        String str = this.g0[i];
                        TLRPC.Document F0 = y57Var.F0();
                        io5 io5Var = null;
                        TLRPC.PhotoSize x = tc4.x(F0.thumbs, gl.Z0(false), false, null, true);
                        TLRPC.PhotoSize x2 = tc4.x(F0.thumbs, 40, false, null, false);
                        ImageReceiver imageReceiver = ((de0) arrayList2.get(i)).getImageReceiver();
                        imageReceiver.x0 = true;
                        imageReceiver.u0 = true;
                        imageReceiver.M(1);
                        io5 b = io5.b(F0);
                        io5 c2 = io5.c(x, F0);
                        if (x2 != null && x2 != x) {
                            io5Var = io5.c(x2, F0);
                        }
                        imageReceiver.Y(b, "g", c2, str, io5Var, me4.o(str, "_b"), y57Var.I1, F0.size, null, y57Var, 0);
                        imageReceiver.w0(false);
                    } else {
                        q((de0) arrayList2.get(i), y57Var, gl.Z0(false), false, this.g0[i], false);
                    }
                }
                for (int i2 = 0; i2 < this.P && i2 < arrayList.size(); i2++) {
                    q(this.d[i2], (y57) arrayList.get(i2), gl.Z0(false), false, this.g0[i2], true);
                }
                t();
            }
        }
    }

    public final void l(View view, float f, float f2, float f3) {
        float f4;
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (sc6.a0) {
            f4 = measuredWidth;
        } else {
            f4 = 0.0f;
        }
        view.setPivotX(f4);
        view.setPivotY(0.0f);
        view.setScaleX(f3);
        view.setScaleY(f3);
        if (sc6.a0) {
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
        if (this.N) {
            t();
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
        boolean z4 = sc6.a0;
        int M3 = gl.M(18.0f);
        de0 de0Var = this.c;
        de0Var.setRoundRadius(M3);
        l(de0Var, gl.M(14.0f), gl.V1(f6, gl.M(10.0f), gl.M(12.0f)), gl.S1(16.0f, 36.0f, f6) / 36.0f);
        float f7 = 1.0f;
        float S1 = gl.S1(0.8666667f, 1.0f, this.S);
        TextView textView = this.f;
        textView.setTextColor(en2.f(f6, pqb.v0(pqb.G6, this.b), this.R));
        l(textView, gl.V1(f6, gl.M(36.0f), gl.M(60.0f)), gl.V1(f6, gl.M(18.0f), gl.M(22.0f)) - ((textView.getMeasuredHeight() * S1) / 2.0f), S1);
        float M4 = gl.M(36.0f);
        View view = this.h;
        float S12 = gl.S1(M4 + (textView.getMeasuredWidth() * S1) + gl.M(6.0f), (measuredWidth2 - gl.M(14.0f)) - view.getMeasuredWidth(), f6);
        l(view, S12, gl.V1(f6, gl.M(18.0f), gl.M(22.0f)) - (view.getMeasuredHeight() / 2.0f), 1.0f);
        float S13 = gl.S1(0.7f, 1.0f, f6);
        float M5 = S12 - gl.M(10.0f);
        View view2 = this.n;
        l(view2, M5 - view2.getMeasuredWidth(), ((view.getMeasuredHeight() - view2.getMeasuredHeight()) / 2.0f) + (gl.V1(f6, gl.M(18.0f), gl.M(22.0f)) - (view.getMeasuredHeight() / 2.0f)), 1.0f);
        if (sc6.a0) {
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
        view3.setAlpha(this.U * (1.0f - n));
        o(view3, n);
        float S15 = gl.S1(0.875f, 1.0f, f6);
        View view4 = this.w;
        l(view4, V1, V12, S15);
        ra4 ra4Var = this.x;
        ra4Var.layout(0, 0, ra4Var.getMeasuredWidth(), ra4Var.getMeasuredHeight());
        view4.setAlpha(n2);
        if (this.M && n2 > 0.0f) {
            i6 = 0;
        } else {
            i6 = 4;
        }
        view4.setVisibility(i6);
        o(view4, 1.0f - n2);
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
        ea4 ea4Var = this.y;
        ea4Var.layout(0, M, measuredWidth2, ea4Var.getMeasuredHeight() + M);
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
        ea4Var.setVisibility(i9);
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
                de0VarArr[i14].setRoundRadius(Math.round(gl.V1(f6, gl.M(f8), gl.M(10.0f))));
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
        int D = km8.D(2.0f, gl.M(72.0f), 2);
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
                y = ck9.y(52.0f, i16, i10);
            }
            if (i11 > 0 && i16 < this.e0.length) {
                y = gl.S1(y, (h() + this.e0[i16]) - ea4Var.getScrollX(), f6);
                f9 = gl.S1(f9, M, f6);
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
                int right = de0Var4.getRight() - gl.M(4.0f);
                int bottom = de0Var4.getBottom() - gl.M(4.0f);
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
        int D = km8.D(2.0f, gl.M(72.0f), 2);
        int M9 = gl.M((this.a0 * 19) + 42);
        if (this.L) {
            i3 = gl.M(94.0f);
        } else {
            i3 = 0;
        }
        this.V = Math.max(M9, i3);
        int M10 = size - gl.M(74.0f);
        int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(M10, 1073741824);
        ra4 ra4Var = this.x;
        ra4Var.measure(makeMeasureSpec3, 0);
        if (this.M) {
            i4 = ra4Var.getMeasuredHeight();
        } else {
            i4 = 0;
        }
        this.b0 = i4;
        Layout layout = ra4Var.getLayout();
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
            float b = b((y57) arrayList.get(0));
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
                float b2 = b((y57) arrayList.get(i12));
                this.e0[i12] = i13;
                int[] iArr2 = this.f0;
                int i14 = i12;
                float f4 = this.d0;
                iArr2[i14] = (int) Math.min(f3, Math.max(f4 * 0.5f, Math.min(f4 * 1.6f, f4 * b2)));
                i13 = ck9.w(4.0f, this.f0[i14], i13);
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
        this.W = uv6.e(12.0f, i17, gl.M(60.0f));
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
        this.f.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (gl.V1(f, uv6.x(28.0f, i10, ceil), ((M10 - ceil) - M2) - gl.M(8.0f)) / gl.S1(0.8666667f, 1.0f, this.S))), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), 1073741824));
        this.c.measure(View.MeasureSpec.makeMeasureSpec(gl.M(36.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(36.0f), 1073741824));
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
            de0VarArr[i20].measure(View.MeasureSpec.makeMeasureSpec(M4, 1073741824), View.MeasureSpec.makeMeasureSpec(M5, 1073741824));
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

    public final void p(defpackage.y57 r35, java.util.ArrayList r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.la4.p(y57, java.util.ArrayList):void");
    }

    public final void r(TextView textView, int i, int i2) {
        textView.setTextSize(i);
        nrb.X(textView, i2, this.b);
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

    public final void s() {
        y57 y57Var;
        float f;
        ia4 ia4Var = this.I;
        if (ia4Var != null && (y57Var = this.J) != null) {
            vn7 vn7Var = (vn7) ia4Var;
            zn7 zn7Var = vn7Var.t3;
            xn7 xn7Var = (xn7) zn7Var.V.get(zn7.E0(vn7Var.n3, y57Var));
            if (xn7Var == null) {
                xn7Var = zn7Var.U;
            }
            float f2 = xn7Var.a;
            vn7 vn7Var2 = (vn7) this.I;
            xn7 xn7Var2 = (xn7) vn7Var2.t3.W.get(zn7.E0(vn7Var2.n3, this.J));
            if (xn7Var2 != null) {
                f = xn7Var2.a;
            } else {
                f = 0.0f;
            }
            float max = Math.max(0.0f, Math.min(1.0f, f2));
            float max2 = Math.max(0.0f, Math.min(1.0f, f));
            if (this.S != max || this.T != max2) {
                this.S = max;
                this.T = max2;
                requestLayout();
                invalidate();
            }
        }
    }

    public void setHost(ia4 ia4Var) {
        this.I = ia4Var;
    }

    public void setMessage(y57 y57Var) {
        p(y57Var, null);
    }

    @Override
    public void setScrimHidden(boolean z) {
        if (this.n0 != z) {
            this.n0 = z;
            if (getParent() instanceof View) {
                ((View) getParent()).invalidate();
            }
        }
    }

    public final void t() {
        int i;
        boolean z;
        ba4 ba4Var = this.l0;
        gl.r(ba4Var);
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
                if (y57.K4(((y57) arrayList.get(i2)).k)) {
                    km m = ((de0) arrayList2.get(i2)).getImageReceiver().m();
                    if (m != null && (i = m.d[4]) > 0) {
                        int max = Math.max(0, (i - m.o()) / 1000);
                        fa4 fa4Var = (fa4) this.G.get(i2);
                        String h0 = gl.h0(max, false, false);
                        if (!fa4Var.a) {
                            fa4Var.a = true;
                            Drawable mutate = fa4Var.getContext().getResources().getDrawable(2131232823).mutate();
                            mutate.setBounds(0, 0, gl.M(14.0f), gl.M(14.0f));
                            fa4Var.setCompoundDrawablePadding(gl.M(2.0f));
                            fa4Var.setCompoundDrawables(mutate, null, null, null);
                        }
                        if (!TextUtils.equals(fa4Var.getText(), h0)) {
                            float measureText = fa4Var.getPaint().measureText(h0) + fa4Var.getCompoundPaddingLeft() + fa4Var.getCompoundPaddingRight();
                            if (fa4Var.getWidth() > 0 && measureText <= fa4Var.getWidth()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            fa4Var.b = z;
                            fa4Var.setText(h0);
                            fa4Var.b = false;
                        }
                    }
                    z2 = true;
                }
                i2++;
            }
            if (z2) {
                gl.e3(ba4Var, 250L);
            }
        }
    }
}
