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
public class fb2 extends e implements iu5, ov7 {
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
    public ama H;
    public boolean H0;
    public yub I;
    public boolean I0;
    public yub J;
    public boolean J0;
    public yub K;
    public boolean K0;
    public yub L;
    public TLRPC.ChatReactions L0;
    public bc8 M;
    public TL_stories.TL_premium_boostsStatus M0;
    public yub N;
    public boolean N0;
    public yub O;
    public boolean O0;
    public yub P;
    public boolean P0;
    public ovb Q;
    public final ArrayList Q0;
    public yub R;
    public final bb2 R0;
    public LinearLayout S;
    public eb9 S0;
    public LinearLayout T;
    public ValueAnimator T0;
    public yub U;
    public yub V;
    public yub W;
    public yub X;
    public yub Y;
    public yub Z;
    public fva a;
    public yub a0;
    public de b;
    public yub b0;
    public UndoView c;
    public cb2 c0;
    public LinearLayout d;
    public FrameLayout d0;
    public vc0 e;
    public wwb e0;
    public n91 f;
    public yub f0;
    public yub g0;
    public AnimatorSet h;
    public kq2 h0;
    public ovb i0;
    public yub j0;
    public ovb k0;
    public yub l0;
    public yub m0;
    public RadialProgressView n;
    public yub n0;
    public yub o0;
    public yub p0;
    public yub q0;
    public final ad0 r;
    public yub r0;
    public final ju5 s;
    public ovb s0;
    public ovb t0;
    public yub u0;
    public TLRPC.FileLocation v0;
    public mx3 w;
    public long w0;
    public u1 x;
    public TLRPC.Chat x0;
    public k7a y;
    public TLRPC.ChatFull y0;
    public TLRPC.TL_chatAdminRights z0;

    public fb2(Bundle bundle) {
        super(bundle);
        int i;
        this.Q0 = new ArrayList();
        this.R0 = new bb2(this);
        this.r = new ad0((ayb) null);
        this.w0 = bundle.getLong("chat_id", 0L);
        this.C0 = bundle.getLong("user_id", 0L);
        if (this.w0 != 0) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.w0));
            if (M0 != null && bf2.V(M0)) {
                i = 1;
            } else {
                i = 2;
            }
            this.s = new ju5(i, true, true);
            return;
        }
        this.s = new ju5(0, false, false);
    }

    public static cva a0(fb2 fb2Var) {
        return fb2Var.simpleActionBar;
    }

    public static cva b0(fb2 fb2Var) {
        return fb2Var.simpleActionBar;
    }

    public static SpannableStringBuilder c0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        lj4 lj4Var = new lj4(10);
        lj4Var.a.setTypeface(bm.q1("fonts/num.otf"));
        lj4Var.f = eyb.v0(null, eyb.uk, false);
        lj4Var.n = false;
        spannableStringBuilder.setSpan(lj4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public static String f0(TLRPC.User user) {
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
        bm.f3(new nj1(this, photoSize2, inputFile, inputFile2, videoSize, photoSize, d, str));
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eyb.g6));
        hashSet.add(Integer.valueOf(eyb.qj));
        hashSet.add(Integer.valueOf(eyb.pj));
        hashSet.add(Integer.valueOf(eyb.oj));
        hashSet.add(Integer.valueOf(eyb.O7));
        hashSet.add(Integer.valueOf(eyb.N7));
        hashSet.add(Integer.valueOf(eyb.M7));
        hashSet.add(Integer.valueOf(eyb.L7));
        hashSet.add(Integer.valueOf(eyb.K7));
        hashSet.add(Integer.valueOf(eyb.J7));
        hashSet.add(Integer.valueOf(eyb.I7));
        hashSet.add(Integer.valueOf(eyb.D7));
        hashSet.add(Integer.valueOf(eyb.v6));
        hashSet.add(Integer.valueOf(eyb.V6));
        hashSet.add(Integer.valueOf(eyb.t6));
        hashSet.add(Integer.valueOf(eyb.n8));
        hashSet.add(Integer.valueOf(eyb.u8));
        hashSet.add(Integer.valueOf(eyb.p8));
    }

    @Override
    public final android.view.View createView(android.content.Context r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fb2.createView(android.content.Context):android.view.View");
    }

    public final boolean d0(boolean z) {
        mx3 mx3Var;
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
            mx3 mx3Var2 = this.w;
            if ((mx3Var2 != null && !this.D0.first_name.equals(mx3Var2.getText().toString())) || ((editTextBoldCursor2 = this.F) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = ii6.M0(2131743284, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = ii6.M0(2131752958, null);
                    alertDialog$Builder.j(ii6.M0(2131754201, null), new ya2(this, (byte) 0));
                    alertDialog$Builder.g(ii6.M0(2131747222, null), new ya2(this, (byte) 1));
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
        if ((chatFull != null && bf2.T(this.x0) && this.y0.hidden_prehistory != this.K0) || (((mx3Var = this.w) != null && !this.x0.title.equals(mx3Var.getText().toString())) || (((editTextBoldCursor = this.F) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.F0 != this.x0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = ii6.M0(2131743284, "UserRestrictionsApplyChanges");
                de deVar2 = alertDialog$Builder2.a;
                deVar2.S = M02;
                if (this.J0) {
                    deVar2.U = ii6.M0(2131752265, "ChannelSettingsChangedAlert");
                } else {
                    deVar2.U = ii6.M0(2131749122, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(ii6.M0(2131754201, "ApplyTheme"), new ya2(this, (byte) 2));
                alertDialog$Builder2.g(ii6.M0(2131747222, "PassportDiscard"), new ya2(this, (byte) 3));
                showDialog(deVar2);
            }
            return false;
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int r13, int r14, java.lang.Object... r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fb2.didReceivedNotification(int, int, java.lang.Object[]):void");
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

    public final void e0() {
        String str;
        if (this.f0 == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) getMessagesController().J2.f(-this.w0);
        if (arrayList != null && !arrayList.isEmpty()) {
            bb7 bb7Var = (bb7) o40.h(1, arrayList);
            if (!TextUtils.isEmpty(bb7Var.z)) {
                str = bb7Var.z.toString();
            } else if (!TextUtils.isEmpty(bb7Var.v)) {
                str = bb7Var.v.toString();
            } else {
                str = "";
            }
        } else {
            str = null;
        }
        TLRPC.ChatFull chatFull = this.y0;
        if (chatFull != null && !chatFull.has_welcome_messages && str == null) {
            str = ii6.M0(2131742349, null);
        }
        this.f0.u(ii6.M0(2131742355, null), str, false, 2131231934, true);
    }

    public final void g0() {
        ij1 ij1Var = new ij1(-this.x0.id);
        ij1Var.m0 = this;
        presentFragment(ij1Var);
        mj7.s1(this.currentAccount).a4.edit().putInt("boostingappearance", mj7.s1(this.currentAccount).a4.getInt("boostingappearance", 0) + 1).apply();
    }

    @Override
    public final zl8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override
    public final k7a getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        cb2 cb2Var = this.c0;
        int i = eyb.c6;
        arrayList.add(new izb(cb2Var, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i));
        arrayList.add(new izb(this.c0, 4, new Class[]{yub.class}, new String[]{"textView"}, (Drawable[]) null, (hzb) null, eyb.o6));
        arrayList.add(new izb(this.c0, 0, new Class[]{yub.class}, new String[]{"imageView"}, (Drawable[]) null, (hzb) null, eyb.p6));
        arrayList.add(new izb(this.U, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i));
        arrayList.add(new izb(this.X, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i));
        arrayList.add(new izb(this.W, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i));
        yub yubVar = this.V;
        if (yubVar != null) {
            arrayList.add(new izb(yubVar, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i));
        }
        arrayList.add(new izb(this.Y, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i));
        arrayList.add(new izb(this.Z, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i));
        arrayList.add(new izb(this.J, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i));
        arrayList.add(new izb(this.O, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i));
        arrayList.add(new izb(this.I, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i));
        arrayList.add(new izb(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.e6));
        arrayList.add(new izb(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.f6));
        LinearLayout linearLayout = this.E;
        int i2 = eyb.X5;
        arrayList.add(new izb(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i2));
        arrayList.add(new izb(this.G, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i2));
        arrayList.add(new izb(this.d0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i2));
        arrayList.add(new izb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i2));
        arrayList.add(new izb(this.S, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i2));
        arrayList.add(new izb(this.e0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i));
        arrayList.add(new izb(this.e0, 4, new Class[]{wwb.class}, new String[]{"textView"}, (Drawable[]) null, (hzb) null, eyb.j7));
        arrayList.add(new izb((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i));
        arrayList.add(new izb(this.P, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i));
        yub yubVar2 = this.L;
        if (yubVar2 != null) {
            arrayList.add(new izb(yubVar2, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i));
        }
        yub yubVar3 = this.b0;
        if (yubVar3 != null) {
            arrayList.add(new izb(yubVar3, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i));
        }
        return arrayList;
    }

    public final void h0(de deVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, long j, ii1 ii1Var) {
        deVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        cb6 cb6Var = new cb6(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        cb6Var.m1(ii1Var);
        cb6Var.l1(tL_premium_boostsStatus, true);
        cb6Var.n1(j);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            cb6Var.H2 = new kz1(this, M0, (byte) 23);
        }
        showDialog(cb6Var);
    }

    public final void i0(FrameLayout frameLayout, View view) {
        SpannableStringBuilder V2;
        if (!this.G0) {
            TLRPC.ChatFull chatFull = this.y0;
            if (chatFull != null && chatFull.linked_chat_id != 0) {
                V2 = bm.V2(ii6.M0(2131752240, "ChannelTopicsDiscussionForbidden"));
            } else {
                V2 = bm.V2(ii6.G(getMessagesController().n4.x1.f(), "ChannelTopicsForbidden", new Object[0]));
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
        zp0 zp0Var = new zp0(this, view, (byte) 1);
        eVar.c = z;
        eVar.d = z2;
        eVar.e = z3;
        eVar.h = zp0Var;
        presentFragment((e) eVar);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        int i = this.currentAccount;
        TL_bots.BotVerifierSettings botVerifierSettings = this.E0.bot_info.verifier_settings;
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        Bundle j = jo4.j(16, "onlySelect", "dialogsType", true);
        j.putBoolean("resetDelegate", false);
        om3 om3Var = new om3(j);
        om3Var.setCurrentAccount(i);
        om3Var.E2 = new ag(om3Var, i, this.C0, botVerifierSettings);
        S.presentFragment(om3Var);
    }

    public final void k0(long j, long j2) {
        mj7.s1(this.currentAccount).Z2(j, j2, true, false, new la2(this, (byte) 1));
    }

    public final void l0() {
        this.P0 = true;
        sv7 f = sv7.f(this.currentAccount);
        int i = mj7.w5;
        f.k(2, 2);
    }

    public final void m0() {
        this.v0 = null;
        long j = this.C0;
        if (j == 0) {
            mj7.s1(this.currentAccount).z(this.w0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
            tL_photos_updateProfilePhoto.bot = getMessagesController().o1(j);
            tL_photos_updateProfilePhoto.flags |= 2;
            tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
            getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new xa2(this, (byte) 2));
        }
        t0(false, true);
        vc0 vc0Var = this.e;
        Object obj = this.D0;
        if (obj == null) {
            obj = this.x0;
        }
        vc0Var.n(null, null, this.r, obj);
        this.S0.I(0);
        this.c0.e.d();
    }

    public final void n0() {
        TLRPC.TL_messages_getExportedChatInvites tL_messages_getExportedChatInvites = new TLRPC.TL_messages_getExportedChatInvites();
        tL_messages_getExportedChatInvites.peer = getMessagesController().j1(-this.w0);
        tL_messages_getExportedChatInvites.admin_id = getMessagesController().q1(getUserConfig().f());
        tL_messages_getExportedChatInvites.limit = 0;
        getConnectionsManager().sendRequest(tL_messages_getExportedChatInvites, new xa2(this, (byte) 0));
    }

    public final void o0() {
        boolean z;
        if (this.v0 != null) {
            z = true;
        } else {
            z = false;
        }
        this.s.n(z, new za2(this, (byte) 0), new o1(this, (byte) 18), 0);
        this.S0.I(0);
        this.S0.L(43);
        this.c0.e.d();
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.s.h(i, i2, intent);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        mx3 mx3Var = this.w;
        if (mx3Var != null && mx3Var.e) {
            if (z) {
                mx3Var.m(true);
                return false;
            }
            return false;
        }
        return d0(z);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fb2.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ju5 ju5Var = this.s;
        if (ju5Var != null) {
            ju5Var.c();
        }
        if (this.x0 != null) {
            getNotificationCenter().n(this, sv7.V);
            getNotificationCenter().n(this, sv7.w5);
            getNotificationCenter().n(this, sv7.c5);
            getNotificationCenter().n(this, sv7.P3);
        } else {
            getNotificationCenter().n(this, sv7.G0);
            if (this.D0.bot) {
                getNotificationCenter().n(this, sv7.F3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, sv7.A1);
        getNotificationCenter().n(this, sv7.d1);
        mx3 mx3Var = this.w;
        if (mx3Var != null) {
            mx3Var.q();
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
        mx3 mx3Var = this.w;
        if (mx3Var != null) {
            mx3Var.u();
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
        mx3 mx3Var = this.w;
        if (mx3Var != null) {
            mx3Var.v();
            this.w.getEditText().requestFocus();
        }
        u0();
        bm.Y2(getParentActivity(), this.classGuid);
        v0(true, true);
        this.s.k();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.F;
            if (editTextBoldCursor != null) {
                gzb.l(editTextBoldCursor, 30, eyb.A6, null);
            }
            vc0 vc0Var = this.e;
            if (vc0Var != null) {
                vc0Var.invalidate();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void p0() {
        mx3 mx3Var;
        boolean z;
        boolean z2;
        String str;
        String str2;
        if (!this.O0 && (mx3Var = this.w) != null) {
            if (mx3Var.a.length() == 0) {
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
            } else if (!bf2.T(this.x0) && (!this.K0 || this.F0)) {
                getMessagesController().R(getParentActivity(), this.w0, this, new ya2(this, (byte) 5), null);
            } else {
                if (this.y0 != null && bf2.T(this.x0)) {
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
                    mj7 messagesController = getMessagesController();
                    long j = this.w0;
                    String obj = this.F.getText().toString();
                    TLRPC.ChatFull chatFull3 = this.y0;
                    messagesController.getClass();
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = messagesController.j1(-j);
                    tL_messages_editChatAbout.about = obj;
                    messagesController.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new xc5(messagesController, chatFull3, obj, (byte) 20), 64);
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
                            if ((fragmentStack.get(i) instanceof gw1) && ((gw1) fragmentStack.get(i)).getArguments().getLong("chat_id") == this.w0) {
                                ((ActionBarLayout) getParentLayout()).Z(i);
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", this.w0);
                                gr5 parentLayout = getParentLayout();
                                HashSet hashSet = bac.s1;
                                ((ActionBarLayout) parentLayout).b(i, bac.G0(getMessagesController(), getMessagesStorage(), bundle));
                            }
                        }
                    }
                    if (z || z2) {
                        w0(z);
                    }
                }
                finishFragment();
            }
        }
    }

    public final void q0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fb2.q0():void");
    }

    public final void r0(TLRPC.ChatFull chatFull) {
        boolean z;
        qm qmVar;
        this.y0 = chatFull;
        if (chatFull != null) {
            TLRPC.Chat chat = this.x0;
            if (chat == null) {
                chat = getMessagesController().M0(Long.valueOf(this.w0));
                this.x0 = chat;
            }
            if (bf2.T(chat) && !this.y0.hidden_prehistory) {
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
            if (chatFull2 != null && bf2.V(chat2)) {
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
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) qy6.d0(glc.t0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (tL_availableReaction != null) {
                                qmVar = qm.l(glc.t0, qm.f(), tL_availableReaction.activate_animation);
                            }
                        } else if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                            qmVar = qm.m(glc.t0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, qm.f());
                        } else {
                            qmVar = null;
                        }
                        if (qmVar != null) {
                            arrayList2.add(qmVar);
                            qmVar.a(null);
                        }
                    }
                } else if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                    ArrayList arrayList4 = qy6.d0(glc.t0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction2 != null) {
                            qm l = qm.l(glc.t0, qm.f(), tL_availableReaction2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.a0 != null && getMessagesController().n4.L2.f && bf2.V(this.x0)) {
                this.a0.setVisibility(0);
            }
        }
        e0();
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        ju5 ju5Var = this.s;
        if (ju5Var != null) {
            ju5Var.f = bundle.getString("path");
        }
    }

    public final void s0(TLRPC.UserFull userFull) {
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
            yub yubVar = this.o0;
            int i2 = 0;
            if (yubVar != null) {
                if (this.E0 == null) {
                    z = true;
                } else {
                    z = false;
                }
                yubVar.h(45, z, true);
                TLRPC.UserFull userFull2 = this.E0;
                if (userFull2 != null) {
                    yub yubVar2 = this.o0;
                    if (userFull2.starref_program == null) {
                        format = ii6.M0(2131754330, null);
                    } else {
                        format = String.format(Locale.US, "%.1f%%", Float.valueOf(starrefprogram.commission_permille / 10.0f));
                    }
                    yubVar2.w(format, false);
                }
            }
            yub yubVar3 = this.u0;
            if (yubVar3 != null) {
                TLRPC.UserFull userFull3 = this.E0;
                if (userFull3 != null && (botInfo2 = userFull3.bot_info) != null && botInfo2.verifier_settings != null) {
                    i = 0;
                } else {
                    i = 8;
                }
                yubVar3.setVisibility(i);
            }
            ovb ovbVar = this.t0;
            if (ovbVar != null) {
                TLRPC.UserFull userFull4 = this.E0;
                if (userFull4 == null || (botInfo = userFull4.bot_info) == null || botInfo.verifier_settings == null) {
                    i2 = 8;
                }
                ovbVar.setVisibility(i2);
            }
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        ju5 ju5Var = this.s;
        if (ju5Var != null && (str = ju5Var.f) != null) {
            bundle.putString("path", str);
        }
        mx3 mx3Var = this.w;
        if (mx3Var != null) {
            String obj = mx3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    public final void t0(boolean z, boolean z2) {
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

    public final void u0() {
        yub yubVar;
        yub yubVar2;
        boolean z;
        sc8 sc8Var;
        int u0;
        boolean o;
        int i;
        ArrayList<Integer> arrayList;
        int i2;
        int i3;
        bc8 bc8Var = this.M;
        if (bc8Var != null) {
            TLRPC.Chat chat = this.x0;
            yub yubVar3 = this.O;
            if ((yubVar3 != null && yubVar3.getVisibility() == 0) || (((yubVar = this.R) != null && yubVar.getVisibility() == 0) || ((bf2.n0(this.x0) && bf2.N(this.x0)) || ((yubVar2 = this.N) != null && yubVar2.getVisibility() == 0)))) {
                z = true;
            } else {
                z = false;
            }
            Paint paint = bc8Var.n;
            int i4 = bc8Var.a;
            ayb aybVar = bc8Var.d;
            if (chat != null) {
                bc8Var.w = z;
                bj7 bj7Var = null;
                bc8Var.r = new vub(ry3.m(chat.title, eyb.i2.getFontMetricsInt(), false, null, 0), 13.0f, bm.o());
                sc8 sc8Var2 = bc8Var.x;
                if (sc8Var2 != null) {
                    sc8Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = chat.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i5 = sc8.j;
                    int i6 = tL_emojiStatusCollectible.center_color | (-16777216);
                    sc8Var = new sc8(i6, i6, i6, tL_emojiStatusCollectible.document_id);
                    bc8Var.x = sc8Var;
                } else {
                    if (bf2.I(chat) >= 0) {
                        sc8 c = sc8.c(i4, bf2.I(chat));
                        c.a = bm.M(11.0f);
                        c.d();
                        sc8Var = c;
                    } else {
                        sc8Var = null;
                    }
                    bc8Var.x = sc8Var;
                }
                if (sc8Var != null) {
                    sc8Var.e(bc8Var);
                }
                TLRPC.PeerColor peerColor = chat.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    if (aybVar != null) {
                        o = aybVar.a();
                    } else {
                        o = eyb.I.o();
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
                    bc8Var.r.m(i);
                    paint.setColor(eyb.p1(0.1f, i));
                    sc8 sc8Var3 = new sc8(intValue, i2, i3, tL_peerColorCollectible.gift_emoji_id);
                    sc8Var3.a = bm.M(11.0f);
                    sc8Var3.d();
                    bc8Var.y = sc8Var3;
                    sc8Var3.e(bc8Var);
                    return;
                }
                int F = bf2.F(chat);
                if (F < 7) {
                    int i7 = eyb.l8[F];
                    bc8Var.s = i7;
                    u0 = eyb.u0(i7, aybVar);
                } else {
                    cj7 cj7Var = mj7.s1(glc.t0).H3;
                    if (cj7Var != null) {
                        bj7Var = cj7Var.d(F);
                    }
                    if (bj7Var != null) {
                        bc8Var.s = -1;
                        u0 = bj7Var.f();
                    } else {
                        int i8 = eyb.l8[0];
                        bc8Var.s = i8;
                        u0 = eyb.u0(i8, aybVar);
                    }
                }
                bc8Var.r.m(u0);
                paint.setColor(eyb.p1(0.1f, u0));
                sc8 a = sc8.a(i4, F);
                a.a = bm.M(11.0f);
                a.d();
                bc8Var.y = a;
                a.e(bc8Var);
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(boolean z, boolean z2) {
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
        yub yubVar;
        TLRPC.ChatFull chatFull;
        String str2;
        int i10;
        String M0;
        yub yubVar2;
        yub yubVar3;
        boolean z13;
        yub yubVar4;
        yub yubVar5;
        boolean z14;
        String str3;
        int i11;
        String format;
        yub yubVar6;
        yub yubVar7;
        boolean z15;
        boolean z16;
        boolean z17;
        int i12;
        int i13;
        yub yubVar8;
        yub yubVar9;
        yub yubVar10;
        TLRPC.Chat M02;
        if (z && (M02 = getMessagesController().M0(Long.valueOf(this.w0))) != null) {
            this.x0 = M02;
        }
        boolean t0 = bf2.t0(this.x0);
        ovb ovbVar = this.Q;
        if (ovbVar != null) {
            if (this.J == null && (((yubVar8 = this.K) == null || yubVar8.getVisibility() != 0) && (((yubVar9 = this.O) == null || yubVar9.getVisibility() != 0) && ((yubVar10 = this.I) == null || yubVar10.getVisibility() != 0)))) {
                i13 = 8;
            } else {
                i13 = 0;
            }
            ovbVar.setVisibility(i13);
        }
        yub yubVar11 = this.Z;
        if (yubVar11 != null) {
            if (bf2.T(this.x0)) {
                i12 = 0;
            } else {
                i12 = 8;
            }
            yubVar11.setVisibility(i12);
        }
        yub yubVar12 = this.K;
        if (yubVar12 != null) {
            TLRPC.ChatFull chatFull2 = this.y0;
            if (chatFull2 != null && (this.J0 || chatFull2.linked_chat_id != 0)) {
                yubVar12.setVisibility(0);
                if (this.y0.linked_chat_id == 0) {
                    this.K.u(ii6.M0(2131751348, "Discussion"), ii6.M0(2131751340, "DiscussionInfoShort"), false, 2131232122, true);
                } else {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(this.y0.linked_chat_id));
                    if (M03 == null) {
                        this.K.setVisibility(8);
                    } else if (this.J0) {
                        String K = bf2.K(M03, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        yub yubVar13 = this.K;
                        if (isEmpty) {
                            yubVar13.u(ii6.M0(2131751348, "Discussion"), M03.title, false, 2131232122, true);
                        } else {
                            yubVar13.u(ii6.M0(2131751348, "Discussion"), o40.j("@", K), false, 2131232122, true);
                        }
                    } else {
                        String K2 = bf2.K(M03, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        yub yubVar14 = this.K;
                        if (isEmpty2) {
                            String M04 = ii6.M0(2131748601, "LinkedChannel");
                            String str4 = M03.title;
                            yub yubVar15 = this.R;
                            if (yubVar15 != null && yubVar15.getVisibility() == 0) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            yubVar14.u(M04, str4, false, 2131232098, z17);
                        } else {
                            String M05 = ii6.M0(2131748601, "LinkedChannel");
                            String j = o40.j("@", K2);
                            yub yubVar16 = this.R;
                            if (yubVar16 != null && yubVar16.getVisibility() == 0) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            yubVar14.u(M05, j, false, 2131232098, z16);
                        }
                    }
                }
            } else {
                yubVar12.setVisibility(8);
            }
        }
        yub yubVar17 = this.I;
        if (yubVar17 != null) {
            TLRPC.ChatFull chatFull3 = this.y0;
            if (chatFull3 != null && chatFull3.can_set_location) {
                yubVar17.setVisibility(0);
                TLRPC.ChannelLocation channelLocation = this.y0.location;
                boolean z18 = channelLocation instanceof TLRPC.TL_channelLocation;
                yub yubVar18 = this.I;
                if (z18) {
                    yubVar18.q(ii6.M0(2131753946, "AttachLocation"), ((TLRPC.TL_channelLocation) channelLocation).address, z2, true);
                } else {
                    yubVar18.q(ii6.M0(2131753946, "AttachLocation"), "Unknown address", z2, true);
                }
            } else {
                yubVar17.setVisibility(8);
            }
        }
        if (this.J != null) {
            TLRPC.ChatFull chatFull4 = this.y0;
            if (chatFull4 != null && (chatFull4.location instanceof TLRPC.TL_channelLocation)) {
                if (!t0) {
                    format = ii6.M0(2131743487, "TypeLocationGroupEdit");
                } else {
                    format = String.format(o40.l(new StringBuilder("https://"), getMessagesController().P2, "/%s"), bf2.K(this.x0, false));
                }
                String str5 = format;
                yub yubVar19 = this.J;
                String M06 = ii6.M0(2131743488, "TypeLocationGroup");
                yub yubVar20 = this.O;
                if ((yubVar20 != null && yubVar20.getVisibility() == 0) || (((yubVar6 = this.K) != null && yubVar6.getVisibility() == 0) || ((yubVar7 = this.R) != null && yubVar7.getVisibility() == 0))) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                yubVar19.u(M06, str5, false, 2131232098, z15);
            } else {
                boolean z19 = this.x0.noforwards;
                if (this.J0) {
                    if (!t0) {
                        if (z19) {
                            str3 = "TypePrivateRestrictedForwards";
                            i11 = 2131743479;
                        } else {
                            str3 = "TypePrivate";
                            i11 = 2131743482;
                        }
                    } else {
                        str3 = "TypePublic";
                        i11 = 2131743478;
                    }
                    M0 = ii6.M0(i11, str3);
                } else {
                    if (!t0) {
                        if (z19) {
                            str2 = "TypePrivateGroupRestrictedForwards";
                            i10 = 2131743480;
                        } else {
                            str2 = "TypePrivateGroup";
                            i10 = 2131743481;
                        }
                    } else {
                        str2 = "TypePublicGroup";
                        i10 = 2131743477;
                    }
                    M0 = ii6.M0(i10, str2);
                }
                String str6 = M0;
                boolean z20 = this.J0;
                yub yubVar21 = this.J;
                if (z20) {
                    String M07 = ii6.M0(2131752236, "ChannelType");
                    yub yubVar22 = this.O;
                    if ((yubVar22 != null && yubVar22.getVisibility() == 0) || (((yubVar4 = this.K) != null && yubVar4.getVisibility() == 0) || ((yubVar5 = this.R) != null && yubVar5.getVisibility() == 0))) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    yubVar21.u(M07, str6, false, 2131232098, z14);
                } else {
                    String M08 = ii6.M0(2131749113, "GroupType");
                    yub yubVar23 = this.O;
                    if ((yubVar23 != null && yubVar23.getVisibility() == 0) || (((yubVar2 = this.K) != null && yubVar2.getVisibility() == 0) || ((yubVar3 = this.R) != null && yubVar3.getVisibility() == 0))) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    yubVar21.u(M08, str6, false, 2131232185, z13);
                }
            }
        }
        if (this.O != null) {
            if (this.K0 && !this.F0) {
                str = "ChatHistoryHidden";
                i8 = 2131752191;
            } else {
                str = "ChatHistoryVisible";
                i8 = 2131752187;
            }
            String M09 = ii6.M0(i8, str);
            yub yubVar24 = this.O;
            String M010 = ii6.M0(2131752188, "ChatHistoryShort");
            if (this.R != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            yubVar24.u(M010, M09, z2, 2131232122, z11);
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
                u0();
            } else {
                float f4 = 1.0f;
                if (this.O.getVisibility() != 0 || this.O.getAlpha() < 1.0f || !z12) {
                    ArrayList arrayList = new ArrayList();
                    int i14 = 0;
                    boolean z21 = false;
                    while (i14 < this.G.getChildCount()) {
                        LinearLayout linearLayout = this.G;
                        if (!z21) {
                            if (linearLayout.getChildAt(i14) == this.O) {
                                z21 = true;
                            }
                        } else {
                            arrayList.add(linearLayout.getChildAt(i14));
                        }
                        i14++;
                        z21 = z21;
                    }
                    int i15 = 0;
                    boolean z22 = false;
                    while (i15 < this.x.getChildCount()) {
                        u1 u1Var = this.x;
                        if (!z22) {
                            if (u1Var.getChildAt(i15) == this.G) {
                                z22 = true;
                            }
                        } else {
                            arrayList.add(u1Var.getChildAt(i15));
                        }
                        i15++;
                        z22 = z22;
                    }
                    if (this.O.getVisibility() != 0) {
                        this.O.setAlpha(0.0f);
                        this.O.setTranslationY((-yubVar.getHeight()) / 2.0f);
                    }
                    this.O.setVisibility(0);
                    for (int i16 = 0; i16 < arrayList.size(); i16++) {
                        ((View) arrayList.get(i16)).setTranslationY((1.0f - this.O.getAlpha()) * (-this.O.getHeight()));
                    }
                    yub yubVar25 = this.O;
                    if (z2) {
                        float alpha = yubVar25.getAlpha();
                        if (z12) {
                            f3 = 1.0f;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f3);
                        this.T0 = ofFloat;
                        ofFloat.addUpdateListener(new fl(this, arrayList, (byte) 9));
                        this.T0.addListener(new nx(this, z12, arrayList, (byte) 2));
                        this.T0.setDuration(320L);
                        this.T0.setInterpolator(f73.h);
                        this.T0.start();
                    } else {
                        if (z12) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        yubVar25.setAlpha(f);
                        yub yubVar26 = this.O;
                        float f5 = (-yubVar26.getHeight()) / 2.0f;
                        if (z12) {
                            f2 = 0.0f;
                        } else {
                            f2 = 1.0f;
                        }
                        yubVar26.setTranslationY(f5 * f2);
                        yub yubVar27 = this.O;
                        if (!z12) {
                            f4 = 0.0f;
                        }
                        yubVar27.setScaleY((f4 * 0.8f) + 0.2f);
                        yub yubVar28 = this.O;
                        if (z12) {
                            i9 = 0;
                        } else {
                            i9 = 8;
                        }
                        yubVar28.setVisibility(i9);
                        for (int i17 = 0; i17 < arrayList.size(); i17++) {
                            ((View) arrayList.get(i17)).setTranslationY(0.0f);
                        }
                        this.T0 = null;
                    }
                }
            }
        }
        if (this.U != null) {
            if (this.y0 != null) {
                yub yubVar29 = this.V;
                if (yubVar29 != null) {
                    if (yubVar29.getParent() == null) {
                        i = 0;
                        this.S.addView(this.V, this.S.indexOfChild(this.U) + 1, j3f.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    yub yubVar30 = this.V;
                    if (this.y0.requests_pending > 0) {
                        i7 = i;
                    } else {
                        i7 = 8;
                    }
                    yubVar30.setVisibility(i7);
                } else {
                    i = 0;
                }
                if (this.J0 && !bf2.Y(this.x0)) {
                    yub yubVar31 = this.U;
                    String M011 = ii6.M0(2131752249, "ChannelSubscribers");
                    Object[] objArr = new Object[1];
                    objArr[i] = Integer.valueOf(this.y0.participants_count);
                    yubVar31.u(M011, String.format("%d", objArr), false, 2131232185, true);
                    yub yubVar32 = this.Y;
                    CharSequence M012 = ii6.M0(2131752421, null);
                    TLRPC.ChatFull chatFull5 = this.y0;
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = Integer.valueOf(Math.max(chatFull5.banned_count, chatFull5.kicked_count));
                    CharSequence format2 = String.format("%d", objArr2);
                    yub yubVar33 = this.Z;
                    if (yubVar33 != null && yubVar33.getVisibility() == 0) {
                        z10 = 1;
                    } else {
                        z10 = i;
                    }
                    yubVar32.u(M012, format2, false, 2131232425, z10);
                    z3 = z2;
                } else {
                    boolean T = bf2.T(this.x0);
                    yub yubVar34 = this.U;
                    if (T) {
                        CharSequence M013 = ii6.M0(2131752343, "ChannelMembers");
                        Object[] objArr3 = new Object[1];
                        objArr3[i] = Integer.valueOf(this.y0.participants_count);
                        yubVar34.u(M013, String.format("%d", objArr3), false, 2131232185, true);
                    } else {
                        CharSequence M014 = ii6.M0(2131752343, "ChannelMembers");
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(this.y0.participants.participants.size());
                        CharSequence format3 = String.format("%d", objArr4);
                        if (this.V.getVisibility() == 0) {
                            z7 = 1;
                        } else {
                            z7 = i;
                        }
                        yubVar34.u(M014, format3, false, 2131232185, z7);
                    }
                    TLRPC.Chat chat = this.x0;
                    if (chat.gigagroup && !bf2.Y(chat)) {
                        yub yubVar35 = this.Y;
                        CharSequence M015 = ii6.M0(2131752421, null);
                        TLRPC.ChatFull chatFull6 = this.y0;
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(Math.max(chatFull6.banned_count, chatFull6.kicked_count));
                        CharSequence format4 = String.format("%d", objArr5);
                        yub yubVar36 = this.Z;
                        if (yubVar36 != null && yubVar36.getVisibility() == 0) {
                            z9 = 1;
                        } else {
                            z9 = i;
                        }
                        yubVar35.u(M015, format4, false, 2131232425, z9);
                        z3 = z2;
                    } else {
                        if (this.F0) {
                            i3 = 16;
                        } else {
                            i3 = 15;
                        }
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.x0.default_banned_rights;
                        if (tL_chatBannedRights != null) {
                            int i18 = !tL_chatBannedRights.send_plain ? 1 : 0;
                            if (!tL_chatBannedRights.edit_rank) {
                                i18++;
                            }
                            i4 = ji2.p0(tL_chatBannedRights) + i18;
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
                        yub yubVar37 = this.Y;
                        String M016 = ii6.M0(2131752297, null);
                        Integer valueOf = Integer.valueOf(i4);
                        Integer valueOf2 = Integer.valueOf(i5);
                        Object[] objArr6 = new Object[2];
                        objArr6[i] = valueOf;
                        objArr6[1] = valueOf2;
                        yubVar37.u(M016, String.format("%d/%d", objArr6), z2, 2131232286, true);
                        z3 = z2;
                    }
                    yub yubVar38 = this.V;
                    if (yubVar38 != null) {
                        CharSequence M017 = ii6.M0(2131748353, "MemberRequests");
                        Object[] objArr7 = new Object[1];
                        objArr7[i] = Integer.valueOf(this.y0.requests_pending);
                        CharSequence format5 = String.format("%d", objArr7);
                        yub yubVar39 = this.Z;
                        if (yubVar39 != null && yubVar39.getVisibility() == 0) {
                            z8 = 1;
                        } else {
                            z8 = i;
                        }
                        yubVar38.u(M017, format5, false, 2131232350, z8);
                    }
                }
                yub yubVar40 = this.X;
                String M018 = ii6.M0(2131752486, "ChannelAdministrators");
                boolean T2 = bf2.T(this.x0);
                TLRPC.ChatFull chatFull7 = this.y0;
                if (T2) {
                    i6 = chatFull7.admins_count;
                } else if (chatFull7 == null) {
                    i6 = 1;
                } else {
                    int size = chatFull7.participants.participants.size();
                    int i19 = i;
                    int i20 = i19;
                    while (i19 < size) {
                        TLRPC.ChatParticipant chatParticipant = this.y0.participants.participants.get(i19);
                        if ((chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) || (chatParticipant instanceof TLRPC.TL_chatParticipantCreator)) {
                            i20++;
                        }
                        i19++;
                    }
                    i6 = i20;
                }
                Object[] objArr8 = new Object[1];
                objArr8[i] = Integer.valueOf(i6);
                yubVar40.u(M018, String.format("%d", objArr8), false, 2131232059, true);
            } else {
                z3 = z2;
                i = 0;
                if (this.J0 && !bf2.Y(this.x0)) {
                    this.U.o(2131232185, ii6.M0(2131752249, "ChannelSubscribers"), true);
                    yub yubVar41 = this.Y;
                    String M019 = ii6.M0(2131752421, null);
                    yub yubVar42 = this.Z;
                    if (yubVar42 != null && yubVar42.getVisibility() == 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    yubVar41.o(2131232100, M019, z6);
                } else {
                    yub yubVar43 = this.U;
                    String M020 = ii6.M0(2131752343, "ChannelMembers");
                    yub yubVar44 = this.Z;
                    if (yubVar44 != null && yubVar44.getVisibility() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    yubVar43.o(2131232185, M020, z4);
                    boolean z23 = this.x0.gigagroup;
                    yub yubVar45 = this.Y;
                    if (z23) {
                        String M021 = ii6.M0(2131752421, null);
                        yub yubVar46 = this.Z;
                        if (yubVar46 != null && yubVar46.getVisibility() == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        yubVar45.o(2131232100, M021, z5);
                    } else {
                        yubVar45.o(2131232286, ii6.M0(2131752297, null), true);
                    }
                }
                this.X.o(2131232059, ii6.M0(2131752486, "ChannelAdministrators"), true);
            }
            yub yubVar47 = this.P;
            if (bf2.w(1, this.x0)) {
                i2 = i;
            } else {
                i2 = 8;
            }
            yubVar47.setVisibility(i2);
            y0(z3);
            if (this.y0 != null && bf2.y(3, this.x0) && (!t0 || !this.x0.creator)) {
                int i21 = this.y0.invitesCount;
                yub yubVar48 = this.W;
                if (i21 > 0) {
                    yubVar48.u(ii6.M0(2131748861, "InviteLinks"), Integer.toString(this.y0.invitesCount), false, 2131232214, true);
                } else {
                    yubVar48.u(ii6.M0(2131748861, "InviteLinks"), "1", false, 2131232214, true);
                }
            } else {
                this.W.setVisibility(8);
            }
        }
        if (this.L != null) {
            z0(null);
        }
    }

    public final void w0(boolean z) {
        om3 om3Var;
        gl3 gl3Var;
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int i = 0;
            while (i < fragmentStack.size()) {
                if (fragmentStack.get(i) instanceof gw1) {
                    gw1 gw1Var = (gw1) fragmentStack.get(i);
                    if (gw1Var.getArguments().getLong("chat_id") == this.w0) {
                        ((ActionBarLayout) getParentLayout()).b0(gw1Var, false);
                        gw1Var.clearViews();
                        if (((ActionBarLayout) getParentLayout()).b(i, gw1Var)) {
                            sv7.e().j(gw1Var.ia);
                        }
                        if (z && !this.H0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.w0);
                            ((ActionBarLayout) getParentLayout()).b(i, new bac(bundle));
                            i++;
                        }
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof bac)) {
                    bac bacVar = (bac) fragmentStack.get(i);
                    if (bacVar.f() != null && bacVar.f().id == this.w0) {
                        ((ActionBarLayout) getParentLayout()).b0(bacVar, false);
                        i--;
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof om3) && (om3Var = (om3) fragmentStack.get(i)) != null && (gl3Var = om3Var.H3) != null && gl3Var.c()) {
                    om3Var.H3.a();
                }
                i++;
            }
        }
    }

    public final void x0() {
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
            this.l0.u(ii6.M0(2131752979, null), ii6.a0(null, null, 2131752978, Integer.valueOf(i), Integer.valueOf(this.D0.usernames.size())), false, 2131232214, true);
            return;
        }
        this.l0.u(ii6.M0(2131752980, null), "t.me/" + this.D0.username, false, 2131232214, true);
    }

    @Override
    public final boolean y() {
        return false;
    }

    public final void y0(boolean z) {
        String str;
        String str2;
        TLRPC.ChatFull N0 = getMessagesController().N0(this.w0);
        boolean V = bf2.V(this.x0);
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
                        str2 = ii6.M0(2131746021, null);
                    } else {
                        str2 = String.valueOf(i);
                    }
                } else {
                    int min = Math.min(getMediaDataController().n.size(), i);
                    if (min == 0) {
                        str2 = ii6.M0(2131746021, null);
                    } else {
                        str2 = ii6.a0(null, null, 2131746026, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
                    }
                }
            } else {
                str2 = ii6.M0(2131746028, null);
            }
        } else {
            String M0 = ii6.M0(2131746021, null);
            if (N0 != null && N0.paid_reactions_available) {
                str2 = "1";
            } else {
                str = M0;
                this.P.u(ii6.M0(2131746029, null), str, z, 2131232334, true);
            }
        }
        str = str2;
        this.P.u(ii6.M0(2131746029, null), str, z, 2131232334, true);
    }

    public final void z0(Long l) {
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
                this.L.u(ii6.M0(2131746738, null), k9b.c1(false, ii6.a0(null, null, 2131746712, Long.valueOf(j)), 0.66f, null), false, 2131232226, true);
                return;
            }
            this.L.u(ii6.M0(2131746738, null), ii6.M0(2131746728, null), false, 2131232226, true);
        }
    }

    @Override
    public final void U() {
    }
}
