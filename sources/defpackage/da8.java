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
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.c0;
import org.telegram.ui.d0;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.RtpSender;
public final class da8 implements NativeLifecycleLock.NativeCallable, ui7, dl3, re9, v42, te, aw9, def, zeb, xq5, cwf, ni7, m11, OnSuccessListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public da8(IOnDoneCallback iOnDoneCallback, Object obj, String str, byte b) {
        this.a = b;
        this.b = iOnDoneCallback;
        this.d = obj;
        this.c = str;
    }

    @Override
    public final boolean J() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void T(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Bitmap bitmap;
        int i;
        vxe vxeVar = (vxe) this.b;
        ve2 ve2Var = (ve2) this.c;
        ibd ibdVar = (ibd) this.d;
        vq5 o = imageReceiver.o();
        if (z && o != null && (bitmap = o.c) != null) {
            Drawable drawable = ve2Var.b;
            if (drawable instanceof vk7) {
                vk7 vk7Var = (vk7) drawable;
                jbd jbdVar = ibdVar.settings;
                if (jbdVar != null && jbdVar.intensity < 0) {
                    i = -100;
                } else {
                    i = 100;
                }
                vk7Var.v(i, vxe.f(bitmap));
                vk7Var.w(vxeVar.P);
                vxeVar.invalidate();
            }
        }
    }

    @Override
    public final void a(String str) {
        sb8 sb8Var = (sb8) this.b;
        xb8 xb8Var = sb8Var.x;
        xb8Var.getStoriesController().q(xb8Var.f1, str, new av6(sb8Var, (e0d) this.c, (j63) this.d, (byte) 7));
    }

    @Override
    public final java.lang.Object apply(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.da8.apply(java.lang.Object):java.lang.Object");
    }

    @Override
    public final void b(dwf dwfVar) {
        String M0;
        mtf mtfVar = (mtf) this.b;
        VoIPService voIPService = (VoIPService) this.c;
        ewf ewfVar = (ewf) this.d;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            pm.r(mtfVar.V0);
            mtfVar.U0 = false;
            if (mtfVar.z0.isTouchExplorationEnabled()) {
                if (voIPService.isFrontFaceCamera()) {
                    M0 = rf6.M0(2131754726, null);
                } else {
                    M0 = rf6.M0(2131754725, null);
                }
                dwfVar.announceForAccessibility(M0);
            }
            ewfVar.d(2, !voIPService.isFrontFaceCamera(), false);
            sharedInstance.switchCamera();
        }
    }

    @Override
    public final void c(mfc mfcVar, int i, boolean z, int i2, long j) {
        zk9 zk9Var = (zk9) this.b;
        hm0 hm0Var = (hm0) this.c;
        s12 s12Var = (s12) this.d;
        if (mfcVar != null && mfcVar.geo != null) {
            dl9 dl9Var = zk9Var.T.U3;
            if (dl9Var != null) {
                dl9Var.d();
            }
            elc elcVar = (elc) hm0Var.b;
            elcVar.geo = mfcVar.geo;
            elcVar.zoom = 15;
            if (elcVar.w <= 0 || elcVar.h <= 0) {
                elcVar.w = 600;
                elcVar.h = 400;
            }
            dl9 dl9Var2 = zk9Var.T.U3;
            if (dl9Var2 != null) {
                dl9Var2.h();
            }
            s12Var.V(true);
            zk9Var.T.post(new hk9(zk9Var, hm0Var, (byte) 0));
        }
    }

    @Override
    public final void mo10call() {
        n41 n41Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.b;
        switch (b) {
            case 4:
                String str = (String) obj;
                if (obj2 == null) {
                    n41Var = null;
                } else {
                    try {
                        n41Var = new n41(obj2);
                    } catch (a51 e) {
                        e.f(iOnDoneCallback, str, e);
                        return;
                    }
                }
                iOnDoneCallback.onSuccess(n41Var);
                return;
            default:
                String str2 = (String) obj;
                try {
                    iOnDoneCallback.onFailure(new n41(new FailureResponse((Exception) obj2)));
                    return;
                } catch (a51 e2) {
                    Log.e("CarApp.Dispatch", "Serialization failure in ".concat(str2), e2);
                    return;
                }
        }
    }

    @Override
    public final void d(Canvas canvas, RectF rectF, float f) {
        wla wlaVar = (wla) this.b;
        ya9 ya9Var = (ya9) this.c;
        int[] iArr = (int[]) this.d;
        wlaVar.d(canvas, rectF, f);
        wlaVar.g(canvas, rectF, f);
        if (wlaVar.h) {
            wlaVar.c(canvas, rectF, f);
        } else {
            wlaVar.f(canvas, rectF, f);
        }
        if (ya9Var != null && ya9Var.e0 && ya9Var.getVisibility() == 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (int) (f * 255.0f), 31);
            canvas.translate(iArr[0], iArr[1]);
            ya9Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void f(t0c t0cVar) {
        ((y5a) this.b).U0((s8d) this.c, t0cVar, (TwoStepVerificationActivity) this.d);
    }

    @Override
    public final void onRejoinRequested() {
        ((VoIPService) this.b).lambda$onBroadcastStateChanged$18((ed2) this.c, (NativeInstance) this.d);
    }

    @Override
    public final void onSuccess(Object obj) {
        wue wueVar;
        float f;
        hm2 hm2Var = (hm2) this.b;
        Integer num = (Integer) obj;
        qe4.b("wear-auth: /answer delivered to " + ((String) hm2Var.e));
        ((k61) this.c).setLoading(false);
        int i = ((int[]) this.d)[0];
        ArrayList arrayList = (ArrayList) hm2Var.d;
        if (arrayList != null && !arrayList.isEmpty()) {
            Context context = LaunchActivity.N1;
            if (context == null) {
                context = a.b;
            }
            if (context != null) {
                org.telegram.ui.ActionBar.e T = LaunchActivity.T();
                if (T != null) {
                    wueVar = T.getResourceProvider();
                } else {
                    wueVar = null;
                }
                sy0 sy0Var = s5g.c;
                if (sy0Var != null) {
                    sy0Var.dismiss();
                    s5g.c = null;
                }
                sy0 g = dd8.g(1, wueVar, context, false);
                FrameLayout frameLayout = new FrameLayout(context);
                g.Q = frameLayout;
                LinearLayout j = dd8.j(context, 1);
                frameLayout.addView(j, g2i.e(-1, -1, 119));
                TextView b = nci.b(context, 20.0f, ave.d5, true, wueVar);
                dd8.o(b, 17, null, 2131742256);
                j.addView(b, g2i.s(-1, -2, 49, 32.0f, 24.0f, 32.0f, 9.66f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(0);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    sx3 f2 = wx3.f((String) arrayList.get(i2));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageDrawable(f2);
                    ws7.i(imageView);
                    int M = pm.M(80.0f);
                    int i3 = ave.xi;
                    ShapeDrawable I = ave.I(M, ave.q1(0.15f, ave.u0(i3, wueVar)));
                    xve K = bwe.K(0.15f, i3);
                    imageView.setBackground(I);
                    bwe.j(imageView, I, K, null, wueVar);
                    if (i2 == 0) {
                        f = 0.0f;
                    } else {
                        f = 5.0f;
                    }
                    linearLayout.addView(imageView, g2i.k(f, 0.0f, 0.0f, 0.0f, 80, 80));
                }
                j.addView(linearLayout, g2i.t(-2, -2, 49, 32, 12, 32, 12));
                k61 i4 = loa.i(24, wueVar, context, true);
                i4.setText(rf6.M0(2131742255, null));
                j.addView(i4, g2i.t(-1, 48, 7, 12, 12, 12, 8));
                int i5 = ave.U6;
                g.p0(i5);
                g.F(i5);
                s5g.c = g;
                g.show();
                i4.setOnClickListener(new ag(i4, i, g, (byte) 23));
            }
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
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
                wm9 wm9Var = (wm9) obj;
                String trim = ((EditTextBoldCursor) obj3).getText().toString().trim();
                String trim2 = ((EditTextBoldCursor) obj2).getText().toString().trim();
                if (!TextUtils.isEmpty(trim) && !TextUtils.isEmpty(trim2)) {
                    switch (wm9Var.a) {
                        case 0:
                            lm9 lm9Var = wm9Var.b;
                            TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = new TL_keyboard.TL_inlineButtonTypeUrl();
                            tL_inlineButtonTypeUrl.url = trim2;
                            lm9Var.a(trim, tL_inlineButtonTypeUrl);
                            return;
                        default:
                            lm9 lm9Var2 = wm9Var.b;
                            TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = new TL_keyboard.TL_inlineButtonTypeCopy();
                            tL_inlineButtonTypeCopy.copy_text = trim2;
                            lm9Var2.a(trim, tL_inlineButtonTypeCopy);
                            return;
                    }
                }
                return;
            case 12:
                je8 je8Var = (je8) obj2;
                ykb ykbVar = (ykb) obj;
                ?? tLMethod = new TLMethod();
                tLMethod.hash = ykbVar.hash;
                i2 = ((org.telegram.ui.ActionBar.e) ((SessionsActivity) je8Var.b)).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new pa7(je8Var, ykbVar, (byte) 25));
                ((jb1) ((ps) obj3).e).dismiss();
                return;
            case 13:
                tla tlaVar = (tla) obj3;
                ArrayList arrayList = (ArrayList) obj;
                ((f8b) obj2).F(arrayList);
                j41.b0(tlaVar.k1).Q(2131624068, 36, rf6.G(arrayList.size(), "BotPreviewsDeleted", new Object[0])).j();
                tlaVar.E(false);
                return;
            case 16:
                ((tcb) obj3).B0((rcb) obj2, (Runnable) obj, true);
                return;
            case 17:
                c0 c0Var = (c0) obj3;
                if (ave.i0(((d0) obj2).d, (yue) obj, true)) {
                    ave.s1(false, false);
                    zue zueVar = ave.I;
                    if (c0Var.e.f == 1) {
                        z = true;
                    }
                    ave.K1(zueVar, z, -1, null);
                    return;
                }
                return;
            case 22:
                j2g j2gVar = (j2g) obj3;
                c cVar = (c) obj;
                if (!((Boolean) obj2).booleanValue()) {
                    cVar.c.C();
                }
                if (j2gVar.getParentLayout() != null && j2gVar.getParentLayout().getFragmentStack().size() > 1) {
                    eVar = (org.telegram.ui.ActionBar.e) j2gVar.getParentLayout().getFragmentStack().get(j2gVar.getParentLayout().getFragmentStack().size() - 2);
                } else {
                    eVar = null;
                }
                e6i.a(cVar.a, new vb((byte) 7), null, null, null, new eq0(cVar, new b2g(j2gVar, eVar, (byte) 1), (byte) 4), false, true, new k44((u65) null, (x65) null));
                return;
            case 23:
                c cVar2 = (c) obj2;
                t11 h = bfVar.h(i, true, true);
                h.d();
                g2g g2gVar = new g2g((j2g) obj3, h, (byte) 0);
                c.V("disable backup: getting phrase...");
                cVar2.H(false, true, false, new p(cVar2, g2gVar, (s75) obj, (byte) 18));
                return;
            default:
                e3g e3gVar = (e3g) obj3;
                h42 h42Var = (h42) obj2;
                bh2 bh2Var = (bh2) obj;
                e3gVar.getClass();
                if (h42Var.getText().toString().getBytes(StandardCharsets.UTF_8).length > 960) {
                    int i3 = -e3gVar.s0;
                    e3gVar.s0 = i3;
                    pm.F3(i3, h42Var, null);
                    return;
                }
                String trim3 = h42Var.getText().toString().trim();
                if (!TextUtils.isEmpty(trim3)) {
                    str = trim3;
                }
                e3gVar.k0 = str;
                e3gVar.l0 = !bh2Var.b();
                boolean isEmpty = TextUtils.isEmpty(e3gVar.k0);
                TextView textView = e3gVar.T;
                if (isEmpty) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(e3gVar.k0);
                    e3gVar.T.setVisibility(0);
                }
                e3gVar.M0();
                bfVar.dismiss();
                e3gVar.z0();
                return;
        }
    }

    @Override
    public final void s(boolean z) {
        iqb iqbVar = (iqb) this.b;
        org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) this.c;
        pei.l(iqbVar, null, true, null, eVar.getParentActivity(), eVar, (l5) this.d);
    }

    @Override
    public final boolean t(jl3 jl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l6f l6fVar) {
        long j;
        String str;
        jqb jqbVar;
        long j2;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 2:
                ArrayList arrayList2 = (ArrayList) obj2;
                wu1 wu1Var = (wu1) obj;
                PhotoViewer photoViewer = ((mg8) obj3).b;
                if (arrayList.size() <= 1 && ((vi7) arrayList.get(0)).a != zhf.h(photoViewer.X).e() && charSequence == null) {
                    vi7 vi7Var = (vi7) arrayList.get(0);
                    long j3 = vi7Var.a;
                    Bundle m = os2.m("scrollToTopOnResume", true);
                    if (nth.B(j3)) {
                        m.putInt("enc_id", (int) (j3 & 4294967295L));
                    } else if (nth.D(j3)) {
                        m.putLong("user_id", j3);
                    } else {
                        m.putLong("chat_id", -j3);
                    }
                    wu1 wu1Var2 = new wu1(m);
                    if (vi7Var.b != 0) {
                        xq4.a(wu1Var2, vi7Var);
                    }
                    if (((LaunchActivity) photoViewer.H).v0(wu1Var2, true, false)) {
                        wu1Var2.tc(arrayList2);
                    } else {
                        jl3Var.finishFragment();
                    }
                } else {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        long j4 = ((vi7) arrayList.get(i3)).a;
                        if (charSequence != null) {
                            j = j4;
                            hba.B(photoViewer.X).q0(fba.d(charSequence.toString(), j, null, null, null, true, null, null, null, true, 0, 0, null, false));
                        } else {
                            j = j4;
                        }
                        hba.B(photoViewer.X).p0(arrayList2, j, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                    }
                    jl3Var.finishFragment();
                    if (wu1Var != null) {
                        wu1Var.o6();
                        UndoView undoView = wu1Var.R3;
                        if (undoView != null) {
                            if (arrayList.size() == 1) {
                                undoView.m(((vi7) arrayList.get(0)).a, Integer.valueOf(arrayList2.size()), 53);
                            } else {
                                undoView.k(0L, 53, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()), null, null);
                            }
                        }
                    }
                }
                return true;
            case 3:
                fw8 fw8Var = (fw8) obj3;
                s8d s8dVar = (s8d) obj2;
                jl3 jl3Var2 = (jl3) obj;
                long j5 = ((vi7) arrayList.get(0)).a;
                ProfileActivity profileActivity = fw8Var.b;
                iqb O0 = gg7.w1(ProfileActivity.E0(profileActivity)).O0(Long.valueOf(-j5));
                if (O0 != null && (O0.creator || ((jqbVar = O0.admin_rights) != null && jqbVar.add_admins))) {
                    profileActivity.getMessagesController().I(O0, s8dVar, new wt0(fw8Var, j5, jl3Var2, (byte) 7));
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                    String M0 = rf6.M0(2131754456, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    if (O0 == null) {
                        str = "";
                    } else {
                        str = O0.title;
                    }
                    bfVar.X = pm.X2(rf6.a0("AddMembersAlertNamesText", null, 2131754392, iif.r(s8dVar), str));
                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                    alertDialog$Builder.j(rf6.M0(2131754456, null), new bo1(fw8Var, j5, jl3Var, s8dVar, (byte) 8));
                    profileActivity.showDialog(bfVar);
                }
                return true;
            default:
                zxa zxaVar = (zxa) obj3;
                nxc nxcVar = (nxc) obj2;
                jl3 jl3Var3 = (jl3) obj;
                if (arrayList.isEmpty()) {
                    return false;
                }
                long j6 = ((vi7) arrayList.get(0)).a;
                Long l = (Long) gf2.e(zxaVar.a).r.get(nxcVar.slug);
                if (l != null) {
                    j2 = l.longValue();
                } else {
                    j2 = 0;
                }
                if (j2 != 0 && j2 != j6) {
                    sk.k0(zxaVar.getContext(), zxaVar.K0, zxaVar.a, nxcVar, j2, new a69(zxaVar, j6, nxcVar, jl3Var3, (byte) 4));
                    return true;
                }
                gf2.e(zxaVar.a).q(j6, new gwe(null, nxcVar.slug), null, true);
                jl3Var3.presentFragment(wu1.ra(j6), true);
                return true;
        }
    }

    @Override
    public final boolean w(jl3 jl3Var) {
        byte b = this.a;
        return false;
    }

    public da8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void I(ImageReceiver imageReceiver) {
    }

    @Override
    public final void t0(int i, Drawable drawable) {
    }

    @Override
    public final Object call() {
        RtpSender lambda$createSender$20;
        lambda$createSender$20 = ((PeerConnection) this.b).lambda$createSender$20((String) this.c, (String) this.d);
        return lambda$createSender$20;
    }
}
