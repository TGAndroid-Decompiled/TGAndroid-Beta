package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public class ja2 extends e implements tp5, kp7 {
    public TLRPC.TL_chatBannedRights A0;
    public TLRPC.TL_chatBannedRights B0;
    public final long C0;
    public TLRPC.User D0;
    public LinearLayout E;
    public TLRPC.UserFull E0;
    public EditTextBoldCursor F;
    public boolean F0;
    public LinearLayout G;
    public boolean G0;
    public kfa H;
    public boolean H0;
    public tnb I;
    public boolean I0;
    public tnb J;
    public boolean J0;
    public tnb K;
    public boolean K0;
    public tnb L;
    public TLRPC.ChatReactions L0;
    public s58 M;
    public TL_stories.TL_premium_boostsStatus M0;
    public tnb N;
    public boolean N0;
    public tnb O;
    public boolean O0;
    public tnb P;
    public boolean P0;
    public job Q;
    public final ArrayList Q0;
    public tnb R;
    public final ga2 R0;
    public LinearLayout S;
    public q49 S0;
    public LinearLayout T;
    public ValueAnimator T0;
    public tnb U;
    public tnb V;
    public tnb W;
    public tnb X;
    public tnb Y;
    public tnb Z;
    public hoa a;
    public tnb a0;
    public ie b;
    public tnb b0;
    public UndoView c;
    public ha2 c0;
    public LinearLayout d;
    public FrameLayout d0;
    public mc0 e;
    public rpb e0;
    public b91 f;
    public tnb f0;
    public tnb g0;
    public AnimatorSet h;
    public fp2 h0;
    public job i0;
    public tnb j0;
    public job k0;
    public tnb l0;
    public tnb m0;
    public RadialProgressView n;
    public tnb n0;
    public tnb o0;
    public tnb p0;
    public tnb q0;
    public final rc0 r;
    public tnb r0;
    public final up5 s;
    public job s0;
    public job t0;
    public tnb u0;
    public TLRPC.FileLocation v0;
    public qv3 w;
    public long w0;
    public u1 x;
    public TLRPC.Chat x0;
    public g1a y;
    public TLRPC.ChatFull y0;
    public TLRPC.TL_chatAdminRights z0;

    public ja2(Bundle bundle) {
        super(bundle);
        int i;
        this.Q0 = new ArrayList();
        this.R0 = new ga2(this);
        this.r = new rc0((wqb) null);
        this.w0 = bundle.getLong("chat_id", 0L);
        this.C0 = bundle.getLong("user_id", 0L);
        if (this.w0 != 0) {
            TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.w0));
            if (N0 != null && de2.V(N0)) {
                i = 1;
            } else {
                i = 2;
            }
            this.s = new up5(i, true, true);
            return;
        }
        this.s = new up5(0, false, false);
    }

    public static eoa Z(ja2 ja2Var) {
        return ja2Var.simpleActionBar;
    }

    public static eoa a0(ja2 ja2Var) {
        return ja2Var.simpleActionBar;
    }

    public static SpannableStringBuilder b0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        pg4 pg4Var = new pg4(10);
        pg4Var.a.setTypeface(hm.n1("fonts/num.otf"));
        pg4Var.f = brb.w0(null, brb.Ck, false);
        pg4Var.n = false;
        spannableStringBuilder.setSpan(pg4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public static String e0(TLRPC.User user) {
        String str = user.username;
        if (str != null) {
            return str;
        }
        ArrayList<TLRPC.TL_username> arrayList = user.usernames;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TLRPC.TL_username tL_username = arrayList.get(i);
            i++;
            TLRPC.TL_username tL_username2 = tL_username;
            if (tL_username2.active) {
                return tL_username2.username;
            }
        }
        return null;
    }

    @Override
    public final void H(float f) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override
    public final void O(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override
    public final void U(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        hm.c3(new yi1(this, photoSize2, inputFile, inputFile2, videoSize, photoSize, d, str));
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.m6));
        hashSet.add(Integer.valueOf(brb.yj));
        hashSet.add(Integer.valueOf(brb.xj));
        hashSet.add(Integer.valueOf(brb.wj));
        hashSet.add(Integer.valueOf(brb.U7));
        hashSet.add(Integer.valueOf(brb.T7));
        hashSet.add(Integer.valueOf(brb.S7));
        hashSet.add(Integer.valueOf(brb.R7));
        hashSet.add(Integer.valueOf(brb.Q7));
        hashSet.add(Integer.valueOf(brb.P7));
        hashSet.add(Integer.valueOf(brb.O7));
        hashSet.add(Integer.valueOf(brb.J7));
        hashSet.add(Integer.valueOf(brb.B6));
        hashSet.add(Integer.valueOf(brb.b7));
        hashSet.add(Integer.valueOf(brb.z6));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
    }

    public final boolean c0(boolean z) {
        qv3 qv3Var;
        EditTextBoldCursor editTextBoldCursor;
        String str;
        EditTextBoldCursor editTextBoldCursor2;
        String str2;
        String str3 = "";
        if (this.C0 != 0) {
            TLRPC.UserFull userFull = this.E0;
            if (userFull != null && (str2 = userFull.about) != null) {
                str3 = str2;
            }
            qv3 qv3Var2 = this.w;
            if ((qv3Var2 != null && !this.D0.first_name.equals(qv3Var2.getText().toString())) || ((editTextBoldCursor2 = this.F) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = nd6.M0(2131743349, null);
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.S = M0;
                    ieVar.U = nd6.M0(2131752932, null);
                    alertDialog$Builder.j(nd6.M0(2131754177, null), new da2(this, (byte) 0));
                    alertDialog$Builder.g(nd6.M0(2131747275, null), new da2(this, (byte) 1));
                    showDialog(ieVar);
                    return false;
                }
                return false;
            }
            return true;
        }
        TLRPC.ChatFull chatFull = this.y0;
        if (chatFull != null && (str = chatFull.about) != null) {
            str3 = str;
        }
        if ((chatFull != null && de2.T(this.x0) && this.y0.hidden_prehistory != this.K0) || (((qv3Var = this.w) != null && !this.x0.title.equals(qv3Var.getText().toString())) || (((editTextBoldCursor = this.F) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.F0 != this.x0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = nd6.M0(2131743349, "UserRestrictionsApplyChanges");
                ie ieVar2 = alertDialog$Builder2.a;
                ieVar2.S = M02;
                if (this.J0) {
                    ieVar2.U = nd6.M0(2131752239, "ChannelSettingsChangedAlert");
                } else {
                    ieVar2.U = nd6.M0(2131749123, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(nd6.M0(2131754177, "ApplyTheme"), new da2(this, (byte) 2));
                alertDialog$Builder2.g(nd6.M0(2131747275, "PassportDiscard"), new da2(this, (byte) 3));
                showDialog(ieVar2);
            }
            return false;
        }
        return true;
    }

    @Override
    public final android.view.View createView(android.content.Context r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ja2.createView(android.content.Context):android.view.View");
    }

    public final void d0() {
        String str;
        if (this.f0 == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) getMessagesController().H2.f(-this.w0);
        if (arrayList != null && !arrayList.isEmpty()) {
            s67 s67Var = (s67) b10.g(1, arrayList);
            if (!TextUtils.isEmpty(s67Var.z)) {
                str = s67Var.z.toString();
            } else if (!TextUtils.isEmpty(s67Var.v)) {
                str = s67Var.v.toString();
            } else {
                str = "";
            }
        } else {
            str = null;
        }
        TLRPC.ChatFull chatFull = this.y0;
        if (chatFull != null && !chatFull.has_welcome_messages && str == null) {
            str = nd6.M0(2131742491, null);
        }
        this.f0.u(nd6.M0(2131742497, null), str, false, 2131231931, true);
    }

    @Override
    public final void didReceivedNotification(int r13, int r14, java.lang.Object... r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ja2.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    @Override
    public final void dismissCurrentDialog() {
        if (this.s.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        if (dialog != this.s.c && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }

    public final void f0() {
        wi1 wi1Var = new wi1(-this.x0.id);
        wi1Var.m0 = this;
        presentFragment(wi1Var);
        ye7.t1(this.currentAccount).Y3.edit().putInt("boostingappearance", ye7.t1(this.currentAccount).Y3.getInt("boostingappearance", 0) + 1).apply();
    }

    public final void g0(ie ieVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, long j, wh1 wh1Var) {
        ieVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        j66 j66Var = new j66(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        j66Var.s1(wh1Var);
        j66Var.r1(tL_premium_boostsStatus, true);
        j66Var.t1(j);
        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-j));
        if (N0 != null) {
            j66Var.L2 = new zy1(this, N0, (byte) 26);
        }
        showDialog(j66Var);
    }

    @Override
    public final pf8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override
    public final g1a getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ha2 ha2Var = this.c0;
        int i = brb.i6;
        arrayList.add(new csb(ha2Var, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.c0, 4, new Class[]{tnb.class}, new String[]{"textView"}, (Drawable[]) null, (bsb) null, brb.u6));
        arrayList.add(new csb(this.c0, 0, new Class[]{tnb.class}, new String[]{"imageView"}, (Drawable[]) null, (bsb) null, brb.v6));
        arrayList.add(new csb(this.U, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.X, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.W, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        tnb tnbVar = this.V;
        if (tnbVar != null) {
            arrayList.add(new csb(tnbVar, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        }
        arrayList.add(new csb(this.Y, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.Z, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.J, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.O, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.I, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.k6));
        arrayList.add(new csb(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.l6));
        LinearLayout linearLayout = this.E;
        int i2 = brb.d6;
        arrayList.add(new csb(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i2));
        arrayList.add(new csb(this.G, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i2));
        arrayList.add(new csb(this.d0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i2));
        arrayList.add(new csb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i2));
        arrayList.add(new csb(this.S, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i2));
        arrayList.add(new csb(this.e0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.e0, 4, new Class[]{rpb.class}, new String[]{"textView"}, (Drawable[]) null, (bsb) null, brb.p7));
        arrayList.add(new csb((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.P, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        tnb tnbVar2 = this.L;
        if (tnbVar2 != null) {
            arrayList.add(new csb(tnbVar2, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        }
        tnb tnbVar3 = this.b0;
        if (tnbVar3 != null) {
            arrayList.add(new csb(tnbVar3, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        }
        return arrayList;
    }

    public final void h0(FrameLayout frameLayout, View view) {
        SpannableStringBuilder S2;
        if (!this.G0) {
            TLRPC.ChatFull chatFull = this.y0;
            if (chatFull != null && chatFull.linked_chat_id != 0) {
                S2 = hm.S2(nd6.M0(2131752214, "ChannelTopicsDiscussionForbidden"));
            } else {
                S2 = hm.S2(nd6.G(getMessagesController().m4.w1.f(), "ChannelTopicsForbidden", new Object[0]));
            }
            d41.b0(this).Q(2131624290, 36, S2).j();
            try {
                frameLayout.performHapticFeedback(3);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        ?? eVar = new e(null);
        eVar.a = -this.w0;
        eVar.setResourceProvider(this.resourceProvider);
        boolean z = this.F0;
        boolean z2 = this.H0;
        boolean z3 = this.I0;
        qp0 qp0Var = new qp0(this, view, (byte) 1);
        eVar.c = z;
        eVar.d = z2;
        eVar.e = z3;
        eVar.h = qp0Var;
        presentFragment((e) eVar);
    }

    public final void i0() {
        int i = this.currentAccount;
        TL_bots.BotVerifierSettings botVerifierSettings = this.E0.bot_info.verifier_settings;
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        Bundle j = te4.j(16, "onlySelect", "dialogsType", true);
        j.putBoolean("resetDelegate", false);
        bl3 bl3Var = new bl3(j);
        bl3Var.setCurrentAccount(i);
        bl3Var.E2 = new gg(bl3Var, i, this.C0, botVerifierSettings);
        S.presentFragment(bl3Var);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(long j, long j2) {
        ye7.t1(this.currentAccount).a3(j, j2, true, false, new q92(this, (byte) 1));
    }

    public final void k0() {
        this.P0 = true;
        op7 f = op7.f(this.currentAccount);
        int i = ye7.t5;
        f.k(2, 2);
    }

    public final void l0() {
        this.v0 = null;
        long j = this.C0;
        if (j == 0) {
            ye7.t1(this.currentAccount).z(this.w0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
            tL_photos_updateProfilePhoto.bot = getMessagesController().p1(j);
            tL_photos_updateProfilePhoto.flags |= 2;
            tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
            getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new ca2(this, (byte) 2));
        }
        s0(false, true);
        mc0 mc0Var = this.e;
        Object obj = this.D0;
        if (obj == null) {
            obj = this.x0;
        }
        mc0Var.n(null, null, this.r, obj);
        this.S0.H(0);
        this.c0.e.d();
    }

    public final void m0() {
        TLRPC.TL_messages_getExportedChatInvites tL_messages_getExportedChatInvites = new TLRPC.TL_messages_getExportedChatInvites();
        tL_messages_getExportedChatInvites.peer = getMessagesController().k1(-this.w0);
        tL_messages_getExportedChatInvites.admin_id = getMessagesController().r1(getUserConfig().f());
        tL_messages_getExportedChatInvites.limit = 0;
        getConnectionsManager().sendRequest(tL_messages_getExportedChatInvites, new ca2(this, (byte) 0));
    }

    public final void n0() {
        boolean z;
        if (this.v0 != null) {
            z = true;
        } else {
            z = false;
        }
        this.s.n(z, new ea2(this, (byte) 0), new o1(this, (byte) 17), 0);
        this.S0.H(0);
        this.S0.K(43);
        this.c0.e.d();
    }

    public final void o0() {
        qv3 qv3Var;
        boolean z;
        boolean z2;
        String str;
        String str2;
        if (!this.O0 && (qv3Var = this.w) != null) {
            if (qv3Var.a.length() == 0) {
                Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                hm.z3(this.w);
                return;
            }
            boolean z3 = true;
            this.O0 = true;
            String str3 = "";
            if (this.D0 != null) {
                TL_bots.setBotInfo setbotinfo = new TL_bots.setBotInfo();
                setbotinfo.bot = getMessagesController().r1(this.D0);
                setbotinfo.flags |= 4;
                setbotinfo.lang_code = "";
                if (!this.D0.first_name.equals(this.w.getText().toString())) {
                    setbotinfo.name = this.w.getText().toString();
                    setbotinfo.flags |= 8;
                }
                TLRPC.UserFull userFull = this.E0;
                if (userFull != null && (str2 = userFull.about) != null) {
                    str3 = str2;
                }
                EditTextBoldCursor editTextBoldCursor = this.F;
                if (editTextBoldCursor != null && !str3.equals(editTextBoldCursor.getText().toString())) {
                    setbotinfo.about = this.F.getText().toString();
                    setbotinfo.flags |= 1;
                }
                this.b = new ie(3, null, getParentActivity());
                this.b.setOnCancelListener(new gu0(this, getConnectionsManager().sendRequest(setbotinfo, new qm(this, setbotinfo, (byte) 20)), (byte) 4));
                this.b.show();
            } else if (!de2.T(this.x0) && (!this.K0 || this.F0)) {
                getMessagesController().R(getParentActivity(), this.w0, this, new da2(this, (byte) 5), null);
            } else {
                if (this.y0 != null && de2.T(this.x0)) {
                    TLRPC.ChatFull chatFull = this.y0;
                    boolean z4 = chatFull.hidden_prehistory;
                    boolean z5 = this.K0;
                    if (z4 != z5) {
                        chatFull.hidden_prehistory = z5;
                        getMessagesController().q5(this.w0, this.K0);
                    }
                }
                if (this.s.g()) {
                    this.N0 = true;
                    ie ieVar = new ie(3, null, getParentActivity());
                    this.b = ieVar;
                    ieVar.setOnCancelListener(new dt0(this, (byte) 5));
                    this.b.show();
                    return;
                }
                if (!this.x0.title.equals(this.w.getText().toString())) {
                    getMessagesController().A(this.w0, this.w.getText().toString(), null);
                }
                TLRPC.ChatFull chatFull2 = this.y0;
                if (chatFull2 != null && (str = chatFull2.about) != null) {
                    str3 = str;
                }
                EditTextBoldCursor editTextBoldCursor2 = this.F;
                if (editTextBoldCursor2 != null && !str3.equals(editTextBoldCursor2.getText().toString())) {
                    ye7 messagesController = getMessagesController();
                    long j = this.w0;
                    String obj = this.F.getText().toString();
                    TLRPC.ChatFull chatFull3 = this.y0;
                    messagesController.getClass();
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = messagesController.k1(-j);
                    tL_messages_editChatAbout.about = obj;
                    messagesController.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new e85(messagesController, chatFull3, obj, (byte) 20), 64);
                }
                boolean z6 = this.F0;
                TLRPC.Chat chat = this.x0;
                boolean z7 = chat.forum;
                if (z6 != z7 || this.H0 != chat.forum_tabs || this.I0 != chat.forum_sidebar) {
                    if (this.H0 != chat.forum_tabs) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.I0 != chat.forum_sidebar) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z6 == z7) {
                        z3 = false;
                    }
                    getMessagesController().p5(this.w0, this.F0, this.H0, this.I0);
                    if (this.F0 && !this.H0 && (z3 || z)) {
                        List fragmentStack = getParentLayout().getFragmentStack();
                        for (int i = 0; i < fragmentStack.size(); i++) {
                            if ((fragmentStack.get(i) instanceof zv1) && ((zv1) fragmentStack.get(i)).getArguments().getLong("chat_id") == this.w0) {
                                ((ActionBarLayout) getParentLayout()).a0(i);
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", this.w0);
                                qm5 parentLayout = getParentLayout();
                                HashSet hashSet = u2c.s1;
                                ((ActionBarLayout) parentLayout).b(i, u2c.F0(getMessagesController(), getMessagesStorage(), bundle));
                            }
                        }
                    }
                    if (z || z2) {
                        v0(z);
                    }
                }
                finishFragment();
            }
        }
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.s.h(i, i2, intent);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        qv3 qv3Var = this.w;
        if (qv3Var != null && qv3Var.e) {
            if (z) {
                qv3Var.k(true);
                return false;
            }
            return false;
        }
        return c0(z);
    }

    @Override
    public final void onBecomeFullyHidden() {
        UndoView undoView = this.c;
        if (undoView != null) {
            undoView.d(0, true);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ja2.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        up5 up5Var = this.s;
        if (up5Var != null) {
            up5Var.c();
        }
        if (this.x0 != null) {
            getNotificationCenter().n(this, op7.T);
            getNotificationCenter().n(this, op7.u5);
            getNotificationCenter().n(this, op7.a5);
            getNotificationCenter().n(this, op7.N3);
        } else {
            getNotificationCenter().n(this, op7.E0);
            if (this.D0.bot) {
                getNotificationCenter().n(this, op7.D3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, op7.y1);
        getNotificationCenter().n(this, op7.b1);
        qv3 qv3Var = this.w;
        if (qv3Var != null) {
            qv3Var.o();
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        UndoView undoView = this.c;
        if (undoView != null) {
            undoView.setTranslationY(-i4);
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        ArrayList arrayList = this.Q0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((wm) obj).n(null);
        }
        qv3 qv3Var = this.w;
        if (qv3Var != null) {
            qv3Var.r();
        }
        UndoView undoView = this.c;
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.s.i();
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        this.s.j(i, strArr, iArr);
    }

    @Override
    public final void onResume() {
        super.onResume();
        qv3 qv3Var = this.w;
        if (qv3Var != null) {
            qv3Var.s();
            this.w.getEditText().requestFocus();
        }
        t0();
        hm.V2(getParentActivity(), this.classGuid);
        u0(true, true);
        this.s.k();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.F;
            if (editTextBoldCursor != null) {
                asb.l(editTextBoldCursor, 30, brb.G6, null);
            }
            mc0 mc0Var = this.e;
            if (mc0Var != null) {
                mc0Var.invalidate();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void p0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ja2.p0():void");
    }

    public final void q0(TLRPC.ChatFull chatFull) {
        boolean z;
        wm wmVar;
        this.y0 = chatFull;
        if (chatFull != null) {
            TLRPC.Chat chat = this.x0;
            if (chat == null) {
                chat = getMessagesController().N0(Long.valueOf(this.w0));
                this.x0 = chat;
            }
            if (de2.T(chat) && !this.y0.hidden_prehistory) {
                z = false;
            } else {
                z = true;
            }
            this.K0 = z;
            this.L0 = this.y0.available_reactions;
            this.Q0.clear();
            ArrayList arrayList = this.Q0;
            TLRPC.Chat chat2 = this.x0;
            TLRPC.ChatFull chatFull2 = this.y0;
            ArrayList arrayList2 = new ArrayList();
            if (chatFull2 != null && de2.V(chat2)) {
                TLRPC.ChatReactions chatReactions = chatFull2.available_reactions;
                if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                    ArrayList<TLRPC.Reaction> arrayList3 = ((TLRPC.TL_chatReactionsSome) chatReactions).reactions;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        TLRPC.Reaction reaction = arrayList3.get(i);
                        i++;
                        TLRPC.Reaction reaction2 = reaction;
                        if (reaction2 instanceof TLRPC.TL_reactionEmoji) {
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) iu6.d0(aec.t0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (tL_availableReaction != null) {
                                wmVar = wm.l(aec.t0, wm.f(), tL_availableReaction.activate_animation);
                            }
                        } else if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                            wmVar = wm.m(aec.t0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, wm.f());
                        } else {
                            wmVar = null;
                        }
                        if (wmVar != null) {
                            arrayList2.add(wmVar);
                            wmVar.a(null);
                        }
                    }
                } else if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                    ArrayList arrayList4 = iu6.d0(aec.t0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction2 != null) {
                            wm l = wm.l(aec.t0, wm.f(), tL_availableReaction2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.a0 != null && getMessagesController().m4.K2.f && de2.V(this.x0)) {
                this.a0.setVisibility(0);
            }
        }
        d0();
    }

    public final void r0(TLRPC.UserFull userFull) {
        TL_bots.BotInfo botInfo;
        int i;
        TL_bots.BotInfo botInfo2;
        boolean z;
        TL_payments.starRefProgram starrefprogram;
        String format;
        TLRPC.User Y1;
        this.E0 = userFull;
        if (userFull != null) {
            if (this.D0 == null) {
                long j = this.C0;
                if (j == 0) {
                    Y1 = null;
                } else {
                    Y1 = getMessagesController().Y1(Long.valueOf(j));
                }
                this.D0 = Y1;
            }
            tnb tnbVar = this.o0;
            int i2 = 0;
            if (tnbVar != null) {
                if (this.E0 == null) {
                    z = true;
                } else {
                    z = false;
                }
                tnbVar.h(45, z, true);
                TLRPC.UserFull userFull2 = this.E0;
                if (userFull2 != null) {
                    tnb tnbVar2 = this.o0;
                    if (userFull2.starref_program == null) {
                        format = nd6.M0(2131754338, null);
                    } else {
                        format = String.format(Locale.US, "%.1f%%", Float.valueOf(starrefprogram.commission_permille / 10.0f));
                    }
                    tnbVar2.w(format, false);
                }
            }
            tnb tnbVar3 = this.u0;
            if (tnbVar3 != null) {
                TLRPC.UserFull userFull3 = this.E0;
                if (userFull3 != null && (botInfo2 = userFull3.bot_info) != null && botInfo2.verifier_settings != null) {
                    i = 0;
                } else {
                    i = 8;
                }
                tnbVar3.setVisibility(i);
            }
            job jobVar = this.t0;
            if (jobVar != null) {
                TLRPC.UserFull userFull4 = this.E0;
                if (userFull4 == null || (botInfo = userFull4.bot_info) == null || botInfo.verifier_settings == null) {
                    i2 = 8;
                }
                jobVar.setVisibility(i2);
            }
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        up5 up5Var = this.s;
        if (up5Var != null) {
            up5Var.f = bundle.getString("path");
        }
    }

    public final void s0(boolean z, boolean z2) {
        if (this.n == null) {
            return;
        }
        AnimatorSet animatorSet = this.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.h = null;
        }
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.h = animatorSet2;
            RadialProgressView radialProgressView = this.n;
            if (z) {
                radialProgressView.setVisibility(0);
                this.f.setVisibility(0);
                AnimatorSet animatorSet3 = this.h;
                RadialProgressView radialProgressView2 = this.n;
                Property property = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView2, property, 1.0f), ObjectAnimator.ofFloat(this.f, property, 1.0f));
            } else {
                Property property2 = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView, property2, 0.0f), ObjectAnimator.ofFloat(this.f, property2, 0.0f));
            }
            this.h.setDuration(180L);
            this.h.addListener(new y7((byte) 16, this, z));
            this.h.start();
            return;
        }
        RadialProgressView radialProgressView3 = this.n;
        if (z) {
            radialProgressView3.setAlpha(1.0f);
            this.n.setVisibility(0);
            this.f.setAlpha(1.0f);
            this.f.setVisibility(0);
            return;
        }
        radialProgressView3.setAlpha(0.0f);
        this.n.setVisibility(4);
        this.f.setAlpha(0.0f);
        this.f.setVisibility(4);
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        up5 up5Var = this.s;
        if (up5Var != null && (str = up5Var.f) != null) {
            bundle.putString("path", str);
        }
        qv3 qv3Var = this.w;
        if (qv3Var != null) {
            String obj = qv3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    public final void t0() {
        tnb tnbVar;
        tnb tnbVar2;
        boolean z;
        j68 j68Var;
        int v0;
        boolean o;
        int i;
        ArrayList<Integer> arrayList;
        int i2;
        int i3;
        s58 s58Var = this.M;
        if (s58Var != null) {
            TLRPC.Chat chat = this.x0;
            tnb tnbVar3 = this.O;
            if ((tnbVar3 != null && tnbVar3.getVisibility() == 0) || (((tnbVar = this.R) != null && tnbVar.getVisibility() == 0) || ((de2.n0(this.x0) && de2.N(this.x0)) || ((tnbVar2 = this.N) != null && tnbVar2.getVisibility() == 0)))) {
                z = true;
            } else {
                z = false;
            }
            Paint paint = s58Var.n;
            int i4 = s58Var.a;
            wqb wqbVar = s58Var.d;
            if (chat != null) {
                s58Var.w = z;
                oe7 oe7Var = null;
                s58Var.r = new qnb(uw3.m(chat.title, brb.o2.getFontMetricsInt(), false, null, 0), 13.0f, hm.o());
                j68 j68Var2 = s58Var.x;
                if (j68Var2 != null) {
                    j68Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = chat.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i5 = j68.j;
                    int i6 = tL_emojiStatusCollectible.center_color | (-16777216);
                    j68Var = new j68(i6, i6, i6, tL_emojiStatusCollectible.document_id);
                    s58Var.x = j68Var;
                } else {
                    if (de2.I(chat) >= 0) {
                        j68 c = j68.c(i4, de2.I(chat));
                        c.a = hm.L(11.0f);
                        c.d();
                        j68Var = c;
                    } else {
                        j68Var = null;
                    }
                    s58Var.x = j68Var;
                }
                if (j68Var != null) {
                    j68Var.e(s58Var);
                }
                TLRPC.PeerColor peerColor = chat.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    if (wqbVar != null) {
                        o = wqbVar.a();
                    } else {
                        o = brb.I.o();
                    }
                    if (o && (tL_peerColorCollectible.flags & 1) != 0) {
                        i = tL_peerColorCollectible.dark_accent_color;
                    } else {
                        i = tL_peerColorCollectible.accent_color;
                    }
                    if (!o || (arrayList = tL_peerColorCollectible.dark_colors) == null) {
                        arrayList = tL_peerColorCollectible.colors;
                    }
                    int intValue = arrayList.get(0).intValue() | (-16777216);
                    if (arrayList.size() >= 2) {
                        i2 = arrayList.get(1).intValue() | (-16777216);
                    } else {
                        i2 = intValue;
                    }
                    if (arrayList.size() >= 3) {
                        i3 = arrayList.get(2).intValue() | (-16777216);
                    } else {
                        i3 = intValue;
                    }
                    s58Var.r.m(i);
                    paint.setColor(brb.p1(0.1f, i));
                    j68 j68Var3 = new j68(intValue, i2, i3, tL_peerColorCollectible.gift_emoji_id);
                    j68Var3.a = hm.L(11.0f);
                    j68Var3.d();
                    s58Var.y = j68Var3;
                    j68Var3.e(s58Var);
                    return;
                }
                int F = de2.F(chat);
                if (F < 7) {
                    int i7 = brb.r8[F];
                    s58Var.s = i7;
                    v0 = brb.v0(i7, wqbVar);
                } else {
                    pe7 pe7Var = ye7.t1(aec.t0).F3;
                    if (pe7Var != null) {
                        oe7Var = pe7Var.d(F);
                    }
                    if (oe7Var != null) {
                        s58Var.s = -1;
                        v0 = oe7Var.f();
                    } else {
                        int i8 = brb.r8[0];
                        s58Var.s = i8;
                        v0 = brb.v0(i8, wqbVar);
                    }
                }
                s58Var.r.m(v0);
                paint.setColor(brb.p1(0.1f, v0));
                j68 a = j68.a(i4, F);
                a.a = hm.L(11.0f);
                a.d();
                s58Var.y = a;
                a.e(s58Var);
            }
        }
    }

    public final void u0(boolean z, boolean z2) {
        boolean z3;
        int i;
        boolean z4;
        boolean z5;
        boolean z6;
        int i2;
        boolean z7;
        int i3;
        int i4;
        int i5;
        boolean z8;
        boolean z9;
        int i6;
        boolean z10;
        int i7;
        String str;
        int i8;
        boolean z11;
        boolean z12;
        float f;
        float f2;
        int i9;
        tnb tnbVar;
        TLRPC.ChatFull chatFull;
        String str2;
        int i10;
        String M0;
        tnb tnbVar2;
        tnb tnbVar3;
        boolean z13;
        tnb tnbVar4;
        tnb tnbVar5;
        boolean z14;
        String str3;
        int i11;
        String format;
        tnb tnbVar6;
        tnb tnbVar7;
        boolean z15;
        boolean z16;
        boolean z17;
        int i12;
        int i13;
        tnb tnbVar8;
        tnb tnbVar9;
        tnb tnbVar10;
        TLRPC.Chat N0;
        if (z && (N0 = getMessagesController().N0(Long.valueOf(this.w0))) != null) {
            this.x0 = N0;
        }
        boolean t0 = de2.t0(this.x0);
        job jobVar = this.Q;
        if (jobVar != null) {
            if (this.J == null && (((tnbVar8 = this.K) == null || tnbVar8.getVisibility() != 0) && (((tnbVar9 = this.O) == null || tnbVar9.getVisibility() != 0) && ((tnbVar10 = this.I) == null || tnbVar10.getVisibility() != 0)))) {
                i13 = 8;
            } else {
                i13 = 0;
            }
            jobVar.setVisibility(i13);
        }
        tnb tnbVar11 = this.Z;
        if (tnbVar11 != null) {
            if (de2.T(this.x0)) {
                i12 = 0;
            } else {
                i12 = 8;
            }
            tnbVar11.setVisibility(i12);
        }
        tnb tnbVar12 = this.K;
        if (tnbVar12 != null) {
            TLRPC.ChatFull chatFull2 = this.y0;
            if (chatFull2 != null && (this.J0 || chatFull2.linked_chat_id != 0)) {
                tnbVar12.setVisibility(0);
                if (this.y0.linked_chat_id == 0) {
                    this.K.u(nd6.M0(2131751322, "Discussion"), nd6.M0(2131751314, "DiscussionInfoShort"), false, 2131232118, true);
                } else {
                    TLRPC.Chat N02 = getMessagesController().N0(Long.valueOf(this.y0.linked_chat_id));
                    if (N02 == null) {
                        this.K.setVisibility(8);
                    } else if (this.J0) {
                        String K = de2.K(N02, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        tnb tnbVar13 = this.K;
                        if (isEmpty) {
                            tnbVar13.u(nd6.M0(2131751322, "Discussion"), N02.title, false, 2131232118, true);
                        } else {
                            tnbVar13.u(nd6.M0(2131751322, "Discussion"), b10.i("@", K), false, 2131232118, true);
                        }
                    } else {
                        String K2 = de2.K(N02, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        tnb tnbVar14 = this.K;
                        if (isEmpty2) {
                            String M02 = nd6.M0(2131748605, "LinkedChannel");
                            String str4 = N02.title;
                            tnb tnbVar15 = this.R;
                            if (tnbVar15 != null && tnbVar15.getVisibility() == 0) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            tnbVar14.u(M02, str4, false, 2131232094, z17);
                        } else {
                            String M03 = nd6.M0(2131748605, "LinkedChannel");
                            String i14 = b10.i("@", K2);
                            tnb tnbVar16 = this.R;
                            if (tnbVar16 != null && tnbVar16.getVisibility() == 0) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            tnbVar14.u(M03, i14, false, 2131232094, z16);
                        }
                    }
                }
            } else {
                tnbVar12.setVisibility(8);
            }
        }
        tnb tnbVar17 = this.I;
        if (tnbVar17 != null) {
            TLRPC.ChatFull chatFull3 = this.y0;
            if (chatFull3 != null && chatFull3.can_set_location) {
                tnbVar17.setVisibility(0);
                TLRPC.ChannelLocation channelLocation = this.y0.location;
                boolean z18 = channelLocation instanceof TLRPC.TL_channelLocation;
                tnb tnbVar18 = this.I;
                if (z18) {
                    tnbVar18.q(nd6.M0(2131753922, "AttachLocation"), ((TLRPC.TL_channelLocation) channelLocation).address, z2, true);
                } else {
                    tnbVar18.q(nd6.M0(2131753922, "AttachLocation"), "Unknown address", z2, true);
                }
            } else {
                tnbVar17.setVisibility(8);
            }
        }
        if (this.J != null) {
            TLRPC.ChatFull chatFull4 = this.y0;
            if (chatFull4 != null && (chatFull4.location instanceof TLRPC.TL_channelLocation)) {
                if (!t0) {
                    format = nd6.M0(2131743552, "TypeLocationGroupEdit");
                } else {
                    format = String.format(b10.k(new StringBuilder("https://"), getMessagesController().N2, "/%s"), de2.K(this.x0, false));
                }
                String str5 = format;
                tnb tnbVar19 = this.J;
                String M04 = nd6.M0(2131743553, "TypeLocationGroup");
                tnb tnbVar20 = this.O;
                if ((tnbVar20 != null && tnbVar20.getVisibility() == 0) || (((tnbVar6 = this.K) != null && tnbVar6.getVisibility() == 0) || ((tnbVar7 = this.R) != null && tnbVar7.getVisibility() == 0))) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                tnbVar19.u(M04, str5, false, 2131232094, z15);
            } else {
                boolean z19 = this.x0.noforwards;
                if (this.J0) {
                    if (!t0) {
                        if (z19) {
                            str3 = "TypePrivateRestrictedForwards";
                            i11 = 2131743544;
                        } else {
                            str3 = "TypePrivate";
                            i11 = 2131743547;
                        }
                    } else {
                        str3 = "TypePublic";
                        i11 = 2131743543;
                    }
                    M0 = nd6.M0(i11, str3);
                } else {
                    if (!t0) {
                        if (z19) {
                            str2 = "TypePrivateGroupRestrictedForwards";
                            i10 = 2131743545;
                        } else {
                            str2 = "TypePrivateGroup";
                            i10 = 2131743546;
                        }
                    } else {
                        str2 = "TypePublicGroup";
                        i10 = 2131743542;
                    }
                    M0 = nd6.M0(i10, str2);
                }
                String str6 = M0;
                boolean z20 = this.J0;
                tnb tnbVar21 = this.J;
                if (z20) {
                    String M05 = nd6.M0(2131752210, "ChannelType");
                    tnb tnbVar22 = this.O;
                    if ((tnbVar22 != null && tnbVar22.getVisibility() == 0) || (((tnbVar4 = this.K) != null && tnbVar4.getVisibility() == 0) || ((tnbVar5 = this.R) != null && tnbVar5.getVisibility() == 0))) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    tnbVar21.u(M05, str6, false, 2131232094, z14);
                } else {
                    String M06 = nd6.M0(2131749114, "GroupType");
                    tnb tnbVar23 = this.O;
                    if ((tnbVar23 != null && tnbVar23.getVisibility() == 0) || (((tnbVar2 = this.K) != null && tnbVar2.getVisibility() == 0) || ((tnbVar3 = this.R) != null && tnbVar3.getVisibility() == 0))) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    tnbVar21.u(M06, str6, false, 2131232181, z13);
                }
            }
        }
        if (this.O != null) {
            if (this.K0 && !this.F0) {
                str = "ChatHistoryHidden";
                i8 = 2131752165;
            } else {
                str = "ChatHistoryVisible";
                i8 = 2131752161;
            }
            String M07 = nd6.M0(i8, str);
            tnb tnbVar24 = this.O;
            String M08 = nd6.M0(2131752162, "ChatHistoryShort");
            if (this.R != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            tnbVar24.u(M08, M07, z2, 2131232118, z11);
            this.O.setEnabled(!this.F0);
            if (!this.F0 && !t0 && ((chatFull = this.y0) == null || (chatFull.linked_chat_id == 0 && !(chatFull.location instanceof TLRPC.TL_channelLocation)))) {
                z12 = true;
            } else {
                z12 = false;
            }
            ValueAnimator valueAnimator = this.T0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f3 = 0.0f;
            if (this.O.getAlpha() <= 0.0f && !z12) {
                this.O.setVisibility(8);
                t0();
            } else {
                float f4 = 1.0f;
                if (this.O.getVisibility() != 0 || this.O.getAlpha() < 1.0f || !z12) {
                    ArrayList arrayList = new ArrayList();
                    int i15 = 0;
                    boolean z21 = false;
                    while (i15 < this.G.getChildCount()) {
                        LinearLayout linearLayout = this.G;
                        if (!z21) {
                            if (linearLayout.getChildAt(i15) == this.O) {
                                z21 = true;
                            }
                        } else {
                            arrayList.add(linearLayout.getChildAt(i15));
                        }
                        i15++;
                        z21 = z21;
                    }
                    int i16 = 0;
                    boolean z22 = false;
                    while (i16 < this.x.getChildCount()) {
                        u1 u1Var = this.x;
                        if (!z22) {
                            if (u1Var.getChildAt(i16) == this.G) {
                                z22 = true;
                            }
                        } else {
                            arrayList.add(u1Var.getChildAt(i16));
                        }
                        i16++;
                        z22 = z22;
                    }
                    if (this.O.getVisibility() != 0) {
                        this.O.setAlpha(0.0f);
                        this.O.setTranslationY((-tnbVar.getHeight()) / 2.0f);
                    }
                    this.O.setVisibility(0);
                    for (int i17 = 0; i17 < arrayList.size(); i17++) {
                        ((View) arrayList.get(i17)).setTranslationY((1.0f - this.O.getAlpha()) * (-this.O.getHeight()));
                    }
                    tnb tnbVar25 = this.O;
                    if (z2) {
                        float alpha = tnbVar25.getAlpha();
                        if (z12) {
                            f3 = 1.0f;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f3);
                        this.T0 = ofFloat;
                        ofFloat.addUpdateListener(new ll(this, arrayList, (byte) 8));
                        this.T0.addListener(new qx(this, z12, arrayList, (byte) 2));
                        this.T0.setDuration(320L);
                        this.T0.setInterpolator(r53.h);
                        this.T0.start();
                    } else {
                        if (z12) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        tnbVar25.setAlpha(f);
                        tnb tnbVar26 = this.O;
                        float f5 = (-tnbVar26.getHeight()) / 2.0f;
                        if (z12) {
                            f2 = 0.0f;
                        } else {
                            f2 = 1.0f;
                        }
                        tnbVar26.setTranslationY(f5 * f2);
                        tnb tnbVar27 = this.O;
                        if (!z12) {
                            f4 = 0.0f;
                        }
                        tnbVar27.setScaleY((f4 * 0.8f) + 0.2f);
                        tnb tnbVar28 = this.O;
                        if (z12) {
                            i9 = 0;
                        } else {
                            i9 = 8;
                        }
                        tnbVar28.setVisibility(i9);
                        for (int i18 = 0; i18 < arrayList.size(); i18++) {
                            ((View) arrayList.get(i18)).setTranslationY(0.0f);
                        }
                        this.T0 = null;
                    }
                }
            }
        }
        if (this.U != null) {
            if (this.y0 != null) {
                tnb tnbVar29 = this.V;
                if (tnbVar29 != null) {
                    if (tnbVar29.getParent() == null) {
                        i = 0;
                        this.S.addView(this.V, this.S.indexOfChild(this.U) + 1, dve.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    tnb tnbVar30 = this.V;
                    if (this.y0.requests_pending > 0) {
                        i7 = i;
                    } else {
                        i7 = 8;
                    }
                    tnbVar30.setVisibility(i7);
                } else {
                    i = 0;
                }
                if (this.J0 && !de2.Y(this.x0)) {
                    tnb tnbVar31 = this.U;
                    String M09 = nd6.M0(2131752223, "ChannelSubscribers");
                    Object[] objArr = new Object[1];
                    objArr[i] = Integer.valueOf(this.y0.participants_count);
                    tnbVar31.u(M09, String.format("%d", objArr), false, 2131232181, true);
                    tnb tnbVar32 = this.Y;
                    CharSequence M010 = nd6.M0(2131752395, null);
                    TLRPC.ChatFull chatFull5 = this.y0;
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = Integer.valueOf(Math.max(chatFull5.banned_count, chatFull5.kicked_count));
                    CharSequence format2 = String.format("%d", objArr2);
                    tnb tnbVar33 = this.Z;
                    if (tnbVar33 != null && tnbVar33.getVisibility() == 0) {
                        z10 = 1;
                    } else {
                        z10 = i;
                    }
                    tnbVar32.u(M010, format2, false, 2131232421, z10);
                    z3 = z2;
                } else {
                    boolean T = de2.T(this.x0);
                    tnb tnbVar34 = this.U;
                    if (T) {
                        CharSequence M011 = nd6.M0(2131752317, "ChannelMembers");
                        Object[] objArr3 = new Object[1];
                        objArr3[i] = Integer.valueOf(this.y0.participants_count);
                        tnbVar34.u(M011, String.format("%d", objArr3), false, 2131232181, true);
                    } else {
                        CharSequence M012 = nd6.M0(2131752317, "ChannelMembers");
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(this.y0.participants.participants.size());
                        CharSequence format3 = String.format("%d", objArr4);
                        if (this.V.getVisibility() == 0) {
                            z7 = 1;
                        } else {
                            z7 = i;
                        }
                        tnbVar34.u(M012, format3, false, 2131232181, z7);
                    }
                    TLRPC.Chat chat = this.x0;
                    if (chat.gigagroup && !de2.Y(chat)) {
                        tnb tnbVar35 = this.Y;
                        CharSequence M013 = nd6.M0(2131752395, null);
                        TLRPC.ChatFull chatFull6 = this.y0;
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(Math.max(chatFull6.banned_count, chatFull6.kicked_count));
                        CharSequence format4 = String.format("%d", objArr5);
                        tnb tnbVar36 = this.Z;
                        if (tnbVar36 != null && tnbVar36.getVisibility() == 0) {
                            z9 = 1;
                        } else {
                            z9 = i;
                        }
                        tnbVar35.u(M013, format4, false, 2131232421, z9);
                        z3 = z2;
                    } else {
                        if (this.F0) {
                            i3 = 16;
                        } else {
                            i3 = 15;
                        }
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.x0.default_banned_rights;
                        if (tL_chatBannedRights != null) {
                            int i19 = !tL_chatBannedRights.send_plain ? 1 : 0;
                            if (!tL_chatBannedRights.edit_rank) {
                                i19++;
                            }
                            i4 = hh2.o0(tL_chatBannedRights) + i19;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = this.x0.default_banned_rights;
                            if (!tL_chatBannedRights2.pin_messages) {
                                i4++;
                            }
                            if (!tL_chatBannedRights2.invite_users) {
                                i4++;
                            }
                            if (this.F0 && !tL_chatBannedRights2.manage_topics) {
                                i4++;
                            }
                            if (!tL_chatBannedRights2.change_info) {
                                i4++;
                            }
                            i5 = i3;
                        } else {
                            i4 = i3;
                            i5 = i4;
                        }
                        tnb tnbVar37 = this.Y;
                        String M014 = nd6.M0(2131752271, null);
                        Integer valueOf = Integer.valueOf(i4);
                        Integer valueOf2 = Integer.valueOf(i5);
                        Object[] objArr6 = new Object[2];
                        objArr6[i] = valueOf;
                        objArr6[1] = valueOf2;
                        tnbVar37.u(M014, String.format("%d/%d", objArr6), z2, 2131232282, true);
                        z3 = z2;
                    }
                    tnb tnbVar38 = this.V;
                    if (tnbVar38 != null) {
                        CharSequence M015 = nd6.M0(2131748357, "MemberRequests");
                        Object[] objArr7 = new Object[1];
                        objArr7[i] = Integer.valueOf(this.y0.requests_pending);
                        CharSequence format5 = String.format("%d", objArr7);
                        tnb tnbVar39 = this.Z;
                        if (tnbVar39 != null && tnbVar39.getVisibility() == 0) {
                            z8 = 1;
                        } else {
                            z8 = i;
                        }
                        tnbVar38.u(M015, format5, false, 2131232346, z8);
                    }
                }
                tnb tnbVar40 = this.X;
                String M016 = nd6.M0(2131752460, "ChannelAdministrators");
                boolean T2 = de2.T(this.x0);
                TLRPC.ChatFull chatFull7 = this.y0;
                if (T2) {
                    i6 = chatFull7.admins_count;
                } else if (chatFull7 == null) {
                    i6 = 1;
                } else {
                    int size = chatFull7.participants.participants.size();
                    int i20 = i;
                    int i21 = i20;
                    while (i20 < size) {
                        TLRPC.ChatParticipant chatParticipant = this.y0.participants.participants.get(i20);
                        if ((chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) || (chatParticipant instanceof TLRPC.TL_chatParticipantCreator)) {
                            i21++;
                        }
                        i20++;
                    }
                    i6 = i21;
                }
                Object[] objArr8 = new Object[1];
                objArr8[i] = Integer.valueOf(i6);
                tnbVar40.u(M016, String.format("%d", objArr8), false, 2131232055, true);
            } else {
                z3 = z2;
                i = 0;
                if (this.J0 && !de2.Y(this.x0)) {
                    this.U.o(2131232181, nd6.M0(2131752223, "ChannelSubscribers"), true);
                    tnb tnbVar41 = this.Y;
                    String M017 = nd6.M0(2131752395, null);
                    tnb tnbVar42 = this.Z;
                    if (tnbVar42 != null && tnbVar42.getVisibility() == 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    tnbVar41.o(2131232096, M017, z6);
                } else {
                    tnb tnbVar43 = this.U;
                    String M018 = nd6.M0(2131752317, "ChannelMembers");
                    tnb tnbVar44 = this.Z;
                    if (tnbVar44 != null && tnbVar44.getVisibility() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    tnbVar43.o(2131232181, M018, z4);
                    boolean z23 = this.x0.gigagroup;
                    tnb tnbVar45 = this.Y;
                    if (z23) {
                        String M019 = nd6.M0(2131752395, null);
                        tnb tnbVar46 = this.Z;
                        if (tnbVar46 != null && tnbVar46.getVisibility() == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        tnbVar45.o(2131232096, M019, z5);
                    } else {
                        tnbVar45.o(2131232282, nd6.M0(2131752271, null), true);
                    }
                }
                this.X.o(2131232055, nd6.M0(2131752460, "ChannelAdministrators"), true);
            }
            tnb tnbVar47 = this.P;
            if (de2.w(1, this.x0)) {
                i2 = i;
            } else {
                i2 = 8;
            }
            tnbVar47.setVisibility(i2);
            x0(z3);
            if (this.y0 != null && de2.y(3, this.x0) && (!t0 || !this.x0.creator)) {
                int i22 = this.y0.invitesCount;
                tnb tnbVar48 = this.W;
                if (i22 > 0) {
                    tnbVar48.u(nd6.M0(2131748862, "InviteLinks"), Integer.toString(this.y0.invitesCount), false, 2131232210, true);
                } else {
                    tnbVar48.u(nd6.M0(2131748862, "InviteLinks"), "1", false, 2131232210, true);
                }
            } else {
                this.W.setVisibility(8);
            }
        }
        if (this.L != null) {
            y0(null);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(boolean z) {
        bl3 bl3Var;
        sj3 sj3Var;
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int i = 0;
            while (i < fragmentStack.size()) {
                if (fragmentStack.get(i) instanceof zv1) {
                    zv1 zv1Var = (zv1) fragmentStack.get(i);
                    if (zv1Var.getArguments().getLong("chat_id") == this.w0) {
                        ((ActionBarLayout) getParentLayout()).c0(zv1Var, false);
                        zv1Var.clearViews();
                        if (((ActionBarLayout) getParentLayout()).b(i, zv1Var)) {
                            op7.e().j(zv1Var.ea);
                        }
                        if (z && !this.H0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.w0);
                            ((ActionBarLayout) getParentLayout()).b(i, new u2c(bundle));
                            i++;
                        }
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof u2c)) {
                    u2c u2cVar = (u2c) fragmentStack.get(i);
                    if (u2cVar.e() != null && u2cVar.e().id == this.w0) {
                        ((ActionBarLayout) getParentLayout()).c0(u2cVar, false);
                        i--;
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof bl3) && (bl3Var = (bl3) fragmentStack.get(i)) != null && (sj3Var = bl3Var.H3) != null && sj3Var.c()) {
                    bl3Var.H3.a();
                }
                i++;
            }
        }
    }

    @Override
    public final boolean w() {
        return false;
    }

    public final void w0() {
        if (this.l0 == null) {
            return;
        }
        if (this.D0.usernames.size() > 1) {
            ArrayList<TLRPC.TL_username> arrayList = this.D0.usernames;
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                TLRPC.TL_username tL_username = arrayList.get(i2);
                i2++;
                if (tL_username.active) {
                    i++;
                }
            }
            this.l0.u(nd6.M0(2131752953, null), nd6.a0(null, null, 2131752952, Integer.valueOf(i), Integer.valueOf(this.D0.usernames.size())), false, 2131232210, true);
            return;
        }
        this.l0.u(nd6.M0(2131752954, null), "t.me/" + this.D0.username, false, 2131232210, true);
    }

    public final void x0(boolean z) {
        String str;
        String str2;
        TLRPC.ChatFull O0 = getMessagesController().O0(this.w0);
        boolean V = de2.V(this.x0);
        TLRPC.ChatReactions chatReactions = this.L0;
        if (chatReactions != null && !(chatReactions instanceof TLRPC.TL_chatReactionsNone)) {
            if (chatReactions instanceof TLRPC.TL_chatReactionsSome) {
                TLRPC.TL_chatReactionsSome tL_chatReactionsSome = (TLRPC.TL_chatReactionsSome) chatReactions;
                int i = 0;
                for (int i2 = 0; i2 < tL_chatReactionsSome.reactions.size(); i2++) {
                    TLRPC.Reaction reaction = tL_chatReactionsSome.reactions.get(i2);
                    if (reaction instanceof TLRPC.TL_reactionEmoji) {
                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) getMediaDataController().r.get(((TLRPC.TL_reactionEmoji) reaction).emoticon);
                        if (tL_availableReaction != null) {
                            if (tL_availableReaction.inactive) {
                            }
                            i++;
                        }
                    } else {
                        if (!(reaction instanceof TLRPC.TL_reactionCustomEmoji)) {
                        }
                        i++;
                    }
                }
                if (V) {
                    if (O0 != null && O0.paid_reactions_available) {
                        i++;
                    }
                    if (i == 0) {
                        str2 = nd6.M0(2131746074, null);
                    } else {
                        str2 = String.valueOf(i);
                    }
                } else {
                    int min = Math.min(getMediaDataController().n.size(), i);
                    if (min == 0) {
                        str2 = nd6.M0(2131746074, null);
                    } else {
                        str2 = nd6.a0(null, null, 2131746079, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
                    }
                }
            } else {
                str2 = nd6.M0(2131746081, null);
            }
        } else {
            String M0 = nd6.M0(2131746074, null);
            if (O0 != null && O0.paid_reactions_available) {
                str2 = "1";
            } else {
                str = M0;
                this.P.u(nd6.M0(2131746082, null), str, z, 2131232330, true);
            }
        }
        str = str2;
        this.P.u(nd6.M0(2131746082, null), str, z, 2131232330, true);
    }

    public final void y0(Long l) {
        boolean z;
        TLRPC.Chat chat = this.x0;
        if (chat != null && this.L != null) {
            long j = 0;
            if (l != null) {
                if (l.longValue() >= 0) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = chat.broadcast_messages_allowed;
            }
            if (z) {
                TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.x0.linked_monoforum_id));
                if (l != null) {
                    j = l.longValue();
                } else if (N0 != null) {
                    j = N0.send_paid_messages_stars;
                }
                this.L.u(nd6.M0(2131746791, null), h2b.b1(false, nd6.a0(null, null, 2131746765, Long.valueOf(j)), 0.66f, null), false, 2131232222, true);
                return;
            }
            this.L.u(nd6.M0(2131746791, null), nd6.M0(2131746781, null), false, 2131232222, true);
        }
    }

    @Override
    public final void T() {
    }
}
