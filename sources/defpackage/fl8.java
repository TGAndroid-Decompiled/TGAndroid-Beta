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
import org.telegram.ui.f0;
import org.telegram.ui.g0;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.RtpSender;
public final class fl8 implements NativeLifecycleLock.NativeCallable, ys7, tp3, or9, y72, ve, u9a, nbe, zvb, tz5, ste, rs7, y21, OnSuccessListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public fl8(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
        this.a = b;
        this.b = iOnDoneCallback;
        this.d = obj;
        this.c = str;
    }

    @Override
    public final boolean I() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void a(String str) {
        an8 an8Var = (an8) this.b;
        fn8 fn8Var = an8Var.x;
        fn8Var.getStoriesController().q(fn8Var.f1, str, new mn7(an8Var, (TL_stories.StoryItem) this.c, (ua3) this.d, (byte) 5));
    }

    @Override
    public final java.lang.Object apply(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fl8.apply(java.lang.Object):java.lang.Object");
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        ey9 ey9Var = (ey9) this.b;
        jn0 jn0Var = (jn0) this.c;
        t42 t42Var = (t42) this.d;
        if (messageMedia != null && messageMedia.geo != null) {
            iy9 iy9Var = ey9Var.T.U3;
            if (iy9Var != null) {
                iy9Var.d();
            }
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) jn0Var.b;
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
                pageblockmap.w = 600;
                pageblockmap.h = 400;
            }
            iy9 iy9Var2 = ey9Var.T.U3;
            if (iy9Var2 != null) {
                iy9Var2.h();
            }
            t42Var.V(true);
            ey9Var.T.post(new jx9(ey9Var, jn0Var, (byte) 0));
        }
    }

    @Override
    public final void c(tte tteVar) {
        String M0;
        yqe yqeVar = (yqe) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        ute uteVar = (ute) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            an.r(yqeVar.V0);
            yqeVar.U0 = false;
            if (yqeVar.z0.isTouchExplorationEnabled()) {
                if (voIPService.isFrontFaceCamera()) {
                    M0 = qo6.M0(2131754726, null);
                } else {
                    M0 = qo6.M0(2131754725, null);
                }
                tteVar.announceForAccessibility(M0);
            }
            uteVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override
    public final void mo10call() {
        b61 b61Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
        switch (b) {
            case 4:
                String str = (String) obj;
                if (obj2 == null) {
                    b61Var = null;
                } else {
                    try {
                        b61Var = new b61(obj2);
                    } catch (o61 e) {
                        e.f(iOnDoneCallback, str, e);
                        return;
                    }
                }
                iOnDoneCallback.onSuccess(b61Var);
                return;
            default:
                String str2 = (String) obj;
                try {
                    iOnDoneCallback.onFailure(new b61(new FailureResponse((Exception) obj2)));
                    return;
                } catch (o61 e2) {
                    Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str2), e2);
                    return;
                }
        }
    }

    @Override
    public final void e(d4c d4cVar) {
        ((gka) this.b).U0((TLRPC.User) this.c, d4cVar, (TwoStepVerificationActivity) this.d);
    }

    @Override
    public final void k(Canvas canvas, RectF rectF, float f) {
        v1b v1bVar = (v1b) this.b;
        vn9 vn9Var = (vn9) this.c;
        int[] iArr = (int[]) this.d;
        v1bVar.d(canvas, rectF, f);
        v1bVar.g(canvas, rectF, f);
        if (v1bVar.h) {
            v1bVar.c(canvas, rectF, f);
        } else {
            v1bVar.f(canvas, rectF, f);
        }
        if (vn9Var != null && vn9Var.e0 && vn9Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            vn9Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void o(df dfVar, int i) {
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
                c0a c0aVar = (c0a) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (c0aVar.a) {
                        case 0:
                            rz9 rz9Var = c0aVar.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            rz9Var.a(trim, tL_inlineButtonTypeUrl);
                            return;
                        default:
                            rz9 rz9Var2 = c0aVar.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            rz9Var2.a(trim, tL_inlineButtonTypeCopy);
                            return;
                    }
                }
                return;
            case 12:
                ita itaVar = (ita) obj2;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) obj;
                ?? tLMethod = new TLMethod();
                tLMethod.hash = tL_authorization.hash;
                i2 = ((org.telegram.ui.ActionBar.e) itaVar.a).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new pk7(itaVar, tL_authorization, (byte) 25));
                ((sra) obj3).d.dismiss();
                return;
            case 13:
                s1b s1bVar = (s1b) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((zob) obj2).F(arrayList);
                x51.b0(s1bVar.k1).Q(2131624068, 36, qo6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                s1bVar.E(false);
                return;
            case 16:
                ((ptb) obj3).C0((ntb) obj2, (Runnable) obj, true);
                return;
            case 17:
                f0 f0Var = (f0) obj3;
                if (ord.i0(((g0) obj2).d, (mrd) obj, true)) {
                    ord.s1(false, false);
                    nrd nrdVar = ord.I;
                    if (f0Var.e.f == 1) {
                        z = true;
                    }
                    ord.K1(nrdVar, z, -1, null);
                    return;
                }
                return;
            case 22:
                f0f f0fVar = (f0f) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                if (f0fVar.getParentLayout() != null && f0fVar.getParentLayout().getFragmentStack().size() > 1) {
                    eVar = (org.telegram.ui.ActionBar.e) f0fVar.getParentLayout().getFragmentStack().get(f0fVar.getParentLayout().getFragmentStack().size() - 2);
                } else {
                    eVar = null;
                }
                zh8.a(cVar.a, new vb((byte) 7), null, null, null, new kr0(cVar, new xze(f0fVar, eVar, (byte) 1), (byte) 4), false, true, new x94((lb5) null, (ud5) null));
                return;
            case 23:
                c cVar2 = (c) obj2;
                f31 h = dfVar.h(i, true, true);
                h.d();
                c0f c0fVar = new c0f((f0f) obj3, h, (byte) 0);
                c.V("disable backup: getting phrase...");
                cVar2.H(false, true, false, new o(cVar2, c0fVar, (oe5) obj, (byte) 18));
                return;
            default:
                c1f c1fVar = (c1f) obj3;
                k72 k72Var = (k72) obj2;
                al2 al2Var = (al2) obj;
                c1fVar.getClass();
                if (k72Var.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                    int i3 = -c1fVar.s0;
                    c1fVar.s0 = i3;
                    an.F3(i3, k72Var, null);
                    return;
                }
                String trim3 = k72Var.getText().toString().trim();
                if (!TextUtils.isEmpty(trim3)) {
                    str = trim3;
                }
                c1fVar.k0 = str;
                c1fVar.l0 = !al2Var.b();
                boolean isEmpty = TextUtils.isEmpty(c1fVar.k0);
                TextView textView = c1fVar.T;
                if (isEmpty) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(c1fVar.k0);
                    c1fVar.T.setVisibility(0);
                }
                c1fVar.M0();
                dfVar.dismiss();
                c1fVar.A0();
                return;
        }
    }

    @Override
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((wg2) this.c, (NativeInstance) this.d);
    }

    @Override
    public final void onSuccess(Object obj) {
        krd krdVar;
        float f;
        jq2 jq2Var = (jq2) this.b;
        Integer num = (Integer) obj;
        mk4.b("wear-auth: /answer delivered to " + ((String) jq2Var.e));
        ((z71) this.c).setLoading(false);
        int i = ((int[]) this.d)[0];
        ArrayList arrayList = (ArrayList) jq2Var.d;
        if (arrayList != null && !arrayList.isEmpty()) {
            Context context = LaunchActivity.N1;
            if (context == null) {
                context = a.b;
            }
            if (context != null) {
                org.telegram.ui.ActionBar.e T = LaunchActivity.T();
                if (T != null) {
                    krdVar = T.getResourceProvider();
                } else {
                    krdVar = null;
                }
                d01 d01Var = s3f.c;
                if (d01Var != null) {
                    d01Var.dismiss();
                    s3f.c = null;
                }
                d01 h = de9.h(1, krdVar, context, false);
                FrameLayout frameLayout = new FrameLayout(context);
                h.Q = frameLayout;
                LinearLayout j = de9.j(context, 1);
                frameLayout.addView(j, tzg.e(-1, -1, 119));
                TextView b = c9h.b(context, 20.0f, ord.d5, true, krdVar);
                de9.p(b, 17, null, 2131742293);
                j.addView(b, tzg.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    l24 f2 = p24.f((String) arrayList.get(i2));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageDrawable(f2);
                    e38.i(imageView);
                    int M = an.M(80.0f);
                    int i3 = ord.xi;
                    ShapeDrawable I = ord.I(M, ord.q1(0.15f, ord.u0(i3, krdVar)));
                    msd K = qsd.K(0.15f, i3);
                    imageView.setBackground(I);
                    qsd.j(imageView, I, K, null, krdVar);
                    if (i2 == 0) {
                        f = 0.0f;
                    } else {
                        f = 5.0f;
                    }
                    linearLayout.addView(imageView, tzg.k(f, 0.0f, 0.0f, 0.0f, 80, 80));
                }
                j.addView(linearLayout, tzg.t(-2, -2, 49, 32, 12, 32, 12));
                z71 g = ayb.g(24, krdVar, context, true);
                g.setText(qo6.M0(2131742292, null));
                j.addView(g, tzg.t(-1, 48, 7, 12, 12, 12, 8));
                int i4 = ord.U6;
                h.q0(i4);
                h.G(i4);
                s3f.c = h;
                h.show();
                g.setOnClickListener(new vf(g, i, h, (byte) 23));
            }
        }
    }

    @Override
    public final void p(boolean z) {
        TLRPC.Chat chat = (TLRPC.Chat) this.b;
        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.c;
        lre.l(chat, null, true, null, eVar.getParentActivity(), eVar, (k5) this.d);
    }

    @Override
    public final boolean s(zp3 zp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u3e u3eVar) {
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
                rx1 rx1Var = (rx1) obj;
                PhotoViewer photoViewer = ((yr8) obj3).b;
                if (arrayList.size() <= 1 && ((zs7) arrayList.get(0)).a != mfe.h(photoViewer.X).e() && charSequence == null) {
                    zs7 zs7Var = (zs7) arrayList.get(0);
                    long j3 = zs7Var.a;
                    Bundle m = sw2.m("scrollToTopOnResume", true);
                    if (dm3.B(j3)) {
                        m.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (dm3.D(j3)) {
                        m.putLong("user_id", j3);
                    } else {
                        m.putLong("chat_id", -j3);
                    }
                    rx1 rx1Var2 = new rx1(m);
                    if (zs7Var.b != 0) {
                        jx4.a(rx1Var2, zs7Var);
                    }
                    if (((LaunchActivity) photoViewer.H).v0(rx1Var2, true, false)) {
                        rx1Var2.rc(arrayList2);
                    } else {
                        zp3Var.finishFragment();
                    }
                } else {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        long j4 = ((zs7) arrayList.get(i3)).a;
                        if (charSequence != null) {
                            j = j4;
                            wpa.B(photoViewer.X).q0(upa.b(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j4;
                        }
                        wpa.B(photoViewer.X).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    zp3Var.finishFragment();
                    if (rx1Var != null) {
                        rx1Var.o6();
                        UndoView undoView = rx1Var.R3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((zs7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                            }
                        }
                    }
                }
                return true;
            case 3:
                i89 i89Var = (i89) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                zp3 zp3Var2 = (zp3) obj;
                long j5 = ((zs7) arrayList.get(0)).a;
                ProfileActivity profileActivity = i89Var.b;
                TLRPC.Chat O0 = kq7.w1(ProfileActivity.F0(profileActivity)).O0(Long.valueOf(-j5));
                if (O0 != null && (O0.creator || ((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.add_admins))) {
                    profileActivity.getMessagesController().I(O0, user, new hv0(i89Var, j5, zp3Var2, (byte) 7));
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                    String M0 = qo6.M0(2131754456, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    if (O0 == null) {
                        str = "";
                    } else {
                        str = O0.title;
                    }
                    dfVar.X = an.X2(qo6.a0("AddMembersAlertNamesText", null, 2131754392, zfe.r(user), str));
                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                    alertDialog$Builder.j(qo6.M0(2131754456, null), new pq1(i89Var, j5, zp3Var, user, (byte) 8));
                    profileActivity.showDialog(dfVar);
                }
                return true;
            default:
                geb gebVar = (geb) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                zp3 zp3Var3 = (zp3) obj;
                if (arrayList.isEmpty()) {
                    return false;
                }
                long j6 = ((zs7) arrayList.get(0)).a;
                Long l = (Long) fj2.e(gebVar.a).r.get(tL_starGiftUnique.slug);
                if (l != null) {
                    j2 = l.longValue();
                } else {
                    j2 = 0;
                }
                if (j2 != 0 && j2 != j6) {
                    dl.k0(gebVar.getContext(), gebVar.K0, gebVar.a, tL_starGiftUnique, j2, new ni9(gebVar, j6, tL_starGiftUnique, zp3Var3, (byte) 4));
                    return true;
                }
                fj2.e(gebVar.a).q(j6, new vsd(null, tL_starGiftUnique.slug), null, true);
                zp3Var3.presentFragment(rx1.ra(j6), true);
                return true;
        }
    }

    @Override
    public final boolean w(zp3 zp3Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        int i;
        wud wudVar = (wud) this.b;
        si2 si2Var = (si2) this.c;
        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.d;
        qz5 o = imageReceiver.o();
        if (z && o != null && (bitmap = o.c) != null) {
            Drawable drawable = si2Var.b;
            if (drawable instanceof zu7) {
                zu7 zu7Var = (zu7) drawable;
                TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
                if (wallPaperSettings != null && wallPaperSettings.intensity < 0) {
                    i = -100;
                } else {
                    i = 100;
                }
                zu7Var.v(i, wud.f(bitmap));
                zu7Var.w(wudVar.P);
                wudVar.invalidate();
            }
        }
    }

    public fl8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override
    public final void N(int i, Drawable drawable) {
    }

    @Override
    public final Object call() {
        RtpSender lambda$createSender$20;
        lambda$createSender$20 = ((PeerConnection) this.b).lambda$createSender$20((String) this.c, (String) this.d);
        return lambda$createSender$20;
    }
}
