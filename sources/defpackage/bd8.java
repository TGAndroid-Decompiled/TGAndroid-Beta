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
public final class bd8 implements NativeLifecycleLock.NativeCallable, vl7, tm3, ji9, y52, re, f0a, g2f, lkb, du5, ekf, ol7, w11, OnSuccessListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public bd8(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
        this.a = b;
        this.b = iOnDoneCallback;
        this.d = obj;
        this.c = str;
    }

    @Override
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        int i;
        bme bmeVar = (bme) this.b;
        gg2 gg2Var = (gg2) this.c;
        s1d s1dVar = (s1d) this.d;
        au5 o = imageReceiver.o();
        if (z && o != null && (bitmap = o.c) != null) {
            Drawable drawable = gg2Var.b;
            if (drawable instanceof wn7) {
                wn7 wn7Var = (wn7) drawable;
                t1d t1dVar = s1dVar.settings;
                if (t1dVar != null && t1dVar.intensity < 0) {
                    i = -100;
                } else {
                    i = 100;
                }
                wn7Var.v(i, bme.f(bitmap));
                wn7Var.w(bmeVar.P);
                bmeVar.invalidate();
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
        we8 we8Var = (we8) this.b;
        bf8 bf8Var = we8Var.x;
        bf8Var.getStoriesController().q(bf8Var.f1, str, new bg7(we8Var, (TL_stories.StoryItem) this.c, (x73) this.d, (byte) 5));
    }

    @Override
    public final java.lang.Object apply(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd8.apply(java.lang.Object):java.lang.Object");
    }

    @Override
    public final void b(fkf fkfVar) {
        String M0;
        lhf lhfVar = (lhf) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        gkf gkfVar = (gkf) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            nm.r(lhfVar.V0);
            lhfVar.U0 = false;
            if (lhfVar.z0.isTouchExplorationEnabled()) {
                if (voIPService.isFrontFaceCamera()) {
                    M0 = ki6.M0(2131754726, null);
                } else {
                    M0 = ki6.M0(2131754725, null);
                }
                fkfVar.announceForAccessibility(M0);
            }
            gkfVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override
    public final void c(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        xo9 xo9Var = (xo9) this.b;
        nm0 nm0Var = (nm0) this.c;
        v22 v22Var = (v22) this.d;
        if (messageMedia != null && messageMedia.geo != null) {
            bp9 bp9Var = xo9Var.T.U3;
            if (bp9Var != null) {
                bp9Var.d();
            }
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) nm0Var.b;
            pageblockmap.geo = messageMedia.geo;
            pageblockmap.zoom = 15;
            if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
                pageblockmap.w = 600;
                pageblockmap.h = 400;
            }
            bp9 bp9Var2 = xo9Var.T.U3;
            if (bp9Var2 != null) {
                bp9Var2.h();
            }
            v22Var.V(true);
            xo9Var.T.post(new eo9(xo9Var, nm0Var, (byte) 0));
        }
    }

    @Override
    public final void mo5call() {
        y41 y41Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
        switch (b) {
            case 4:
                String str = (String) obj;
                if (obj2 == null) {
                    y41Var = null;
                } else {
                    try {
                        y41Var = new y41(obj2);
                    } catch (l51 e) {
                        e.f(iOnDoneCallback, str, e);
                        return;
                    }
                }
                iOnDoneCallback.onSuccess(y41Var);
                return;
            default:
                String str2 = (String) obj;
                try {
                    iOnDoneCallback.onFailure(new y41(new FailureResponse((Exception) obj2)));
                    return;
                } catch (l51 e2) {
                    Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str2), e2);
                    return;
                }
        }
    }

    @Override
    public final void f(y2c y2cVar) {
        ((daa) this.b).U0((qzc) this.c, y2cVar, (TwoStepVerificationActivity) this.d);
    }

    @Override
    public final void k(Canvas canvas, RectF rectF, float f) {
        xqa xqaVar = (xqa) this.b;
        re9 re9Var = (re9) this.c;
        int[] iArr = (int[]) this.d;
        xqaVar.d(canvas, rectF, f);
        xqaVar.g(canvas, rectF, f);
        if (xqaVar.h) {
            xqaVar.c(canvas, rectF, f);
        } else {
            xqaVar.f(canvas, rectF, f);
        }
        if (re9Var != null && re9Var.e0 && re9Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            re9Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void n(boolean z) {
        tub tubVar = (tub) this.b;
        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.c;
        yhf.l(tubVar, null, true, null, eVar.getParentActivity(), eVar, (j5) this.d);
    }

    @Override
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((ne2) this.c, (NativeInstance) this.d);
    }

    @Override
    public final void onSuccess(Object obj) {
        wie wieVar;
        float f;
        un2 un2Var = (un2) this.b;
        Integer num = (Integer) obj;
        tg4.b("wear-auth: /answer delivered to " + ((String) un2Var.e));
        ((v61) this.c).setLoading(false);
        int i = ((int[]) this.d)[0];
        ArrayList arrayList = (ArrayList) un2Var.d;
        if (arrayList != null && !arrayList.isEmpty()) {
            Context context = LaunchActivity.N1;
            if (context == null) {
                context = a.b;
            }
            if (context != null) {
                org.telegram.ui.ActionBar.e T = LaunchActivity.T();
                if (T != null) {
                    wieVar = T.getResourceProvider();
                } else {
                    wieVar = null;
                }
                dz0 dz0Var = cuf.c;
                if (dz0Var != null) {
                    dz0Var.dismiss();
                    cuf.c = null;
                }
                dz0 h = g59.h(1, wieVar, context, false);
                FrameLayout frameLayout = new FrameLayout(context);
                h.Q = frameLayout;
                LinearLayout j = g59.j(context, 1);
                frameLayout.addView(j, nqh.e(-1, -1, 119));
                TextView b = c0i.b(context, 20.0f, aje.d5, true, wieVar);
                g59.p(b, 17, null, 2131742293);
                j.addView(b, nqh.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    jz3 f2 = nz3.f((String) arrayList.get(i2));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageDrawable(f2);
                    yv7.i(imageView);
                    int M = nm.M(80.0f);
                    int i3 = aje.xi;
                    ShapeDrawable I = aje.I(M, aje.q1(0.15f, aje.u0(i3, wieVar)));
                    yje K = cke.K(0.15f, i3);
                    imageView.setBackground(I);
                    cke.j(imageView, I, K, null, wieVar);
                    if (i2 == 0) {
                        f = 0.0f;
                    } else {
                        f = 5.0f;
                    }
                    linearLayout.addView(imageView, nqh.k(f, 0.0f, 0.0f, 0.0f, 80, 80));
                }
                j.addView(linearLayout, nqh.t(-2, -2, 49, 32, 12, 32, 12));
                v61 h2 = emb.h(24, wieVar, context, true);
                h2.setText(ki6.M0(2131742292, null));
                j.addView(h2, nqh.t(-1, 48, 7, 12, 12, 12, 8));
                int i4 = aje.U6;
                h.q0(i4);
                h.F(i4);
                cuf.c = h;
                h.show();
                h2.setOnClickListener(new yf(h2, i, h, (byte) 23));
            }
        }
    }

    @Override
    public final boolean t(zm3 zm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, uue uueVar) {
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
                PhotoViewer photoViewer = ((pj8) obj3).b;
                if (arrayList.size() <= 1 && ((wl7) arrayList.get(0)).a != b6f.h(photoViewer.X).e() && charSequence == null) {
                    wl7 wl7Var = (wl7) arrayList.get(0);
                    long j3 = wl7Var.a;
                    Bundle m = du2.m("scrollToTopOnResume", true);
                    if (fj3.B(j3)) {
                        m.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (fj3.D(j3)) {
                        m.putLong("user_id", j3);
                    } else {
                        m.putLong("chat_id", -j3);
                    }
                    yv1 yv1Var2 = new yv1(m);
                    if (wl7Var.b != 0) {
                        kt4.a(yv1Var2, wl7Var);
                    }
                    if (((LaunchActivity) photoViewer.H).v0(yv1Var2, true, false)) {
                        yv1Var2.rc(arrayList2);
                    } else {
                        zm3Var.finishFragment();
                    }
                } else {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        long j4 = ((wl7) arrayList.get(i3)).a;
                        if (charSequence != null) {
                            j = j4;
                            vfa.B(photoViewer.X).q0(tfa.c(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j4;
                        }
                        vfa.B(photoViewer.X).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    zm3Var.finishFragment();
                    if (yv1Var != null) {
                        yv1Var.o6();
                        UndoView undoView = yv1Var.R3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((wl7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                            }
                        }
                    }
                }
                return true;
            case 3:
                qz8 qz8Var = (qz8) obj3;
                qzc qzcVar = (qzc) obj2;
                zm3 zm3Var2 = (zm3) obj;
                long j5 = ((wl7) arrayList.get(0)).a;
                ProfileActivity profileActivity = qz8Var.b;
                tub O0 = gj7.w1(ProfileActivity.F0(profileActivity)).O0(Long.valueOf(-j5));
                if (O0 != null && (O0.creator || ((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.add_admins))) {
                    profileActivity.getMessagesController().I(O0, qzcVar, new hu0(qz8Var, j5, zm3Var2, (byte) 7));
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                    String M0 = ki6.M0(2131754456, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    if (O0 == null) {
                        str = "";
                    } else {
                        str = O0.title;
                    }
                    zeVar.X = nm.X2(ki6.a0("AddMembersAlertNamesText", null, 2131754392, n6f.r(qzcVar), str));
                    alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                    alertDialog$Builder.j(ki6.M0(2131754456, null), new ip1(qz8Var, j5, zm3Var, qzcVar, (byte) 8));
                    profileActivity.showDialog(zeVar);
                }
                return true;
            default:
                c3b c3bVar = (c3b) obj3;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                zm3 zm3Var3 = (zm3) obj;
                if (arrayList.isEmpty()) {
                    return false;
                }
                long j6 = ((wl7) arrayList.get(0)).a;
                Long l = (Long) sg2.e(c3bVar.a).r.get(tL_starGiftUnique.slug);
                if (l != null) {
                    j2 = l.longValue();
                } else {
                    j2 = 0;
                }
                if (j2 != 0 && j2 != j6) {
                    qk.k0(c3bVar.getContext(), c3bVar.K0, c3bVar.a, tL_starGiftUnique, j2, new o99(c3bVar, j6, tL_starGiftUnique, zm3Var3, (byte) 4));
                    return true;
                }
                sg2.e(c3bVar.a).q(j6, new hke(null, tL_starGiftUnique.slug), null, true);
                zm3Var3.presentFragment(yv1.ra(j6), true);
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
                uq9 uq9Var = (uq9) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (uq9Var.a) {
                        case 0:
                            jq9 jq9Var = uq9Var.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            jq9Var.a(trim, tL_inlineButtonTypeUrl);
                            return;
                        default:
                            jq9 jq9Var2 = uq9Var.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            jq9Var2.a(trim, tL_inlineButtonTypeCopy);
                            return;
                    }
                }
                return;
            case 12:
                aja ajaVar = (aja) obj2;
                aqb aqbVar = (aqb) obj;
                ?? tLMethod = new TLMethod();
                tLMethod.hash = aqbVar.hash;
                i2 = ((org.telegram.ui.ActionBar.e) ajaVar.a).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new eh7(ajaVar, aqbVar, (byte) 24));
                ((lha) ((ns) obj3).e).dismiss();
                return;
            case 13:
                uqa uqaVar = (uqa) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((qdb) obj2).F(arrayList);
                u41.b0(uqaVar.k1).Q(2131624068, 36, ki6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                uqaVar.E(false);
                return;
            case 16:
                ((cib) obj3).C0((aib) obj2, (Runnable) obj, true);
                return;
            case 17:
                c0 c0Var = (c0) obj3;
                if (aje.i0(((d0) obj2).d, (yie) obj, true)) {
                    aje.s1(false, false);
                    zie zieVar = aje.I;
                    if (c0Var.e.f == 1) {
                        z = true;
                    }
                    aje.K1(zieVar, z, -1, null);
                    return;
                }
                return;
            case 22:
                sqf sqfVar = (sqf) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                if (sqfVar.getParentLayout() != null && sqfVar.getParentLayout().getFragmentStack().size() > 1) {
                    eVar = (org.telegram.ui.ActionBar.e) sqfVar.getParentLayout().getFragmentStack().get(sqfVar.getParentLayout().getFragmentStack().size() - 2);
                } else {
                    eVar = null;
                }
                ba8.a(cVar.a, new tb((byte) 7), null, null, null, new mq0(cVar, new kqf(sqfVar, eVar, (byte) 1), (byte) 4), false, true, new h64((r45) null, (q95) null));
                return;
            case 23:
                c cVar2 = (c) obj2;
                d21 h = zeVar.h(i, true, true);
                h.d();
                pqf pqfVar = new pqf((sqf) obj3, h, (byte) 0);
                c.V("disable backup: getting phrase...");
                cVar2.H(false, true, false, new p(cVar2, pqfVar, (la5) obj, (byte) 18));
                return;
            default:
                nrf nrfVar = (nrf) obj3;
                k52 k52Var = (k52) obj2;
                ni2 ni2Var = (ni2) obj;
                nrfVar.getClass();
                if (k52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                    int i3 = -nrfVar.s0;
                    nrfVar.s0 = i3;
                    nm.F3(i3, k52Var, null);
                    return;
                }
                String trim3 = k52Var.getText().toString().trim();
                if (!TextUtils.isEmpty(trim3)) {
                    str = trim3;
                }
                nrfVar.k0 = str;
                nrfVar.l0 = !ni2Var.b();
                boolean isEmpty = TextUtils.isEmpty(nrfVar.k0);
                TextView textView = nrfVar.T;
                if (isEmpty) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(nrfVar.k0);
                    nrfVar.T.setVisibility(0);
                }
                nrfVar.M0();
                zeVar.dismiss();
                nrfVar.A0();
                return;
        }
    }

    @Override
    public final boolean w(zm3 zm3Var) {
        byte b = this.a;
        return false;
    }

    public bd8(Object obj, Object obj2, Object obj3, byte b) {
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
