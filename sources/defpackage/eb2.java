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
public class eb2 extends e implements lt5, zu7 {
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
    public ska H;
    public boolean H0;
    public gtb I;
    public boolean I0;
    public gtb J;
    public boolean J0;
    public gtb K;
    public boolean K0;
    public gtb L;
    public TLRPC.ChatReactions L0;
    public eb8 M;
    public TL_stories.TL_premium_boostsStatus M0;
    public gtb N;
    public boolean N0;
    public gtb O;
    public boolean O0;
    public gtb P;
    public boolean P0;
    public wtb Q;
    public final ArrayList Q0;
    public gtb R;
    public final bb2 R0;
    public LinearLayout S;
    public ia9 S0;
    public LinearLayout T;
    public ValueAnimator T0;
    public gtb U;
    public gtb V;
    public gtb W;
    public gtb X;
    public gtb Y;
    public gtb Z;
    public aua a;
    public gtb a0;
    public de b;
    public gtb b0;
    public UndoView c;
    public cb2 c0;
    public LinearLayout d;
    public FrameLayout d0;
    public uc0 e;
    public evb e0;
    public k91 f;
    public gtb f0;
    public gtb g0;
    public AnimatorSet h;
    public zp2 h0;
    public wtb i0;
    public gtb j0;
    public wtb k0;
    public gtb l0;
    public gtb m0;
    public RadialProgressView n;
    public gtb n0;
    public gtb o0;
    public gtb p0;
    public gtb q0;
    public final zc0 r;
    public gtb r0;
    public final mt5 s;
    public wtb s0;
    public wtb t0;
    public gtb u0;
    public TLRPC.FileLocation v0;
    public xw3 w;
    public long w0;
    public u1 x;
    public TLRPC.Chat x0;
    public k6a y;
    public TLRPC.ChatFull y0;
    public TLRPC.TL_chatAdminRights z0;

    public eb2(Bundle bundle) {
        super(bundle);
        int i;
        this.Q0 = new ArrayList();
        this.R0 = new bb2(this);
        this.r = new zc0((iwb) null);
        this.w0 = bundle.getLong("chat_id", 0L);
        this.C0 = bundle.getLong("user_id", 0L);
        if (this.w0 != 0) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.w0));
            if (M0 != null && we2.V(M0)) {
                i = 1;
            } else {
                i = 2;
            }
            this.s = new mt5(i, true, true);
            return;
        }
        this.s = new mt5(0, false, false);
    }

    public static xta Z(eb2 eb2Var) {
        return eb2Var.simpleActionBar;
    }

    public static xta a0(eb2 eb2Var) {
        return eb2Var.simpleActionBar;
    }

    public static SpannableStringBuilder b0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        xi4 xi4Var = new xi4(10);
        xi4Var.a.setTypeface(bm.q1("fonts/num.otf"));
        xi4Var.f = nwb.x0(null, nwb.Ak, false);
        xi4Var.n = false;
        spannableStringBuilder.setSpan(xi4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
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
    public final void J(float f) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override
    public final void P(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        bm.f3(new jj1(this, photoSize2, inputFile, inputFile2, videoSize, photoSize, d, str));
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.m6));
        hashSet.add(Integer.valueOf(nwb.wj));
        hashSet.add(Integer.valueOf(nwb.vj));
        hashSet.add(Integer.valueOf(nwb.uj));
        hashSet.add(Integer.valueOf(nwb.U7));
        hashSet.add(Integer.valueOf(nwb.T7));
        hashSet.add(Integer.valueOf(nwb.S7));
        hashSet.add(Integer.valueOf(nwb.R7));
        hashSet.add(Integer.valueOf(nwb.Q7));
        hashSet.add(Integer.valueOf(nwb.P7));
        hashSet.add(Integer.valueOf(nwb.O7));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.B6));
        hashSet.add(Integer.valueOf(nwb.b7));
        hashSet.add(Integer.valueOf(nwb.z6));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
    }

    public final boolean c0(boolean z) {
        xw3 xw3Var;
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
            xw3 xw3Var2 = this.w;
            if ((xw3Var2 != null && !this.D0.first_name.equals(xw3Var2.getText().toString())) || ((editTextBoldCursor2 = this.F) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = kh6.M0(2131743314, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = kh6.M0(2131752957, null);
                    alertDialog$Builder.j(kh6.M0(2131754201, null), new xa2(this, (byte) 0));
                    alertDialog$Builder.g(kh6.M0(2131747246, null), new xa2(this, (byte) 1));
                    showDialog(deVar);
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
        if ((chatFull != null && we2.T(this.x0) && this.y0.hidden_prehistory != this.K0) || (((xw3Var = this.w) != null && !this.x0.title.equals(xw3Var.getText().toString())) || (((editTextBoldCursor = this.F) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.F0 != this.x0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = kh6.M0(2131743314, "UserRestrictionsApplyChanges");
                de deVar2 = alertDialog$Builder2.a;
                deVar2.S = M02;
                if (this.J0) {
                    deVar2.U = kh6.M0(2131752264, "ChannelSettingsChangedAlert");
                } else {
                    deVar2.U = kh6.M0(2131749139, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(kh6.M0(2131754201, "ApplyTheme"), new xa2(this, (byte) 2));
                alertDialog$Builder2.g(kh6.M0(2131747246, "PassportDiscard"), new xa2(this, (byte) 3));
                showDialog(deVar2);
            }
            return false;
        }
        return true;
    }

    @Override
    public final android.view.View createView(android.content.Context r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eb2.createView(android.content.Context):android.view.View");
    }

    public final void d0() {
        String str;
        if (this.f0 == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) getMessagesController().J2.f(-this.w0);
        if (arrayList != null && !arrayList.isEmpty()) {
            pa7 pa7Var = (pa7) k10.g(1, arrayList);
            if (!TextUtils.isEmpty(pa7Var.z)) {
                str = pa7Var.z.toString();
            } else if (!TextUtils.isEmpty(pa7Var.v)) {
                str = pa7Var.v.toString();
            } else {
                str = "";
            }
        } else {
            str = null;
        }
        TLRPC.ChatFull chatFull = this.y0;
        if (chatFull != null && !chatFull.has_welcome_messages && str == null) {
            str = kh6.M0(2131742383, null);
        }
        this.f0.u(kh6.M0(2131742389, null), str, false, 2131231934, true);
    }

    @Override
    public final void didReceivedNotification(int r13, int r14, java.lang.Object... r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eb2.didReceivedNotification(int, int, java.lang.Object[]):void");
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
    public final boolean e() {
        return true;
    }

    public final void f0() {
        hj1 hj1Var = new hj1(-this.x0.id);
        hj1Var.m0 = this;
        presentFragment(hj1Var);
        xi7.s1(this.currentAccount).a4.edit().putInt("boostingappearance", xi7.s1(this.currentAccount).a4.getInt("boostingappearance", 0) + 1).apply();
    }

    public final void g0(de deVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, long j, hi1 hi1Var) {
        deVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        fa6 fa6Var = new fa6(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        fa6Var.m1(hi1Var);
        fa6Var.l1(tL_premium_boostsStatus, true);
        fa6Var.n1(j);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            fa6Var.H2 = new kz1(this, M0, (byte) 25);
        }
        showDialog(fa6Var);
    }

    @Override
    public final el8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override
    public final k6a getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        cb2 cb2Var = this.c0;
        int i = nwb.i6;
        arrayList.add(new nxb(cb2Var, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.c0, 4, new Class[]{gtb.class}, new String[]{"textView"}, (Drawable[]) null, (mxb) null, nwb.u6));
        arrayList.add(new nxb(this.c0, 0, new Class[]{gtb.class}, new String[]{"imageView"}, (Drawable[]) null, (mxb) null, nwb.v6));
        arrayList.add(new nxb(this.U, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.X, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.W, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        gtb gtbVar = this.V;
        if (gtbVar != null) {
            arrayList.add(new nxb(gtbVar, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        }
        arrayList.add(new nxb(this.Y, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.Z, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.J, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.O, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.I, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.k6));
        arrayList.add(new nxb(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.l6));
        LinearLayout linearLayout = this.E;
        int i2 = nwb.d6;
        arrayList.add(new nxb(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i2));
        arrayList.add(new nxb(this.G, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i2));
        arrayList.add(new nxb(this.d0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i2));
        arrayList.add(new nxb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i2));
        arrayList.add(new nxb(this.S, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i2));
        arrayList.add(new nxb(this.e0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.e0, 4, new Class[]{evb.class}, new String[]{"textView"}, (Drawable[]) null, (mxb) null, nwb.p7));
        arrayList.add(new nxb((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.P, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        gtb gtbVar2 = this.L;
        if (gtbVar2 != null) {
            arrayList.add(new nxb(gtbVar2, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        }
        gtb gtbVar3 = this.b0;
        if (gtbVar3 != null) {
            arrayList.add(new nxb(gtbVar3, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        }
        return arrayList;
    }

    public final void h0(FrameLayout frameLayout, View view) {
        SpannableStringBuilder V2;
        if (!this.G0) {
            TLRPC.ChatFull chatFull = this.y0;
            if (chatFull != null && chatFull.linked_chat_id != 0) {
                V2 = bm.V2(kh6.M0(2131752239, "ChannelTopicsDiscussionForbidden"));
            } else {
                V2 = bm.V2(kh6.G(getMessagesController().n4.z1.f(), "ChannelTopicsForbidden", new Object[0]));
            }
            m41.b0(this).Q(2131624293, 36, V2).j();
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
        yp0 yp0Var = new yp0(this, view, (byte) 1);
        eVar.c = z;
        eVar.d = z2;
        eVar.e = z3;
        eVar.h = yp0Var;
        presentFragment((e) eVar);
    }

    public final void i0() {
        int i = this.currentAccount;
        TL_bots.BotVerifierSettings botVerifierSettings = this.E0.bot_info.verifier_settings;
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        Bundle j = bh4.j(16, "onlySelect", "dialogsType", true);
        j.putBoolean("resetDelegate", false);
        bm3 bm3Var = new bm3(j);
        bm3Var.setCurrentAccount(i);
        bm3Var.E2 = new ag(bm3Var, i, this.C0, botVerifierSettings);
        S.presentFragment(bm3Var);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(long j, long j2) {
        xi7.s1(this.currentAccount).Z2(j, j2, true, false, new ka2(this, (byte) 1));
    }

    public final void k0() {
        this.P0 = true;
        dv7 f = dv7.f(this.currentAccount);
        int i = xi7.w5;
        f.k(2, 2);
    }

    public final void l0() {
        this.v0 = null;
        long j = this.C0;
        if (j == 0) {
            xi7.s1(this.currentAccount).z(this.w0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
            tL_photos_updateProfilePhoto.bot = getMessagesController().o1(j);
            tL_photos_updateProfilePhoto.flags |= 2;
            tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
            getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new wa2(this, (byte) 2));
        }
        s0(false, true);
        uc0 uc0Var = this.e;
        Object obj = this.D0;
        if (obj == null) {
            obj = this.x0;
        }
        uc0Var.n(null, null, this.r, obj);
        this.S0.I(0);
        this.c0.e.d();
    }

    public final void m0() {
        TLRPC.TL_messages_getExportedChatInvites tL_messages_getExportedChatInvites = new TLRPC.TL_messages_getExportedChatInvites();
        tL_messages_getExportedChatInvites.peer = getMessagesController().j1(-this.w0);
        tL_messages_getExportedChatInvites.admin_id = getMessagesController().q1(getUserConfig().f());
        tL_messages_getExportedChatInvites.limit = 0;
        getConnectionsManager().sendRequest(tL_messages_getExportedChatInvites, new wa2(this, (byte) 0));
    }

    public final void n0() {
        boolean z;
        if (this.v0 != null) {
            z = true;
        } else {
            z = false;
        }
        this.s.n(z, new ya2(this, (byte) 0), new o1(this, (byte) 18), 0);
        this.S0.I(0);
        this.S0.L(43);
        this.c0.e.d();
    }

    public final void o0() {
        xw3 xw3Var;
        boolean z;
        boolean z2;
        String str;
        String str2;
        if (!this.O0 && (xw3Var = this.w) != null) {
            if (xw3Var.a.length() == 0) {
                Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                bm.C3(this.w);
                return;
            }
            boolean z3 = true;
            this.O0 = true;
            String str3 = "";
            if (this.D0 != null) {
                TL_bots.setBotInfo setbotinfo = new TL_bots.setBotInfo();
                setbotinfo.bot = getMessagesController().q1(this.D0);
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
                this.b = new de(3, null, getParentActivity());
                this.b.setOnCancelListener(new pu0(this, getConnectionsManager().sendRequest(setbotinfo, new km(this, setbotinfo, (byte) 20)), (byte) 4));
                this.b.show();
            } else if (!we2.T(this.x0) && (!this.K0 || this.F0)) {
                getMessagesController().R(getParentActivity(), this.w0, this, new xa2(this, (byte) 5), null);
            } else {
                if (this.y0 != null && we2.T(this.x0)) {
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
                    de deVar = new de(3, null, getParentActivity());
                    this.b = deVar;
                    deVar.setOnCancelListener(new lt0(this, (byte) 6));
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
                    xi7 messagesController = getMessagesController();
                    long j = this.w0;
                    String obj = this.F.getText().toString();
                    TLRPC.ChatFull chatFull3 = this.y0;
                    messagesController.getClass();
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = messagesController.j1(-j);
                    tL_messages_editChatAbout.about = obj;
                    messagesController.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new zb5(messagesController, chatFull3, obj, (byte) 20), 64);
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
                            if ((fragmentStack.get(i) instanceof kw1) && ((kw1) fragmentStack.get(i)).getArguments().getLong("chat_id") == this.w0) {
                                ((ActionBarLayout) getParentLayout()).a0(i);
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", this.w0);
                                jq5 parentLayout = getParentLayout();
                                HashSet hashSet = f8c.s1;
                                ((ActionBarLayout) parentLayout).b(i, f8c.F0(getMessagesController(), getMessagesStorage(), bundle));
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
        xw3 xw3Var = this.w;
        if (xw3Var != null && xw3Var.e) {
            if (z) {
                xw3Var.m(true);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eb2.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        mt5 mt5Var = this.s;
        if (mt5Var != null) {
            mt5Var.c();
        }
        if (this.x0 != null) {
            getNotificationCenter().n(this, dv7.V);
            getNotificationCenter().n(this, dv7.w5);
            getNotificationCenter().n(this, dv7.c5);
            getNotificationCenter().n(this, dv7.P3);
        } else {
            getNotificationCenter().n(this, dv7.G0);
            if (this.D0.bot) {
                getNotificationCenter().n(this, dv7.F3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, dv7.A1);
        getNotificationCenter().n(this, dv7.d1);
        xw3 xw3Var = this.w;
        if (xw3Var != null) {
            xw3Var.q();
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
            ((qm) obj).n(null);
        }
        xw3 xw3Var = this.w;
        if (xw3Var != null) {
            xw3Var.u();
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
        xw3 xw3Var = this.w;
        if (xw3Var != null) {
            xw3Var.v();
            this.w.getEditText().requestFocus();
        }
        t0();
        bm.Y2(getParentActivity(), this.classGuid);
        u0(true, true);
        this.s.k();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.F;
            if (editTextBoldCursor != null) {
                lxb.l(editTextBoldCursor, 30, nwb.G6, null);
            }
            uc0 uc0Var = this.e;
            if (uc0Var != null) {
                uc0Var.invalidate();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final void p0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eb2.p0():void");
    }

    public final void q0(TLRPC.ChatFull chatFull) {
        boolean z;
        qm qmVar;
        this.y0 = chatFull;
        if (chatFull != null) {
            TLRPC.Chat chat = this.x0;
            if (chat == null) {
                chat = getMessagesController().M0(Long.valueOf(this.w0));
                this.x0 = chat;
            }
            if (we2.T(chat) && !this.y0.hidden_prehistory) {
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
            if (chatFull2 != null && we2.V(chat2)) {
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
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) dy6.d0(njc.t0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (tL_availableReaction != null) {
                                qmVar = qm.l(njc.t0, qm.f(), tL_availableReaction.activate_animation);
                            }
                        } else if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                            qmVar = qm.m(njc.t0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, qm.f());
                        } else {
                            qmVar = null;
                        }
                        if (qmVar != null) {
                            arrayList2.add(qmVar);
                            qmVar.a(null);
                        }
                    }
                } else if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                    ArrayList arrayList4 = dy6.d0(njc.t0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction2 != null) {
                            qm l = qm.l(njc.t0, qm.f(), tL_availableReaction2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.a0 != null && getMessagesController().n4.N2.f && we2.V(this.x0)) {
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
        TLRPC.User X1;
        this.E0 = userFull;
        if (userFull != null) {
            if (this.D0 == null) {
                long j = this.C0;
                if (j == 0) {
                    X1 = null;
                } else {
                    X1 = getMessagesController().X1(Long.valueOf(j));
                }
                this.D0 = X1;
            }
            gtb gtbVar = this.o0;
            int i2 = 0;
            if (gtbVar != null) {
                if (this.E0 == null) {
                    z = true;
                } else {
                    z = false;
                }
                gtbVar.h(45, z, true);
                TLRPC.UserFull userFull2 = this.E0;
                if (userFull2 != null) {
                    gtb gtbVar2 = this.o0;
                    if (userFull2.starref_program == null) {
                        format = kh6.M0(2131754330, null);
                    } else {
                        format = String.format(Locale.US, "%.1f%%", Float.valueOf(starrefprogram.commission_permille / 10.0f));
                    }
                    gtbVar2.w(format, false);
                }
            }
            gtb gtbVar3 = this.u0;
            if (gtbVar3 != null) {
                TLRPC.UserFull userFull3 = this.E0;
                if (userFull3 != null && (botInfo2 = userFull3.bot_info) != null && botInfo2.verifier_settings != null) {
                    i = 0;
                } else {
                    i = 8;
                }
                gtbVar3.setVisibility(i);
            }
            wtb wtbVar = this.t0;
            if (wtbVar != null) {
                TLRPC.UserFull userFull4 = this.E0;
                if (userFull4 == null || (botInfo = userFull4.bot_info) == null || botInfo.verifier_settings == null) {
                    i2 = 8;
                }
                wtbVar.setVisibility(i2);
            }
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        mt5 mt5Var = this.s;
        if (mt5Var != null) {
            mt5Var.f = bundle.getString("path");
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
            this.h.addListener(new a8((byte) 16, this, z));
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
        mt5 mt5Var = this.s;
        if (mt5Var != null && (str = mt5Var.f) != null) {
            bundle.putString("path", str);
        }
        xw3 xw3Var = this.w;
        if (xw3Var != null) {
            String obj = xw3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    public final void t0() {
        gtb gtbVar;
        gtb gtbVar2;
        boolean z;
        vb8 vb8Var;
        int w0;
        boolean o;
        int i;
        ArrayList<Integer> arrayList;
        int i2;
        int i3;
        eb8 eb8Var = this.M;
        if (eb8Var != null) {
            TLRPC.Chat chat = this.x0;
            gtb gtbVar3 = this.O;
            if ((gtbVar3 != null && gtbVar3.getVisibility() == 0) || (((gtbVar = this.R) != null && gtbVar.getVisibility() == 0) || ((we2.n0(this.x0) && we2.N(this.x0)) || ((gtbVar2 = this.N) != null && gtbVar2.getVisibility() == 0)))) {
                z = true;
            } else {
                z = false;
            }
            Paint paint = eb8Var.n;
            int i4 = eb8Var.a;
            iwb iwbVar = eb8Var.d;
            if (chat != null) {
                eb8Var.w = z;
                ni7 ni7Var = null;
                eb8Var.r = new dtb(dy3.m(chat.title, nwb.o2.getFontMetricsInt(), false, null, 0), 13.0f, bm.o());
                vb8 vb8Var2 = eb8Var.x;
                if (vb8Var2 != null) {
                    vb8Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = chat.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i5 = vb8.j;
                    int i6 = tL_emojiStatusCollectible.center_color | (-16777216);
                    vb8Var = new vb8(i6, i6, i6, tL_emojiStatusCollectible.document_id);
                    eb8Var.x = vb8Var;
                } else {
                    if (we2.I(chat) >= 0) {
                        vb8 c = vb8.c(i4, we2.I(chat));
                        c.a = bm.M(11.0f);
                        c.d();
                        vb8Var = c;
                    } else {
                        vb8Var = null;
                    }
                    eb8Var.x = vb8Var;
                }
                if (vb8Var != null) {
                    vb8Var.e(eb8Var);
                }
                TLRPC.PeerColor peerColor = chat.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    if (iwbVar != null) {
                        o = iwbVar.b();
                    } else {
                        o = nwb.I.o();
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
                    eb8Var.r.m(i);
                    paint.setColor(nwb.r1(0.1f, i));
                    vb8 vb8Var3 = new vb8(intValue, i2, i3, tL_peerColorCollectible.gift_emoji_id);
                    vb8Var3.a = bm.M(11.0f);
                    vb8Var3.d();
                    eb8Var.y = vb8Var3;
                    vb8Var3.e(eb8Var);
                    return;
                }
                int F = we2.F(chat);
                if (F < 7) {
                    int i7 = nwb.r8[F];
                    eb8Var.s = i7;
                    w0 = nwb.w0(i7, iwbVar);
                } else {
                    oi7 oi7Var = xi7.s1(njc.t0).H3;
                    if (oi7Var != null) {
                        ni7Var = oi7Var.d(F);
                    }
                    if (ni7Var != null) {
                        eb8Var.s = -1;
                        w0 = ni7Var.f();
                    } else {
                        int i8 = nwb.r8[0];
                        eb8Var.s = i8;
                        w0 = nwb.w0(i8, iwbVar);
                    }
                }
                eb8Var.r.m(w0);
                paint.setColor(nwb.r1(0.1f, w0));
                vb8 a = vb8.a(i4, F);
                a.a = bm.M(11.0f);
                a.d();
                eb8Var.y = a;
                a.e(eb8Var);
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
        gtb gtbVar;
        TLRPC.ChatFull chatFull;
        String str2;
        int i10;
        String M0;
        gtb gtbVar2;
        gtb gtbVar3;
        boolean z13;
        gtb gtbVar4;
        gtb gtbVar5;
        boolean z14;
        String str3;
        int i11;
        String format;
        gtb gtbVar6;
        gtb gtbVar7;
        boolean z15;
        boolean z16;
        boolean z17;
        int i12;
        int i13;
        gtb gtbVar8;
        gtb gtbVar9;
        gtb gtbVar10;
        TLRPC.Chat M02;
        if (z && (M02 = getMessagesController().M0(Long.valueOf(this.w0))) != null) {
            this.x0 = M02;
        }
        boolean t0 = we2.t0(this.x0);
        wtb wtbVar = this.Q;
        if (wtbVar != null) {
            if (this.J == null && (((gtbVar8 = this.K) == null || gtbVar8.getVisibility() != 0) && (((gtbVar9 = this.O) == null || gtbVar9.getVisibility() != 0) && ((gtbVar10 = this.I) == null || gtbVar10.getVisibility() != 0)))) {
                i13 = 8;
            } else {
                i13 = 0;
            }
            wtbVar.setVisibility(i13);
        }
        gtb gtbVar11 = this.Z;
        if (gtbVar11 != null) {
            if (we2.T(this.x0)) {
                i12 = 0;
            } else {
                i12 = 8;
            }
            gtbVar11.setVisibility(i12);
        }
        gtb gtbVar12 = this.K;
        if (gtbVar12 != null) {
            TLRPC.ChatFull chatFull2 = this.y0;
            if (chatFull2 != null && (this.J0 || chatFull2.linked_chat_id != 0)) {
                gtbVar12.setVisibility(0);
                if (this.y0.linked_chat_id == 0) {
                    this.K.u(kh6.M0(2131751347, "Discussion"), kh6.M0(2131751339, "DiscussionInfoShort"), false, 2131232122, true);
                } else {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(this.y0.linked_chat_id));
                    if (M03 == null) {
                        this.K.setVisibility(8);
                    } else if (this.J0) {
                        String K = we2.K(M03, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        gtb gtbVar13 = this.K;
                        if (isEmpty) {
                            gtbVar13.u(kh6.M0(2131751347, "Discussion"), M03.title, false, 2131232122, true);
                        } else {
                            gtbVar13.u(kh6.M0(2131751347, "Discussion"), k10.i("@", K), false, 2131232122, true);
                        }
                    } else {
                        String K2 = we2.K(M03, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        gtb gtbVar14 = this.K;
                        if (isEmpty2) {
                            String M04 = kh6.M0(2131748618, "LinkedChannel");
                            String str4 = M03.title;
                            gtb gtbVar15 = this.R;
                            if (gtbVar15 != null && gtbVar15.getVisibility() == 0) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            gtbVar14.u(M04, str4, false, 2131232098, z17);
                        } else {
                            String M05 = kh6.M0(2131748618, "LinkedChannel");
                            String i14 = k10.i("@", K2);
                            gtb gtbVar16 = this.R;
                            if (gtbVar16 != null && gtbVar16.getVisibility() == 0) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            gtbVar14.u(M05, i14, false, 2131232098, z16);
                        }
                    }
                }
            } else {
                gtbVar12.setVisibility(8);
            }
        }
        gtb gtbVar17 = this.I;
        if (gtbVar17 != null) {
            TLRPC.ChatFull chatFull3 = this.y0;
            if (chatFull3 != null && chatFull3.can_set_location) {
                gtbVar17.setVisibility(0);
                TLRPC.ChannelLocation channelLocation = this.y0.location;
                boolean z18 = channelLocation instanceof TLRPC.TL_channelLocation;
                gtb gtbVar18 = this.I;
                if (z18) {
                    gtbVar18.q(kh6.M0(2131753946, "AttachLocation"), ((TLRPC.TL_channelLocation) channelLocation).address, z2, true);
                } else {
                    gtbVar18.q(kh6.M0(2131753946, "AttachLocation"), "Unknown address", z2, true);
                }
            } else {
                gtbVar17.setVisibility(8);
            }
        }
        if (this.J != null) {
            TLRPC.ChatFull chatFull4 = this.y0;
            if (chatFull4 != null && (chatFull4.location instanceof TLRPC.TL_channelLocation)) {
                if (!t0) {
                    format = kh6.M0(2131743517, "TypeLocationGroupEdit");
                } else {
                    format = String.format(k10.k(new StringBuilder("https://"), getMessagesController().P2, "/%s"), we2.K(this.x0, false));
                }
                String str5 = format;
                gtb gtbVar19 = this.J;
                String M06 = kh6.M0(2131743518, "TypeLocationGroup");
                gtb gtbVar20 = this.O;
                if ((gtbVar20 != null && gtbVar20.getVisibility() == 0) || (((gtbVar6 = this.K) != null && gtbVar6.getVisibility() == 0) || ((gtbVar7 = this.R) != null && gtbVar7.getVisibility() == 0))) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                gtbVar19.u(M06, str5, false, 2131232098, z15);
            } else {
                boolean z19 = this.x0.noforwards;
                if (this.J0) {
                    if (!t0) {
                        if (z19) {
                            str3 = "TypePrivateRestrictedForwards";
                            i11 = 2131743509;
                        } else {
                            str3 = "TypePrivate";
                            i11 = 2131743512;
                        }
                    } else {
                        str3 = "TypePublic";
                        i11 = 2131743508;
                    }
                    M0 = kh6.M0(i11, str3);
                } else {
                    if (!t0) {
                        if (z19) {
                            str2 = "TypePrivateGroupRestrictedForwards";
                            i10 = 2131743510;
                        } else {
                            str2 = "TypePrivateGroup";
                            i10 = 2131743511;
                        }
                    } else {
                        str2 = "TypePublicGroup";
                        i10 = 2131743507;
                    }
                    M0 = kh6.M0(i10, str2);
                }
                String str6 = M0;
                boolean z20 = this.J0;
                gtb gtbVar21 = this.J;
                if (z20) {
                    String M07 = kh6.M0(2131752235, "ChannelType");
                    gtb gtbVar22 = this.O;
                    if ((gtbVar22 != null && gtbVar22.getVisibility() == 0) || (((gtbVar4 = this.K) != null && gtbVar4.getVisibility() == 0) || ((gtbVar5 = this.R) != null && gtbVar5.getVisibility() == 0))) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    gtbVar21.u(M07, str6, false, 2131232098, z14);
                } else {
                    String M08 = kh6.M0(2131749130, "GroupType");
                    gtb gtbVar23 = this.O;
                    if ((gtbVar23 != null && gtbVar23.getVisibility() == 0) || (((gtbVar2 = this.K) != null && gtbVar2.getVisibility() == 0) || ((gtbVar3 = this.R) != null && gtbVar3.getVisibility() == 0))) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    gtbVar21.u(M08, str6, false, 2131232185, z13);
                }
            }
        }
        if (this.O != null) {
            if (this.K0 && !this.F0) {
                str = "ChatHistoryHidden";
                i8 = 2131752190;
            } else {
                str = "ChatHistoryVisible";
                i8 = 2131752186;
            }
            String M09 = kh6.M0(i8, str);
            gtb gtbVar24 = this.O;
            String M010 = kh6.M0(2131752187, "ChatHistoryShort");
            if (this.R != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            gtbVar24.u(M010, M09, z2, 2131232122, z11);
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
                        this.O.setTranslationY((-gtbVar.getHeight()) / 2.0f);
                    }
                    this.O.setVisibility(0);
                    for (int i17 = 0; i17 < arrayList.size(); i17++) {
                        ((View) arrayList.get(i17)).setTranslationY((1.0f - this.O.getAlpha()) * (-this.O.getHeight()));
                    }
                    gtb gtbVar25 = this.O;
                    if (z2) {
                        float alpha = gtbVar25.getAlpha();
                        if (z12) {
                            f3 = 1.0f;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f3);
                        this.T0 = ofFloat;
                        ofFloat.addUpdateListener(new fl(this, arrayList, (byte) 9));
                        this.T0.addListener(new nx(this, z12, arrayList, (byte) 2));
                        this.T0.setDuration(320L);
                        this.T0.setInterpolator(t63.h);
                        this.T0.start();
                    } else {
                        if (z12) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        gtbVar25.setAlpha(f);
                        gtb gtbVar26 = this.O;
                        float f5 = (-gtbVar26.getHeight()) / 2.0f;
                        if (z12) {
                            f2 = 0.0f;
                        } else {
                            f2 = 1.0f;
                        }
                        gtbVar26.setTranslationY(f5 * f2);
                        gtb gtbVar27 = this.O;
                        if (!z12) {
                            f4 = 0.0f;
                        }
                        gtbVar27.setScaleY((f4 * 0.8f) + 0.2f);
                        gtb gtbVar28 = this.O;
                        if (z12) {
                            i9 = 0;
                        } else {
                            i9 = 8;
                        }
                        gtbVar28.setVisibility(i9);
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
                gtb gtbVar29 = this.V;
                if (gtbVar29 != null) {
                    if (gtbVar29.getParent() == null) {
                        i = 0;
                        this.S.addView(this.V, this.S.indexOfChild(this.U) + 1, k1f.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    gtb gtbVar30 = this.V;
                    if (this.y0.requests_pending > 0) {
                        i7 = i;
                    } else {
                        i7 = 8;
                    }
                    gtbVar30.setVisibility(i7);
                } else {
                    i = 0;
                }
                if (this.J0 && !we2.Y(this.x0)) {
                    gtb gtbVar31 = this.U;
                    String M011 = kh6.M0(2131752248, "ChannelSubscribers");
                    Object[] objArr = new Object[1];
                    objArr[i] = Integer.valueOf(this.y0.participants_count);
                    gtbVar31.u(M011, String.format("%d", objArr), false, 2131232185, true);
                    gtb gtbVar32 = this.Y;
                    CharSequence M012 = kh6.M0(2131752420, null);
                    TLRPC.ChatFull chatFull5 = this.y0;
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = Integer.valueOf(Math.max(chatFull5.banned_count, chatFull5.kicked_count));
                    CharSequence format2 = String.format("%d", objArr2);
                    gtb gtbVar33 = this.Z;
                    if (gtbVar33 != null && gtbVar33.getVisibility() == 0) {
                        z10 = 1;
                    } else {
                        z10 = i;
                    }
                    gtbVar32.u(M012, format2, false, 2131232425, z10);
                    z3 = z2;
                } else {
                    boolean T = we2.T(this.x0);
                    gtb gtbVar34 = this.U;
                    if (T) {
                        CharSequence M013 = kh6.M0(2131752342, "ChannelMembers");
                        Object[] objArr3 = new Object[1];
                        objArr3[i] = Integer.valueOf(this.y0.participants_count);
                        gtbVar34.u(M013, String.format("%d", objArr3), false, 2131232185, true);
                    } else {
                        CharSequence M014 = kh6.M0(2131752342, "ChannelMembers");
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(this.y0.participants.participants.size());
                        CharSequence format3 = String.format("%d", objArr4);
                        if (this.V.getVisibility() == 0) {
                            z7 = 1;
                        } else {
                            z7 = i;
                        }
                        gtbVar34.u(M014, format3, false, 2131232185, z7);
                    }
                    TLRPC.Chat chat = this.x0;
                    if (chat.gigagroup && !we2.Y(chat)) {
                        gtb gtbVar35 = this.Y;
                        CharSequence M015 = kh6.M0(2131752420, null);
                        TLRPC.ChatFull chatFull6 = this.y0;
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(Math.max(chatFull6.banned_count, chatFull6.kicked_count));
                        CharSequence format4 = String.format("%d", objArr5);
                        gtb gtbVar36 = this.Z;
                        if (gtbVar36 != null && gtbVar36.getVisibility() == 0) {
                            z9 = 1;
                        } else {
                            z9 = i;
                        }
                        gtbVar35.u(M015, format4, false, 2131232425, z9);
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
                            i4 = ai2.o0(tL_chatBannedRights) + i19;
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
                        gtb gtbVar37 = this.Y;
                        String M016 = kh6.M0(2131752296, null);
                        Integer valueOf = Integer.valueOf(i4);
                        Integer valueOf2 = Integer.valueOf(i5);
                        Object[] objArr6 = new Object[2];
                        objArr6[i] = valueOf;
                        objArr6[1] = valueOf2;
                        gtbVar37.u(M016, String.format("%d/%d", objArr6), z2, 2131232286, true);
                        z3 = z2;
                    }
                    gtb gtbVar38 = this.V;
                    if (gtbVar38 != null) {
                        CharSequence M017 = kh6.M0(2131748370, "MemberRequests");
                        Object[] objArr7 = new Object[1];
                        objArr7[i] = Integer.valueOf(this.y0.requests_pending);
                        CharSequence format5 = String.format("%d", objArr7);
                        gtb gtbVar39 = this.Z;
                        if (gtbVar39 != null && gtbVar39.getVisibility() == 0) {
                            z8 = 1;
                        } else {
                            z8 = i;
                        }
                        gtbVar38.u(M017, format5, false, 2131232350, z8);
                    }
                }
                gtb gtbVar40 = this.X;
                String M018 = kh6.M0(2131752485, "ChannelAdministrators");
                boolean T2 = we2.T(this.x0);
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
                gtbVar40.u(M018, String.format("%d", objArr8), false, 2131232059, true);
            } else {
                z3 = z2;
                i = 0;
                if (this.J0 && !we2.Y(this.x0)) {
                    this.U.o(2131232185, kh6.M0(2131752248, "ChannelSubscribers"), true);
                    gtb gtbVar41 = this.Y;
                    String M019 = kh6.M0(2131752420, null);
                    gtb gtbVar42 = this.Z;
                    if (gtbVar42 != null && gtbVar42.getVisibility() == 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    gtbVar41.o(2131232100, M019, z6);
                } else {
                    gtb gtbVar43 = this.U;
                    String M020 = kh6.M0(2131752342, "ChannelMembers");
                    gtb gtbVar44 = this.Z;
                    if (gtbVar44 != null && gtbVar44.getVisibility() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    gtbVar43.o(2131232185, M020, z4);
                    boolean z23 = this.x0.gigagroup;
                    gtb gtbVar45 = this.Y;
                    if (z23) {
                        String M021 = kh6.M0(2131752420, null);
                        gtb gtbVar46 = this.Z;
                        if (gtbVar46 != null && gtbVar46.getVisibility() == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        gtbVar45.o(2131232100, M021, z5);
                    } else {
                        gtbVar45.o(2131232286, kh6.M0(2131752296, null), true);
                    }
                }
                this.X.o(2131232059, kh6.M0(2131752485, "ChannelAdministrators"), true);
            }
            gtb gtbVar47 = this.P;
            if (we2.w(1, this.x0)) {
                i2 = i;
            } else {
                i2 = 8;
            }
            gtbVar47.setVisibility(i2);
            x0(z3);
            if (this.y0 != null && we2.y(3, this.x0) && (!t0 || !this.x0.creator)) {
                int i22 = this.y0.invitesCount;
                gtb gtbVar48 = this.W;
                if (i22 > 0) {
                    gtbVar48.u(kh6.M0(2131748878, "InviteLinks"), Integer.toString(this.y0.invitesCount), false, 2131232214, true);
                } else {
                    gtbVar48.u(kh6.M0(2131748878, "InviteLinks"), "1", false, 2131232214, true);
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
        bm3 bm3Var;
        tk3 tk3Var;
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int i = 0;
            while (i < fragmentStack.size()) {
                if (fragmentStack.get(i) instanceof kw1) {
                    kw1 kw1Var = (kw1) fragmentStack.get(i);
                    if (kw1Var.getArguments().getLong("chat_id") == this.w0) {
                        ((ActionBarLayout) getParentLayout()).c0(kw1Var, false);
                        kw1Var.clearViews();
                        if (((ActionBarLayout) getParentLayout()).b(i, kw1Var)) {
                            dv7.e().j(kw1Var.fa);
                        }
                        if (z && !this.H0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.w0);
                            ((ActionBarLayout) getParentLayout()).b(i, new f8c(bundle));
                            i++;
                        }
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof f8c)) {
                    f8c f8cVar = (f8c) fragmentStack.get(i);
                    if (f8cVar.f() != null && f8cVar.f().id == this.w0) {
                        ((ActionBarLayout) getParentLayout()).c0(f8cVar, false);
                        i--;
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof bm3) && (bm3Var = (bm3) fragmentStack.get(i)) != null && (tk3Var = bm3Var.H3) != null && tk3Var.c()) {
                    bm3Var.H3.a();
                }
                i++;
            }
        }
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
            this.l0.u(kh6.M0(2131752978, null), kh6.a0(null, null, 2131752977, Integer.valueOf(i), Integer.valueOf(this.D0.usernames.size())), false, 2131232214, true);
            return;
        }
        this.l0.u(kh6.M0(2131752979, null), "t.me/" + this.D0.username, false, 2131232214, true);
    }

    public final void x0(boolean z) {
        String str;
        String str2;
        TLRPC.ChatFull N0 = getMessagesController().N0(this.w0);
        boolean V = we2.V(this.x0);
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
                    if (N0 != null && N0.paid_reactions_available) {
                        i++;
                    }
                    if (i == 0) {
                        str2 = kh6.M0(2131746045, null);
                    } else {
                        str2 = String.valueOf(i);
                    }
                } else {
                    int min = Math.min(getMediaDataController().n.size(), i);
                    if (min == 0) {
                        str2 = kh6.M0(2131746045, null);
                    } else {
                        str2 = kh6.a0(null, null, 2131746050, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
                    }
                }
            } else {
                str2 = kh6.M0(2131746052, null);
            }
        } else {
            String M0 = kh6.M0(2131746045, null);
            if (N0 != null && N0.paid_reactions_available) {
                str2 = "1";
            } else {
                str = M0;
                this.P.u(kh6.M0(2131746053, null), str, z, 2131232334, true);
            }
        }
        str = str2;
        this.P.u(kh6.M0(2131746053, null), str, z, 2131232334, true);
    }

    @Override
    public final boolean y() {
        return false;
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
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.x0.linked_monoforum_id));
                if (l != null) {
                    j = l.longValue();
                } else if (M0 != null) {
                    j = M0.send_paid_messages_stars;
                }
                this.L.u(kh6.M0(2131746762, null), y7b.b1(false, kh6.a0(null, null, 2131746736, Long.valueOf(j)), 0.66f, null), false, 2131232226, true);
                return;
            }
            this.L.u(kh6.M0(2131746762, null), kh6.M0(2131746752, null), false, 2131232226, true);
        }
    }

    @Override
    public final void U() {
    }
}
