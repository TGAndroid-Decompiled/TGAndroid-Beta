package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.car.app.FailureResponse;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.utils.e;
import com.google.android.gms.tasks.OnSuccessListener;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.c0;
import org.telegram.ui.d0;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.RtpSender;
public final class ue8 implements NativeLifecycleLock.NativeCallable, an7, um3, bk9, z52, re, y1a, y5f, gmb, fu5, znf, tm7, x11, OnSuccessListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ue8(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
        this.a = b;
        this.b = iOnDoneCallback;
        this.d = obj;
        this.c = str;
    }

    @Override
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        int i;
        zoe zoeVar = (zoe) this.b;
        hg2 hg2Var = (hg2) this.c;
        m4d m4dVar = (m4d) this.d;
        cu5 o = imageReceiver.o();
        if (z && o != null && (bitmap = o.c) != null) {
            Drawable drawable = hg2Var.b;
            if (drawable instanceof bp7) {
                bp7 bp7Var = (bp7) drawable;
                n4d n4dVar = m4dVar.settings;
                if (n4dVar != null && n4dVar.intensity < 0) {
                    i = -100;
                } else {
                    i = 100;
                }
                bp7Var.v(i, zoe.f(bitmap));
                bp7Var.w(zoeVar.P);
                zoeVar.invalidate();
            }
        }
    }

    @Override
    public final boolean K() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void a(String str) {
        og8 og8Var = (og8) this.b;
        tg8 tg8Var = og8Var.x;
        tg8Var.getStoriesController().q(tg8Var.f1, str, new wy6(og8Var, (TL_stories.StoryItem) this.c, (y73) this.d, (byte) 7));
    }

    @Override
    public final java.lang.Object apply(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ue8.apply(java.lang.Object):java.lang.Object");
    }

    @Override
    public final void b(aof aofVar) {
        String M0;
        jlf jlfVar = (jlf) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        bof bofVar = (bof) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            nm.r(jlfVar.V0);
            jlfVar.U0 = false;
            if (jlfVar.z0.isTouchExplorationEnabled()) {
                if (voIPService.isFrontFaceCamera()) {
                    M0 = fj6.M0(2131754726, null);
                } else {
                    M0 = fj6.M0(2131754725, null);
                }
                aofVar.announceForAccessibility(M0);
            }
            bofVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override
    public final void c(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        qq9 qq9Var = (qq9) this.b;
        nm0 nm0Var = (nm0) this.c;
        w22 w22Var = (w22) this.d;
        if (messageMedia != null && messageMedia.geo != null) {
            uq9 uq9Var = qq9Var.T.U3;
            if (uq9Var != null) {
                uq9Var.d();
            }
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) nm0Var.b;
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
                pageblockmap.w = 600;
                pageblockmap.h = 400;
            }
            uq9 uq9Var2 = qq9Var.T.U3;
            if (uq9Var2 != null) {
                uq9Var2.h();
            }
            w22Var.W(true);
            qq9Var.T.post(new xp9(qq9Var, nm0Var, (byte) 0));
        }
    }

    @Override
    public final void mo24call() {
        z41 z41Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
        switch (b) {
            case 4:
                String str = (String) obj;
                if (obj2 == null) {
                    z41Var = null;
                } else {
                    try {
                        z41Var = new z41(obj2);
                    } catch (m51 e) {
                        e.f(iOnDoneCallback, str, e);
                        return;
                    }
                }
                iOnDoneCallback.onSuccess(z41Var);
                return;
            default:
                String str2 = (String) obj;
                try {
                    iOnDoneCallback.onFailure(new z41(new FailureResponse((Exception) obj2)));
                    return;
                } catch (m51 e2) {
                    Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str2), e2);
                    return;
                }
        }
    }

    @Override
    public final void f(p5c p5cVar) {
        ((yba) this.b).U0((k2d) this.c, p5cVar, (TwoStepVerificationActivity) this.d);
    }

    @Override
    public final void k(Canvas canvas, RectF rectF, float f) {
        qsa qsaVar = (qsa) this.b;
        jg9 jg9Var = (jg9) this.c;
        int[] iArr = (int[]) this.d;
        qsaVar.d(canvas, rectF, f);
        qsaVar.g(canvas, rectF, f);
        if (qsaVar.h) {
            qsaVar.c(canvas, rectF, f);
        } else {
            qsaVar.f(canvas, rectF, f);
        }
        if (jg9Var != null && jg9Var.e0 && jg9Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            jg9Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void n(boolean z) {
        bxb bxbVar = (bxb) this.b;
        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.c;
        ulf.l(bxbVar, null, true, null, eVar.getParentActivity(), eVar, (j5) this.d);
    }

    @Override
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((oe2) this.c, (NativeInstance) this.d);
    }

    @Override
    public final void onSuccess(Object obj) {
        ule uleVar;
        float f;
        vn2 vn2Var = (vn2) this.b;
        Integer num = (Integer) obj;
        ug4.b("wear-auth: /answer delivered to " + ((String) vn2Var.e));
        ((w61) this.c).setLoading(false);
        int i = ((int[]) this.d)[0];
        ArrayList arrayList = (ArrayList) vn2Var.d;
        if (arrayList != null && !arrayList.isEmpty()) {
            Context context = LaunchActivity.N1;
            if (context == null) {
                context = a.b;
            }
            if (context != null) {
                org.telegram.ui.ActionBar.e T = LaunchActivity.T();
                if (T != null) {
                    uleVar = T.getResourceProvider();
                } else {
                    uleVar = null;
                }
                dz0 dz0Var = zxf.c;
                if (dz0Var != null) {
                    dz0Var.dismiss();
                    zxf.c = null;
                }
                dz0 h = y69.h(1, uleVar, context, false);
                FrameLayout frameLayout = new FrameLayout(context);
                h.Q = frameLayout;
                LinearLayout j = y69.j(context, 1);
                frameLayout.addView(j, euh.e(-1, -1, 119));
                TextView b = s3i.b(context, 20.0f, yle.d5, true, uleVar);
                y69.p(b, 17, null, 2131742258);
                j.addView(b, euh.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    kz3 f2 = oz3.f((String) arrayList.get(i2));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageDrawable(f2);
                    ex7.i(imageView);
                    int M = nm.M(80.0f);
                    int i3 = yle.xi;
                    ShapeDrawable I = yle.I(M, yle.q1(0.15f, yle.u0(i3, uleVar)));
                    wme K = ane.K(0.15f, i3);
                    imageView.setBackground(I);
                    ane.j(imageView, I, K, null, uleVar);
                    if (i2 == 0) {
                        f = 0.0f;
                    } else {
                        f = 5.0f;
                    }
                    linearLayout.addView(imageView, euh.k(f, 0.0f, 0.0f, 0.0f, 80, 80));
                }
                j.addView(linearLayout, euh.t(-2, -2, 49, 32, 12, 32, 12));
                w61 h2 = mob.h(24, uleVar, context, true);
                h2.setText(fj6.M0(2131742257, null));
                j.addView(h2, euh.t(-1, 48, 7, 12, 12, 12, 8));
                int i4 = yle.U6;
                h.q0(i4);
                h.F(i4);
                zxf.c = h;
                h.show();
                h2.setOnClickListener(new yf(h2, i, h, (byte) 23));
            }
        }
    }

    @Override
    public final boolean t(an3 an3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, xxe xxeVar) {
        long j;
        String str;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        long j2;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 2:
                ArrayList arrayList2 = (ArrayList) obj2;
                yv1 yv1Var = (yv1) obj;
                PhotoViewer photoViewer = ((hl8) obj3).b;
                if (arrayList.size() <= 1 && ((bn7) arrayList.get(0)).a != t9f.h(photoViewer.X).e() && charSequence == null) {
                    bn7 bn7Var = (bn7) arrayList.get(0);
                    long j3 = bn7Var.a;
                    Bundle m = eu2.m("scrollToTopOnResume", true);
                    if (gj3.B(j3)) {
                        m.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (gj3.D(j3)) {
                        m.putLong("user_id", j3);
                    } else {
                        m.putLong("chat_id", -j3);
                    }
                    yv1 yv1Var2 = new yv1(m);
                    if (bn7Var.b != 0) {
                        lt4.a(yv1Var2, bn7Var);
                    }
                    if (((LaunchActivity) photoViewer.H).v0(yv1Var2, true, false)) {
                        yv1Var2.tc(arrayList2);
                    } else {
                        an3Var.finishFragment();
                    }
                } else {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        long j4 = ((bn7) arrayList.get(i3)).a;
                        if (charSequence != null) {
                            j = j4;
                            oha.B(photoViewer.X).q0(mha.c(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j4;
                        }
                        oha.B(photoViewer.X).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    an3Var.finishFragment();
                    if (yv1Var != null) {
                        yv1Var.o6();
                        UndoView undoView = yv1Var.R3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((bn7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                            }
                        }
                    }
                }
                return true;
            case 3:
                h19 h19Var = (h19) obj3;
                k2d k2dVar = (k2d) obj2;
                an3 an3Var2 = (an3) obj;
                long j5 = ((bn7) arrayList.get(0)).a;
                ProfileActivity profileActivity = h19Var.b;
                bxb O0 = mk7.w1(ProfileActivity.F0(profileActivity)).O0(Long.valueOf(-j5));
                if (O0 != null && (O0.creator || ((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.add_admins))) {
                    profileActivity.getMessagesController().I(O0, k2dVar, new hu0(h19Var, j5, an3Var2, (byte) 7));
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                    String M0 = fj6.M0(2131754456, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    if (O0 == null) {
                        str = "";
                    } else {
                        str = O0.title;
                    }
                    zeVar.X = nm.X2(fj6.a0("AddMembersAlertNamesText", null, 2131754392, faf.r(k2dVar), str));
                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                    alertDialog$Builder.j(fj6.M0(2131754456, null), new fp1(h19Var, j5, an3Var, k2dVar, (byte) 8));
                    profileActivity.showDialog(zeVar);
                }
                return true;
            default:
                v4b v4bVar = (v4b) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                an3 an3Var3 = (an3) obj;
                if (arrayList.isEmpty()) {
                    return false;
                }
                long j6 = ((bn7) arrayList.get(0)).a;
                Long l = (Long) tg2.e(v4bVar.a).r.get(tL_starGiftUnique.slug);
                if (l != null) {
                    j2 = l.longValue();
                } else {
                    j2 = 0;
                }
                if (j2 != 0 && j2 != j6) {
                    qk.k0(v4bVar.getContext(), v4bVar.K0, v4bVar.a, tL_starGiftUnique, j2, new hb9(v4bVar, j6, tL_starGiftUnique, an3Var3, (byte) 4));
                    return true;
                }
                tg2.e(v4bVar.a).q(j6, new fne(null, tL_starGiftUnique.slug), null, true);
                an3Var3.presentFragment(yv1.ra(j6), true);
                return true;
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        int i2;
        org.telegram.ui.ActionBar.e eVar;
        byte b = this.a;
        String str = null;
        boolean z = false;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                ns9 ns9Var = (ns9) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (ns9Var.a) {
                        case 0:
                            cs9 cs9Var = ns9Var.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            cs9Var.a(trim, tL_inlineButtonTypeUrl);
                            return;
                        default:
                            cs9 cs9Var2 = ns9Var.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            cs9Var2.a(trim, tL_inlineButtonTypeCopy);
                            return;
                    }
                }
                return;
            case 12:
                vka vkaVar = (vka) obj2;
                isb isbVar = (isb) obj;
                ?? tLMethod = new TLMethod();
                tLMethod.hash = isbVar.hash;
                i2 = ((org.telegram.ui.ActionBar.e) vkaVar.a).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new se7(vkaVar, isbVar, (byte) 25));
                ((fja) ((ns) obj3).e).dismiss();
                return;
            case 13:
                nsa nsaVar = (nsa) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((jfb) obj2).F(arrayList);
                v41.b0(nsaVar.k1).Q(2131624068, 36, fj6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                nsaVar.E(false);
                return;
            case 16:
                ((xjb) obj3).C0((vjb) obj2, (Runnable) obj, true);
                return;
            case 17:
                c0 c0Var = (c0) obj3;
                if (yle.i0(((d0) obj2).d, (wle) obj, true)) {
                    yle.s1(false, false);
                    xle xleVar = yle.I;
                    if (c0Var.e.f == 1) {
                        z = true;
                    }
                    yle.K1(xleVar, z, -1, null);
                    return;
                }
                return;
            case 22:
                luf lufVar = (luf) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                if (lufVar.getParentLayout() != null && lufVar.getParentLayout().getFragmentStack().size() > 1) {
                    eVar = (org.telegram.ui.ActionBar.e) lufVar.getParentLayout().getFragmentStack().get(lufVar.getParentLayout().getFragmentStack().size() - 2);
                } else {
                    eVar = null;
                }
                tb8.a(cVar.a, new tb((byte) 7), null, null, null, new mq0(cVar, new duf(lufVar, eVar, (byte) 1), (byte) 4), false, true, new i64((s45) null, (r95) null));
                return;
            case 23:
                c cVar2 = (c) obj2;
                e21 h = zeVar.h(i, true, true);
                h.d();
                iuf iufVar = new iuf((luf) obj3, h, (byte) 0);
                c.V("disable backup: getting phrase...");
                cVar2.H(false, true, false, new p(cVar2, iufVar, (ma5) obj, (byte) 18));
                return;
            default:
                gvf gvfVar = (gvf) obj3;
                l52 l52Var = (l52) obj2;
                oi2 oi2Var = (oi2) obj;
                gvfVar.getClass();
                if (l52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                    int i3 = -gvfVar.s0;
                    gvfVar.s0 = i3;
                    nm.F3(i3, l52Var, null);
                    return;
                }
                String trim3 = l52Var.getText().toString().trim();
                if (!TextUtils.isEmpty(trim3)) {
                    str = trim3;
                }
                gvfVar.k0 = str;
                gvfVar.l0 = !oi2Var.b();
                boolean isEmpty = TextUtils.isEmpty(gvfVar.k0);
                TextView textView = gvfVar.T;
                if (isEmpty) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(gvfVar.k0);
                    gvfVar.T.setVisibility(0);
                }
                gvfVar.M0();
                zeVar.dismiss();
                gvfVar.A0();
                return;
        }
    }

    @Override
    public final boolean w(an3 an3Var) {
        byte b = this.a;
        return false;
    }

    public ue8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void p(ImageReceiver imageReceiver) {
    }

    @Override
    public final void J(int i, Drawable drawable) {
    }

    @Override
    public final Object call() {
        RtpSender lambda$createSender$20;
        lambda$createSender$20 = ((PeerConnection) this.b).lambda$createSender$20((String) this.c, (String) this.d);
        return lambda$createSender$20;
    }
}
