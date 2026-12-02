package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.PhotoViewer;
public final class sy2 extends FrameLayout implements ks3 {
    public int E;
    public StaticLayout F;
    public final int G;
    public StaticLayout H;
    public final int I;
    public StaticLayout J;
    public TLRPC.BotInlineResult K;
    public TLRPC.User L;
    public TLRPC.Document M;
    public int N;
    public TLRPC.Photo O;
    public TLRPC.PhotoSize P;
    public byte Q;
    public boolean R;
    public t87 S;
    public AnimatorSet T;
    public final Paint U;
    public final int V;
    public int W;
    public final ImageReceiver a;
    public final RadialProgress2 a0;
    public boolean b;
    public boolean b0;
    public final p66 c;
    public final di2 c0;
    public final int d;
    public ry2 d0;
    public Object e;
    public t51 e0;
    public final stb f;
    public boolean f0;
    public String g0;
    public w6d h;
    public boolean h0;
    public float i0;
    public final s20 j0;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    static {
        new AccelerateInterpolator(0.5f);
    }

    public sy2(stb stbVar, Context context, boolean z) {
        super(context);
        int i = ygc.t0;
        this.d = i;
        this.G = ol.M(7.0f);
        this.I = ol.M(27.0f);
        this.i0 = 1.0f;
        this.j0 = new s20(this, (byte) 2);
        this.f = stbVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.a = imageReceiver;
        imageReceiver.A1 = true;
        imageReceiver.m0(1);
        imageReceiver.w0 = true;
        this.c = new p66(0, stbVar);
        this.a0 = new RadialProgress2(this, null);
        this.V = ms3.q(i).k();
        setFocusable(true);
        if (z) {
            Paint paint = new Paint();
            this.U = paint;
            int i2 = xtb.Ci;
            paint.setColor(xtb.v0(i2, stbVar));
            di2 di2Var = new di2(21, stbVar, context);
            this.c0 = di2Var;
            di2Var.setVisibility(4);
            di2Var.b(-1, i2, xtb.k7);
            di2Var.setDrawUnchecked(false);
            di2Var.setDrawBackgroundAsArc(1);
            addView(di2Var, tye.d(24, 24.0f, 53, 0.0f, 1.0f, 1.0f, 0.0f));
        }
        setWillNotDraw(false);
    }

    private int getIconForCurrentState() {
        byte b = this.Q;
        RadialProgress2 radialProgress2 = this.a0;
        if (b != 3 && b != 5) {
            radialProgress2.g(xtb.cf, xtb.df, xtb.ef, xtb.ff);
            if (this.W != 1) {
                return 4;
            }
            return 10;
        }
        radialProgress2.g(xtb.Ze, xtb.af, xtb.ld, xtb.md);
        int i = this.W;
        if (i == 1) {
            return 1;
        }
        if (i == 2) {
            return 2;
        }
        if (i == 4) {
            return 3;
        }
        return 0;
    }

    @Override
    public final void B(boolean z) {
        f(true, z);
    }

    @Override
    public final void O(String str) {
        this.h0 = true;
        this.a0.o(true, 1.0f);
        f(false, true);
    }

    public final void a() {
        int i;
        byte b = this.Q;
        if (b == 3 || b == 5) {
            int i2 = this.W;
            RadialProgress2 radialProgress2 = this.a0;
            if (i2 == 0) {
                if (MediaController.y().U(this.S)) {
                    this.W = 1;
                    radialProgress2.setIcon(getIconForCurrentState(), false, true);
                    invalidate();
                }
            } else if (i2 == 1) {
                if (MediaController.y().T(this.S, true)) {
                    this.W = 0;
                    radialProgress2.setIcon(getIconForCurrentState(), false, true);
                    invalidate();
                }
            } else {
                int i3 = this.d;
                if (i2 == 2) {
                    radialProgress2.o(false, 0.0f);
                    if (this.M != null) {
                        qe4.H(i3).Z(this.M, this.K, 1, 0);
                    } else if (this.K.content instanceof TLRPC.TL_webDocument) {
                        i = 4;
                        qe4.H(i3).Y(null, null, b4d.c(this.K.content), null, null, null, null, 0L, 3, 1);
                        this.W = i;
                        radialProgress2.setIcon(getIconForCurrentState(), false, true);
                        invalidate();
                    }
                    i = 4;
                    this.W = i;
                    radialProgress2.setIcon(getIconForCurrentState(), false, true);
                    invalidate();
                } else if (i2 == 4) {
                    if (this.M != null) {
                        qe4.H(i3).g(this.M);
                    } else if (this.K.content instanceof TLRPC.TL_webDocument) {
                        qe4.H(i3).e(null, null, b4d.c(this.K.content), null, null, null);
                    }
                    this.W = 2;
                    radialProgress2.setIcon(getIconForCurrentState(), false, true);
                    invalidate();
                }
            }
        }
    }

    public final void b() {
        String str;
        String str2;
        this.S = null;
        this.Q = (byte) 0;
        TLRPC.Document document = this.M;
        if (document != null) {
            if (t87.s3(document, false)) {
                this.Q = (byte) 2;
            } else if (!t87.t4(this.M) && !t87.K2(this.M, true)) {
                if (t87.J3(this.M)) {
                    this.Q = (byte) 5;
                } else if (t87.P4(this.M)) {
                    this.Q = (byte) 3;
                }
            } else {
                this.Q = (byte) 6;
            }
        } else {
            TLRPC.BotInlineResult botInlineResult = this.K;
            if (botInlineResult != null) {
                if (botInlineResult.photo != null) {
                    this.Q = (byte) 7;
                } else if (botInlineResult.type.equals("audio")) {
                    this.Q = (byte) 5;
                } else if (this.K.type.equals("voice")) {
                    this.Q = (byte) 3;
                }
            }
        }
        byte b = this.Q;
        if (b != 3 && b != 5) {
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.out = true;
        tL_message.id = -Utilities.b.nextInt();
        tL_message.peer_id = new TLRPC.TL_peerUser();
        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
        tL_message.from_id = tL_peerUser;
        TLRPC.Peer peer = tL_message.peer_id;
        int i = this.d;
        long e = ygc.h(i).e();
        tL_peerUser.user_id = e;
        peer.user_id = e;
        tL_message.date = (int) (System.currentTimeMillis() / 1000);
        String str3 = "";
        tL_message.message = "";
        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
        tL_message.media = tL_messageMediaDocument;
        tL_messageMediaDocument.flags |= 3;
        tL_messageMediaDocument.document = new TLRPC.TL_document();
        TLRPC.MessageMedia messageMedia = tL_message.media;
        messageMedia.document.file_reference = new byte[0];
        tL_message.flags |= 768;
        TLRPC.Document document2 = this.M;
        if (document2 != null) {
            messageMedia.document = document2;
            tL_message.attachPath = "";
        } else {
            String str4 = this.K.content.url;
            String str5 = "ogg";
            if (this.Q != 5) {
                str = "ogg";
            } else {
                str = "mp3";
            }
            String x = cr5.x(str4, str);
            TLRPC.Document document3 = tL_message.media.document;
            document3.id = 0L;
            document3.access_hash = 0L;
            document3.date = tL_message.date;
            document3.mime_type = z00.i("audio/", x);
            TLRPC.Document document4 = tL_message.media.document;
            document4.size = 0L;
            document4.dc_id = 0;
            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
            tL_documentAttributeAudio.duration = t87.f1(this.K);
            TLRPC.BotInlineResult botInlineResult2 = this.K;
            String str6 = botInlineResult2.title;
            if (str6 == null) {
                str6 = "";
            }
            tL_documentAttributeAudio.title = str6;
            String str7 = botInlineResult2.description;
            if (str7 != null) {
                str3 = str7;
            }
            tL_documentAttributeAudio.performer = str3;
            tL_documentAttributeAudio.flags |= 3;
            if (this.Q == 3) {
                tL_documentAttributeAudio.voice = true;
            }
            tL_message.media.document.attributes.add(tL_documentAttributeAudio);
            TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
            StringBuilder sb = new StringBuilder();
            sb.append(Utilities.a(this.K.content.url));
            sb.append(".");
            String str8 = this.K.content.url;
            if (this.Q != 5) {
                str2 = "ogg";
            } else {
                str2 = "mp3";
            }
            sb.append(cr5.x(str8, str2));
            tL_documentAttributeFilename.file_name = sb.toString();
            tL_message.media.document.attributes.add(tL_documentAttributeFilename);
            File A = qe4.A(4);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Utilities.a(this.K.content.url));
            sb2.append(".");
            String str9 = this.K.content.url;
            if (this.Q == 5) {
                str5 = "mp3";
            }
            sb2.append(cr5.x(str9, str5));
            tL_message.attachPath = new File(A, sb2.toString()).getAbsolutePath();
        }
        this.S = new t87(i, tL_message, false, true);
    }

    public final void c(boolean z, boolean z2) {
        di2 di2Var = this.c0;
        if (di2Var == null) {
            return;
        }
        if (di2Var.getVisibility() != 0) {
            di2Var.setVisibility(0);
        }
        di2Var.a(z, z2);
        AnimatorSet animatorSet = this.T;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.T = null;
        }
        float f = 1.0f;
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.T = animatorSet2;
            if (z) {
                f = 0.81f;
            }
            animatorSet2.playTogether(ObjectAnimator.ofFloat(this, this.j0, f));
            this.T.setDuration(200L);
            this.T.addListener(new y7((byte) 25, this, z));
            this.T.start();
            return;
        }
        if (z) {
            f = 0.85f;
        }
        this.i0 = f;
        invalidate();
    }

    public final void d(int i, Object obj, TLRPC.Document document) {
        this.n = false;
        this.s = false;
        this.N = i;
        this.K = null;
        this.e = obj;
        this.M = document;
        this.O = null;
        this.R = true;
        this.y = true;
        b();
        this.Q = (byte) 2;
        requestLayout();
        this.g0 = null;
        this.h0 = false;
        this.f0 = false;
        f(false, false);
    }

    public final void e(TLRPC.BotInlineResult botInlineResult, TLRPC.User user, boolean z, boolean z2, boolean z3, boolean z4) {
        w6d w6dVar;
        this.n = z2;
        this.s = z3;
        this.L = user;
        this.K = botInlineResult;
        this.e = botInlineResult;
        if (botInlineResult != null) {
            this.M = botInlineResult.document;
            this.O = botInlineResult.photo;
        } else {
            this.M = null;
            this.O = null;
        }
        this.R = z;
        this.y = z4;
        w6d w6dVar2 = this.h;
        if (w6dVar2 != null && w6dVar2.r) {
            w6dVar2.r = false;
            w6dVar2.h.q(false);
            w6dVar2.h.r();
            c7d.r(w6dVar2.c);
        }
        if (botInlineResult != null && (botInlineResult.send_message instanceof TLRPC.TL_botInlineMessageWidget)) {
            w6dVar = new w6d(this, this.d, botInlineResult, this.f);
        } else {
            w6dVar = null;
        }
        this.h = w6dVar;
        b();
        if (z4) {
            this.Q = (byte) 2;
        }
        requestLayout();
        this.g0 = null;
        this.h0 = false;
        this.f0 = false;
        f(false, false);
    }

    public final void f(boolean z, boolean z2) {
        boolean containsKey;
        String str = this.g0;
        if (str == null && !this.f0) {
            this.f0 = true;
            Utilities.g.c(new qy2(this, z));
            this.a0.setIcon(4, z, false);
        } else if (TextUtils.isEmpty(str)) {
            this.W = -1;
            this.a0.setIcon(4, z, false);
        } else {
            if (this.M != null) {
                containsKey = qe4.H(this.d).U(this.g0);
            } else {
                cr5 z3 = cr5.z();
                containsKey = z3.C.containsKey(this.g0);
            }
            if (!containsKey && this.h0) {
                ms3.q(this.d).v(this);
                byte b = this.Q;
                if (b != 5 && b != 3) {
                    this.W = -1;
                } else {
                    boolean G = MediaController.y().G(this.S);
                    if (G && (!G || !MediaController.y().F())) {
                        this.W = 1;
                    } else {
                        this.W = 0;
                    }
                    this.a0.o(z2, 1.0f);
                }
            } else {
                ms3.q(this.d).a(this.g0, null, this);
                byte b2 = this.Q;
                float f = 0.0f;
                if (b2 != 5 && b2 != 3) {
                    this.W = 1;
                    Float s = cr5.z().s(this.g0);
                    if (s != null) {
                        f = s.floatValue();
                    }
                    this.a0.o(false, f);
                } else if (!containsKey) {
                    this.W = 2;
                } else {
                    this.W = 4;
                    Float s2 = cr5.z().s(this.g0);
                    RadialProgress2 radialProgress2 = this.a0;
                    if (s2 != null) {
                        radialProgress2.o(z2, s2.floatValue());
                    } else {
                        radialProgress2.o(z2, 0.0f);
                    }
                }
            }
            this.a0.setIcon(getIconForCurrentState(), z, z2);
            invalidate();
        }
    }

    public TLRPC.BotInlineResult getBotInlineResult() {
        return this.K;
    }

    public int getDate() {
        return this.N;
    }

    public TLRPC.Document getDocument() {
        return this.M;
    }

    public TLRPC.User getInlineBot() {
        return this.L;
    }

    public t87 getMessageObject() {
        return this.S;
    }

    @Override
    public int getObserverTag() {
        return this.V;
    }

    public Object getParentObject() {
        return this.e;
    }

    public ImageReceiver getPhotoImage() {
        return this.a;
    }

    public TLRPC.BotInlineResult getResult() {
        return this.K;
    }

    @Override
    public final void h(long j, long j2) {
        this.a0.o(true, Math.min(1.0f, ((float) j) / ((float) j2)));
        byte b = this.Q;
        if (b != 3 && b != 5) {
            if (this.W != 1) {
                f(false, true);
            }
        } else if (this.W != 4) {
            f(false, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        float f;
        super.onAttachedToWindow();
        if (this.a.I()) {
            f(false, false);
        }
        this.a0.e();
        if (this.h != null && getMeasuredWidth() > 0) {
            w6d w6dVar = this.h;
            int measuredWidth = getMeasuredWidth();
            if (this.R) {
                f = 4.0f;
            } else {
                f = 16.0f;
            }
            w6dVar.c(measuredWidth - ol.M(f));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.K();
        this.a0.f();
        ms3.q(this.d).v(this);
        w6d w6dVar = this.h;
        if (w6dVar != null && w6dVar.r) {
            w6dVar.r = false;
            w6dVar.h.q(false);
            w6dVar.h.r();
            c7d.r(w6dVar.c);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b;
        TLRPC.BotInlineResult botInlineResult;
        int i;
        float f;
        float f2;
        w6d w6dVar = this.h;
        float f3 = 8.0f;
        float f4 = 2.0f;
        if (w6dVar != null) {
            if (this.R) {
                f3 = 2.0f;
            }
            float M = ol.M(f3);
            if (!this.R) {
                f4 = 6.0f;
            }
            w6dVar.a(canvas, M, ol.M(f4));
            if (this.n && !this.R) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, xtb.j0);
                return;
            }
            return;
        }
        ImageReceiver imageReceiver = this.a;
        di2 di2Var = this.c0;
        if (di2Var != null && (di2Var.a.q || !imageReceiver.B() || imageReceiver.i1 != 1.0f || PhotoViewer.P0((t87) this.e))) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.U);
        }
        if (this.H != null) {
            canvas.save();
            if (pf6.a0) {
                f2 = 8.0f;
            } else {
                f2 = ol.C;
            }
            canvas.translate(ol.M(f2), this.G);
            this.H.draw(canvas);
            canvas.restore();
        }
        StaticLayout staticLayout = this.J;
        stb stbVar = this.f;
        if (staticLayout != null) {
            xtb.g3.setColor(xtb.v0(xtb.z6, stbVar));
            canvas.save();
            if (pf6.a0) {
                f = 8.0f;
            } else {
                f = ol.C;
            }
            canvas.translate(ol.M(f), this.I);
            this.J.draw(canvas);
            canvas.restore();
        }
        if (this.F != null) {
            xtb.g3.setColor(xtb.v0(xtb.J6, stbVar));
            canvas.save();
            if (!pf6.a0) {
                f3 = ol.C;
            }
            canvas.translate(ol.M(f3), this.E);
            this.F.draw(canvas);
            canvas.restore();
        }
        boolean z = this.R;
        RadialProgress2 radialProgress2 = this.a0;
        if (!z) {
            boolean z2 = this.b;
            p66 p66Var = this.c;
            if (z2 && !PhotoViewer.R0(this.K)) {
                p66Var.setAlpha((int) ((1.0f - imageReceiver.i1) * 255.0f));
            } else {
                p66Var.setAlpha(255);
            }
            byte b2 = this.Q;
            if (b2 != 3 && b2 != 5) {
                TLRPC.BotInlineResult botInlineResult2 = this.K;
                if (botInlineResult2 != null && botInlineResult2.type.equals("file")) {
                    int intrinsicWidth = xtb.m4.getIntrinsicWidth();
                    int intrinsicHeight = xtb.m4.getIntrinsicHeight();
                    int M2 = (int) (imageReceiver.L0 + ((ol.M(52.0f) - intrinsicWidth) / 2));
                    int M3 = (int) (imageReceiver.M0 + ((ol.M(52.0f) - intrinsicHeight) / 2));
                    float f5 = imageReceiver.L0;
                    canvas.drawRect(f5, imageReceiver.M0, ol.M(52.0f) + f5, imageReceiver.M0 + ol.M(52.0f), p66.k);
                    xtb.m4.setBounds(M2, M3, intrinsicWidth + M2, intrinsicHeight + M3);
                    xtb.m4.draw(canvas);
                } else {
                    TLRPC.BotInlineResult botInlineResult3 = this.K;
                    if (botInlineResult3 != null && (botInlineResult3.type.equals("audio") || this.K.type.equals("voice"))) {
                        int intrinsicWidth2 = xtb.n4.getIntrinsicWidth();
                        int intrinsicHeight2 = xtb.n4.getIntrinsicHeight();
                        int M4 = (int) (imageReceiver.L0 + ((ol.M(52.0f) - intrinsicWidth2) / 2));
                        int M5 = (int) (imageReceiver.M0 + ((ol.M(52.0f) - intrinsicHeight2) / 2));
                        float f6 = imageReceiver.L0;
                        canvas.drawRect(f6, imageReceiver.M0, ol.M(52.0f) + f6, imageReceiver.M0 + ol.M(52.0f), p66.k);
                        xtb.n4.setBounds(M4, M5, intrinsicWidth2 + M4, intrinsicHeight2 + M5);
                        xtb.n4.draw(canvas);
                    } else {
                        TLRPC.BotInlineResult botInlineResult4 = this.K;
                        if (botInlineResult4 != null && (botInlineResult4.type.equals("venue") || this.K.type.equals("geo"))) {
                            int intrinsicWidth3 = xtb.o4.getIntrinsicWidth();
                            int intrinsicHeight3 = xtb.o4.getIntrinsicHeight();
                            int M6 = (int) (imageReceiver.L0 + ((ol.M(52.0f) - intrinsicWidth3) / 2));
                            int M7 = (int) (imageReceiver.M0 + ((ol.M(52.0f) - intrinsicHeight3) / 2));
                            float f7 = imageReceiver.L0;
                            canvas.drawRect(f7, imageReceiver.M0, ol.M(52.0f) + f7, imageReceiver.M0 + ol.M(52.0f), p66.k);
                            xtb.o4.setBounds(M6, M7, intrinsicWidth3 + M6, intrinsicHeight3 + M7);
                            xtb.o4.draw(canvas);
                        } else {
                            p66Var.draw(canvas);
                        }
                    }
                }
            } else {
                if (this.r) {
                    i = xtb.ae;
                } else {
                    i = xtb.Zd;
                }
                radialProgress2.d = xtb.v0(i, stbVar);
                radialProgress2.draw(canvas);
            }
        } else {
            TLRPC.BotInlineResult botInlineResult5 = this.K;
            if (botInlineResult5 != null) {
                TLRPC.BotInlineMessage botInlineMessage = botInlineResult5.send_message;
                if ((botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaGeo) || (botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaVenue)) {
                    int intrinsicWidth4 = xtb.o4.getIntrinsicWidth();
                    int intrinsicHeight4 = xtb.o4.getIntrinsicHeight();
                    float f8 = imageReceiver.L0;
                    float f9 = imageReceiver.N0;
                    int z3 = (int) cq1.z(f9, intrinsicWidth4, 2.0f, f8);
                    float f10 = imageReceiver.M0;
                    float f11 = imageReceiver.O0;
                    int z4 = (int) cq1.z(f11, intrinsicHeight4, 2.0f, f10);
                    canvas.drawRect(f8, f10, f9 + f8, f10 + f11, p66.k);
                    xtb.o4.setBounds(z3, z4, intrinsicWidth4 + z3, intrinsicHeight4 + z4);
                    xtb.o4.draw(canvas);
                }
            }
        }
        if (this.b) {
            if (this.K != null) {
                imageReceiver.v0(!PhotoViewer.R0(botInlineResult), false);
            }
            canvas.save();
            float f12 = this.i0;
            t51 t51Var = this.e0;
            if (t51Var != null) {
                f12 *= t51Var.a(0.1f);
            }
            canvas.scale(f12, f12, getMeasuredWidth() / 2, getMeasuredHeight() / 2);
            imageReceiver.h(canvas, null);
            canvas.restore();
        }
        if (this.R && ((b = this.Q) == 7 || b == 2)) {
            radialProgress2.draw(canvas);
        }
        if (this.n && !this.R) {
            if (pf6.a0) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - ol.M(ol.C), getMeasuredHeight() - 1, xtb.j0);
            } else {
                canvas.drawLine(ol.M(ol.C), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, xtb.j0);
            }
        }
        if (this.s) {
            xtb.p4.setBounds(0, 0, getMeasuredWidth(), ol.M(3.0f));
            xtb.p4.draw(canvas);
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        boolean z2;
        String M0;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        switch (this.Q) {
            case 1:
                sb.append(pf6.M0(2131753960, null));
                break;
            case 2:
                sb.append(pf6.M0(2131753956, null));
                break;
            case 3:
                sb.append(pf6.M0(2131753967, null));
                break;
            case 4:
                sb.append(pf6.M0(2131753918, null));
                break;
            case 5:
                sb.append(pf6.M0(2131753937, null));
                break;
            case 6:
                sb.append(pf6.M0(2131753921, null));
                break;
            case 7:
                sb.append(pf6.M0(2131753933, null));
                break;
        }
        StaticLayout staticLayout = this.H;
        if (staticLayout != null && !TextUtils.isEmpty(staticLayout.getText())) {
            z = true;
        } else {
            z = false;
        }
        StaticLayout staticLayout2 = this.J;
        if (staticLayout2 != null && !TextUtils.isEmpty(staticLayout2.getText())) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.Q == 5 && z && z2) {
            sb.append(", ");
            sb.append(pf6.a0("AccDescrMusicInfo", null, 2131754827, this.J.getText(), this.H.getText()));
        } else {
            if (z) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(this.H.getText());
            }
            if (z2) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(this.J.getText());
            }
        }
        accessibilityNodeInfo.setText(sb);
        di2 di2Var = this.c0;
        if (di2Var != null && di2Var.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
        byte b = this.Q;
        if (b != 3 && b != 5) {
            return;
        }
        int iconForCurrentState = getIconForCurrentState();
        if (iconForCurrentState != 1) {
            if (iconForCurrentState != 2) {
                if (iconForCurrentState != 3) {
                    M0 = pf6.M0(2131754925, "AccActionPlay");
                } else {
                    M0 = pf6.M0(2131754937, "AccActionCancelDownload");
                }
            } else {
                M0 = pf6.M0(2131754934, "AccActionDownload");
            }
        } else {
            M0 = pf6.M0(2131754926, "AccActionPause");
        }
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, M0));
    }

    @Override
    public final void onMeasure(int r39, int r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sy2.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        TLRPC.WebDocument webDocument;
        if (!this.R && this.d0 != null && this.K != null) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            Typeface typeface = ol.a;
            byte b = this.Q;
            p66 p66Var = this.c;
            boolean z = true;
            if (b != 3 && b != 5) {
                TLRPC.BotInlineResult botInlineResult = this.K;
                if (botInlineResult != null && (webDocument = botInlineResult.content) != null && !TextUtils.isEmpty(webDocument.url)) {
                    if (motionEvent.getAction() == 0) {
                        if (p66Var.getBounds().contains(x, y)) {
                            this.r = true;
                        }
                    } else if (this.r) {
                        if (motionEvent.getAction() == 1) {
                            this.r = false;
                            playSoundEffect(0);
                            ((e57) this.d0).a.W.b.k(getResult());
                        } else if (motionEvent.getAction() == 3) {
                            this.r = false;
                        } else if (motionEvent.getAction() == 2 && !p66Var.getBounds().contains(x, y)) {
                            this.r = false;
                        }
                    }
                }
                z = false;
            } else {
                boolean contains = p66Var.getBounds().contains(x, y);
                int action = motionEvent.getAction();
                RadialProgress2 radialProgress2 = this.a0;
                if (action == 0) {
                    if (contains) {
                        this.r = true;
                        radialProgress2.n(true, false);
                        invalidate();
                    }
                } else if (this.r) {
                    if (motionEvent.getAction() == 1) {
                        this.r = false;
                        playSoundEffect(0);
                        a();
                        invalidate();
                    } else if (motionEvent.getAction() == 3) {
                        this.r = false;
                        invalidate();
                    } else if (motionEvent.getAction() == 2 && !contains) {
                        this.r = false;
                        invalidate();
                    }
                    radialProgress2.n(this.r, false);
                }
                z = false;
            }
            if (!z) {
                return super.onTouchEvent(motionEvent);
            }
            return z;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        byte b;
        if (i == 16 && ((b = this.Q) == 3 || b == 5)) {
            a();
            return true;
        }
        return super.performAccessibilityAction(i, bundle);
    }

    public void setCanPreviewGif(boolean z) {
        this.w = z;
    }

    public void setDelegate(ry2 ry2Var) {
        this.d0 = ry2Var;
    }

    public void setIsKeyboard(boolean z) {
        this.x = z;
    }

    @Override
    public void setPressed(boolean z) {
        boolean z2;
        super.setPressed(z);
        t51 t51Var = this.e0;
        if (t51Var != null) {
            if (!z && !this.b0) {
                z2 = false;
            } else {
                z2 = true;
            }
            t51Var.c(z2);
        }
    }

    public void setScaled(boolean z) {
        boolean z2;
        this.b0 = z;
        t51 t51Var = this.e0;
        if (t51Var != null) {
            if (!isPressed() && !this.b0) {
                z2 = false;
            } else {
                z2 = true;
            }
            t51Var.c(z2);
        }
    }

    @Override
    public final void m(long j, long j2) {
    }

    public sy2(Context context) {
        this(null, context, false);
    }
}
