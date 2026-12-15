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
public class fb2 extends e implements fu5, kv7 {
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
    public wla H;
    public boolean H0;
    public pub I;
    public boolean I0;
    public pub J;
    public boolean J0;
    public pub K;
    public boolean K0;
    public pub L;
    public TLRPC.ChatReactions L0;
    public xb8 M;
    public TL_stories.TL_premium_boostsStatus M0;
    public pub N;
    public boolean N0;
    public pub O;
    public boolean O0;
    public pub P;
    public boolean P0;
    public fvb Q;
    public final ArrayList Q0;
    public pub R;
    public final bb2 R0;
    public LinearLayout S;
    public ab9 S0;
    public LinearLayout T;
    public ValueAnimator T0;
    public pub U;
    public pub V;
    public pub W;
    public pub X;
    public pub Y;
    public pub Z;
    public bva a;
    public pub a0;
    public de b;
    public pub b0;
    public UndoView c;
    public cb2 c0;
    public LinearLayout d;
    public FrameLayout d0;
    public vc0 e;
    public nwb e0;
    public n91 f;
    public pub f0;
    public pub g0;
    public AnimatorSet h;
    public kq2 h0;
    public fvb i0;
    public pub j0;
    public fvb k0;
    public pub l0;
    public pub m0;
    public RadialProgressView n;
    public pub n0;
    public pub o0;
    public pub p0;
    public pub q0;
    public final ad0 r;
    public pub r0;
    public final gu5 s;
    public fvb s0;
    public fvb t0;
    public pub u0;
    public TLRPC.FileLocation v0;
    public jx3 w;
    public long w0;
    public u1 x;
    public TLRPC.Chat x0;
    public g7a y;
    public TLRPC.ChatFull y0;
    public TLRPC.TL_chatAdminRights z0;

    public fb2(Bundle bundle) {
        super(bundle);
        int i;
        this.Q0 = new ArrayList();
        this.R0 = new bb2(this);
        this.r = new ad0((rxb) null);
        this.w0 = bundle.getLong("chat_id", 0L);
        this.C0 = bundle.getLong("user_id", 0L);
        if (this.w0 != 0) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.w0));
            if (M0 != null && bf2.V(M0)) {
                i = 1;
            } else {
                i = 2;
            }
            this.s = new gu5(i, true, true);
            return;
        }
        this.s = new gu5(0, false, false);
    }

    public static yua a0(fb2 fb2Var) {
        return fb2Var.simpleActionBar;
    }

    public static yua b0(fb2 fb2Var) {
        return fb2Var.simpleActionBar;
    }

    public static SpannableStringBuilder c0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        ij4 ij4Var = new ij4(10);
        ij4Var.a.setTypeface(bm.q1("fonts/num.otf"));
        ij4Var.f = vxb.v0(null, vxb.uk, false);
        ij4Var.n = false;
        spannableStringBuilder.setSpan(ij4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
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
        hashSet.add(Integer.valueOf(vxb.g6));
        hashSet.add(Integer.valueOf(vxb.qj));
        hashSet.add(Integer.valueOf(vxb.pj));
        hashSet.add(Integer.valueOf(vxb.oj));
        hashSet.add(Integer.valueOf(vxb.O7));
        hashSet.add(Integer.valueOf(vxb.N7));
        hashSet.add(Integer.valueOf(vxb.M7));
        hashSet.add(Integer.valueOf(vxb.L7));
        hashSet.add(Integer.valueOf(vxb.K7));
        hashSet.add(Integer.valueOf(vxb.J7));
        hashSet.add(Integer.valueOf(vxb.I7));
        hashSet.add(Integer.valueOf(vxb.D7));
        hashSet.add(Integer.valueOf(vxb.v6));
        hashSet.add(Integer.valueOf(vxb.V6));
        hashSet.add(Integer.valueOf(vxb.t6));
        hashSet.add(Integer.valueOf(vxb.n8));
        hashSet.add(Integer.valueOf(vxb.u8));
        hashSet.add(Integer.valueOf(vxb.p8));
    }

    @Override
    public final android.view.View createView(android.content.Context r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fb2.createView(android.content.Context):android.view.View");
    }

    public final boolean d0(boolean z) {
        jx3 jx3Var;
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
            jx3 jx3Var2 = this.w;
            if ((jx3Var2 != null && !this.D0.first_name.equals(jx3Var2.getText().toString())) || ((editTextBoldCursor2 = this.F) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = fi6.M0(2131743284, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = fi6.M0(2131752958, null);
                    alertDialog$Builder.j(fi6.M0(2131754201, null), new ya2(this, (byte) 0));
                    alertDialog$Builder.g(fi6.M0(2131747222, null), new ya2(this, (byte) 1));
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
        if ((chatFull != null && bf2.T(this.x0) && this.y0.hidden_prehistory != this.K0) || (((jx3Var = this.w) != null && !this.x0.title.equals(jx3Var.getText().toString())) || (((editTextBoldCursor = this.F) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.F0 != this.x0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = fi6.M0(2131743284, "UserRestrictionsApplyChanges");
                de deVar2 = alertDialog$Builder2.a;
                deVar2.S = M02;
                if (this.J0) {
                    deVar2.U = fi6.M0(2131752265, "ChannelSettingsChangedAlert");
                } else {
                    deVar2.U = fi6.M0(2131749122, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(fi6.M0(2131754201, "ApplyTheme"), new ya2(this, (byte) 2));
                alertDialog$Builder2.g(fi6.M0(2131747222, "PassportDiscard"), new ya2(this, (byte) 3));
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
            xa7 xa7Var = (xa7) o40.h(1, arrayList);
            if (!TextUtils.isEmpty(xa7Var.z)) {
                str = xa7Var.z.toString();
            } else if (!TextUtils.isEmpty(xa7Var.v)) {
                str = xa7Var.v.toString();
            } else {
                str = "";
            }
        } else {
            str = null;
        }
        TLRPC.ChatFull chatFull = this.y0;
        if (chatFull != null && !chatFull.has_welcome_messages && str == null) {
            str = fi6.M0(2131742349, null);
        }
        this.f0.u(fi6.M0(2131742355, null), str, false, 2131231934, true);
    }

    public final void g0() {
        ij1 ij1Var = new ij1(-this.x0.id);
        ij1Var.m0 = this;
        presentFragment(ij1Var);
        ij7.s1(this.currentAccount).a4.edit().putInt("boostingappearance", ij7.s1(this.currentAccount).a4.getInt("boostingappearance", 0) + 1).apply();
    }

    @Override
    public final vl8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override
    public final g7a getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        cb2 cb2Var = this.c0;
        int i = vxb.c6;
        arrayList.add(new zyb(cb2Var, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb(this.c0, 4, new Class[]{pub.class}, new String[]{"textView"}, (Drawable[]) null, (yyb) null, vxb.o6));
        arrayList.add(new zyb(this.c0, 0, new Class[]{pub.class}, new String[]{"imageView"}, (Drawable[]) null, (yyb) null, vxb.p6));
        arrayList.add(new zyb(this.U, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb(this.X, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb(this.W, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        pub pubVar = this.V;
        if (pubVar != null) {
            arrayList.add(new zyb(pubVar, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        }
        arrayList.add(new zyb(this.Y, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb(this.Z, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb(this.J, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb(this.O, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb(this.I, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.e6));
        arrayList.add(new zyb(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.f6));
        LinearLayout linearLayout = this.E;
        int i2 = vxb.X5;
        arrayList.add(new zyb(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i2));
        arrayList.add(new zyb(this.G, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i2));
        arrayList.add(new zyb(this.d0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i2));
        arrayList.add(new zyb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i2));
        arrayList.add(new zyb(this.S, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i2));
        arrayList.add(new zyb(this.e0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb(this.e0, 4, new Class[]{nwb.class}, new String[]{"textView"}, (Drawable[]) null, (yyb) null, vxb.j7));
        arrayList.add(new zyb((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb(this.P, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        pub pubVar2 = this.L;
        if (pubVar2 != null) {
            arrayList.add(new zyb(pubVar2, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        }
        pub pubVar3 = this.b0;
        if (pubVar3 != null) {
            arrayList.add(new zyb(pubVar3, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, i));
        }
        return arrayList;
    }

    public final void h0(de deVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, long j, ii1 ii1Var) {
        deVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        za6 za6Var = new za6(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        za6Var.m1(ii1Var);
        za6Var.l1(tL_premium_boostsStatus, true);
        za6Var.n1(j);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            za6Var.H2 = new kz1(this, M0, (byte) 23);
        }
        showDialog(za6Var);
    }

    public final void i0(FrameLayout frameLayout, View view) {
        SpannableStringBuilder V2;
        if (!this.G0) {
            TLRPC.ChatFull chatFull = this.y0;
            if (chatFull != null && chatFull.linked_chat_id != 0) {
                V2 = bm.V2(fi6.M0(2131752240, "ChannelTopicsDiscussionForbidden"));
            } else {
                V2 = bm.V2(fi6.G(getMessagesController().n4.x1.f(), "ChannelTopicsForbidden", new Object[0]));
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
        Bundle j = go4.j(16, "onlySelect", "dialogsType", true);
        j.putBoolean("resetDelegate", false);
        nm3 nm3Var = new nm3(j);
        nm3Var.setCurrentAccount(i);
        nm3Var.E2 = new ag(nm3Var, i, this.C0, botVerifierSettings);
        S.presentFragment(nm3Var);
    }

    public final void k0(long j, long j2) {
        ij7.s1(this.currentAccount).Z2(j, j2, true, false, new la2(this, (byte) 1));
    }

    public final void l0() {
        this.P0 = true;
        ov7 f = ov7.f(this.currentAccount);
        int i = ij7.w5;
        f.k(2, 2);
    }

    public final void m0() {
        this.v0 = null;
        long j = this.C0;
        if (j == 0) {
            ij7.s1(this.currentAccount).z(this.w0, null, null, null, null, 0.0d, null, null, null, null);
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
        jx3 jx3Var = this.w;
        if (jx3Var != null && jx3Var.e) {
            if (z) {
                jx3Var.m(true);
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
        gu5 gu5Var = this.s;
        if (gu5Var != null) {
            gu5Var.c();
        }
        if (this.x0 != null) {
            getNotificationCenter().n(this, ov7.V);
            getNotificationCenter().n(this, ov7.w5);
            getNotificationCenter().n(this, ov7.c5);
            getNotificationCenter().n(this, ov7.P3);
        } else {
            getNotificationCenter().n(this, ov7.G0);
            if (this.D0.bot) {
                getNotificationCenter().n(this, ov7.F3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ov7.A1);
        getNotificationCenter().n(this, ov7.d1);
        jx3 jx3Var = this.w;
        if (jx3Var != null) {
            jx3Var.q();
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
        jx3 jx3Var = this.w;
        if (jx3Var != null) {
            jx3Var.u();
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
        jx3 jx3Var = this.w;
        if (jx3Var != null) {
            jx3Var.v();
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
                xyb.l(editTextBoldCursor, 30, vxb.A6, null);
            }
            vc0 vc0Var = this.e;
            if (vc0Var != null) {
                vc0Var.invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void p0() {
        jx3 jx3Var;
        boolean z;
        boolean z2;
        String str;
        String str2;
        if (!this.O0 && (jx3Var = this.w) != null) {
            if (jx3Var.a.length() == 0) {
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
                    ij7 messagesController = getMessagesController();
                    long j = this.w0;
                    String obj = this.F.getText().toString();
                    TLRPC.ChatFull chatFull3 = this.y0;
                    messagesController.getClass();
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = messagesController.j1(-j);
                    tL_messages_editChatAbout.about = obj;
                    messagesController.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new uc5(messagesController, chatFull3, obj, (byte) 20), 64);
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
                                dr5 parentLayout = getParentLayout();
                                HashSet hashSet = s9c.s1;
                                ((ActionBarLayout) parentLayout).b(i, s9c.G0(getMessagesController(), getMessagesStorage(), bundle));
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
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) my6.d0(wkc.t0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (tL_availableReaction != null) {
                                qmVar = qm.l(wkc.t0, qm.f(), tL_availableReaction.activate_animation);
                            }
                        } else if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                            qmVar = qm.m(wkc.t0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, qm.f());
                        } else {
                            qmVar = null;
                        }
                        if (qmVar != null) {
                            arrayList2.add(qmVar);
                            qmVar.a(null);
                        }
                    }
                } else if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                    ArrayList arrayList4 = my6.d0(wkc.t0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction2 != null) {
                            qm l = qm.l(wkc.t0, qm.f(), tL_availableReaction2.activate_animation);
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
        gu5 gu5Var = this.s;
        if (gu5Var != null) {
            gu5Var.f = bundle.getString("path");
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
            pub pubVar = this.o0;
            int i2 = 0;
            if (pubVar != null) {
                if (this.E0 == null) {
                    z = true;
                } else {
                    z = false;
                }
                pubVar.h(45, z, true);
                TLRPC.UserFull userFull2 = this.E0;
                if (userFull2 != null) {
                    pub pubVar2 = this.o0;
                    if (userFull2.starref_program == null) {
                        format = fi6.M0(2131754330, null);
                    } else {
                        format = String.format(Locale.US, "%.1f%%", Float.valueOf(starrefprogram.commission_permille / 10.0f));
                    }
                    pubVar2.w(format, false);
                }
            }
            pub pubVar3 = this.u0;
            if (pubVar3 != null) {
                TLRPC.UserFull userFull3 = this.E0;
                if (userFull3 != null && (botInfo2 = userFull3.bot_info) != null && botInfo2.verifier_settings != null) {
                    i = 0;
                } else {
                    i = 8;
                }
                pubVar3.setVisibility(i);
            }
            fvb fvbVar = this.t0;
            if (fvbVar != null) {
                TLRPC.UserFull userFull4 = this.E0;
                if (userFull4 == null || (botInfo = userFull4.bot_info) == null || botInfo.verifier_settings == null) {
                    i2 = 8;
                }
                fvbVar.setVisibility(i2);
            }
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        gu5 gu5Var = this.s;
        if (gu5Var != null && (str = gu5Var.f) != null) {
            bundle.putString("path", str);
        }
        jx3 jx3Var = this.w;
        if (jx3Var != null) {
            String obj = jx3Var.getText().toString();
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
        pub pubVar;
        pub pubVar2;
        boolean z;
        oc8 oc8Var;
        int u0;
        boolean o;
        int i;
        ArrayList<Integer> arrayList;
        int i2;
        int i3;
        xb8 xb8Var = this.M;
        if (xb8Var != null) {
            TLRPC.Chat chat = this.x0;
            pub pubVar3 = this.O;
            if ((pubVar3 != null && pubVar3.getVisibility() == 0) || (((pubVar = this.R) != null && pubVar.getVisibility() == 0) || ((bf2.n0(this.x0) && bf2.N(this.x0)) || ((pubVar2 = this.N) != null && pubVar2.getVisibility() == 0)))) {
                z = true;
            } else {
                z = false;
            }
            Paint paint = xb8Var.n;
            int i4 = xb8Var.a;
            rxb rxbVar = xb8Var.d;
            if (chat != null) {
                xb8Var.w = z;
                xi7 xi7Var = null;
                xb8Var.r = new mub(oy3.m(chat.title, vxb.i2.getFontMetricsInt(), false, null, 0), 13.0f, bm.o());
                oc8 oc8Var2 = xb8Var.x;
                if (oc8Var2 != null) {
                    oc8Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = chat.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i5 = oc8.j;
                    int i6 = tL_emojiStatusCollectible.center_color | (-16777216);
                    oc8Var = new oc8(i6, i6, i6, tL_emojiStatusCollectible.document_id);
                    xb8Var.x = oc8Var;
                } else {
                    if (bf2.I(chat) >= 0) {
                        oc8 c = oc8.c(i4, bf2.I(chat));
                        c.a = bm.M(11.0f);
                        c.d();
                        oc8Var = c;
                    } else {
                        oc8Var = null;
                    }
                    xb8Var.x = oc8Var;
                }
                if (oc8Var != null) {
                    oc8Var.e(xb8Var);
                }
                TLRPC.PeerColor peerColor = chat.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    if (rxbVar != null) {
                        o = rxbVar.a();
                    } else {
                        o = vxb.I.o();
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
                    xb8Var.r.m(i);
                    paint.setColor(vxb.p1(0.1f, i));
                    oc8 oc8Var3 = new oc8(intValue, i2, i3, tL_peerColorCollectible.gift_emoji_id);
                    oc8Var3.a = bm.M(11.0f);
                    oc8Var3.d();
                    xb8Var.y = oc8Var3;
                    oc8Var3.e(xb8Var);
                    return;
                }
                int F = bf2.F(chat);
                if (F < 7) {
                    int i7 = vxb.l8[F];
                    xb8Var.s = i7;
                    u0 = vxb.u0(i7, rxbVar);
                } else {
                    yi7 yi7Var = ij7.s1(wkc.t0).H3;
                    if (yi7Var != null) {
                        xi7Var = yi7Var.d(F);
                    }
                    if (xi7Var != null) {
                        xb8Var.s = -1;
                        u0 = xi7Var.f();
                    } else {
                        int i8 = vxb.l8[0];
                        xb8Var.s = i8;
                        u0 = vxb.u0(i8, rxbVar);
                    }
                }
                xb8Var.r.m(u0);
                paint.setColor(vxb.p1(0.1f, u0));
                oc8 a = oc8.a(i4, F);
                a.a = bm.M(11.0f);
                a.d();
                xb8Var.y = a;
                a.e(xb8Var);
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
        pub pubVar;
        TLRPC.ChatFull chatFull;
        String str2;
        int i10;
        String M0;
        pub pubVar2;
        pub pubVar3;
        boolean z13;
        pub pubVar4;
        pub pubVar5;
        boolean z14;
        String str3;
        int i11;
        String format;
        pub pubVar6;
        pub pubVar7;
        boolean z15;
        boolean z16;
        boolean z17;
        int i12;
        int i13;
        pub pubVar8;
        pub pubVar9;
        pub pubVar10;
        TLRPC.Chat M02;
        if (z && (M02 = getMessagesController().M0(Long.valueOf(this.w0))) != null) {
            this.x0 = M02;
        }
        boolean t0 = bf2.t0(this.x0);
        fvb fvbVar = this.Q;
        if (fvbVar != null) {
            if (this.J == null && (((pubVar8 = this.K) == null || pubVar8.getVisibility() != 0) && (((pubVar9 = this.O) == null || pubVar9.getVisibility() != 0) && ((pubVar10 = this.I) == null || pubVar10.getVisibility() != 0)))) {
                i13 = 8;
            } else {
                i13 = 0;
            }
            fvbVar.setVisibility(i13);
        }
        pub pubVar11 = this.Z;
        if (pubVar11 != null) {
            if (bf2.T(this.x0)) {
                i12 = 0;
            } else {
                i12 = 8;
            }
            pubVar11.setVisibility(i12);
        }
        pub pubVar12 = this.K;
        if (pubVar12 != null) {
            TLRPC.ChatFull chatFull2 = this.y0;
            if (chatFull2 != null && (this.J0 || chatFull2.linked_chat_id != 0)) {
                pubVar12.setVisibility(0);
                if (this.y0.linked_chat_id == 0) {
                    this.K.u(fi6.M0(2131751348, "Discussion"), fi6.M0(2131751340, "DiscussionInfoShort"), false, 2131232122, true);
                } else {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(this.y0.linked_chat_id));
                    if (M03 == null) {
                        this.K.setVisibility(8);
                    } else if (this.J0) {
                        String K = bf2.K(M03, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        pub pubVar13 = this.K;
                        if (isEmpty) {
                            pubVar13.u(fi6.M0(2131751348, "Discussion"), M03.title, false, 2131232122, true);
                        } else {
                            pubVar13.u(fi6.M0(2131751348, "Discussion"), o40.j("@", K), false, 2131232122, true);
                        }
                    } else {
                        String K2 = bf2.K(M03, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        pub pubVar14 = this.K;
                        if (isEmpty2) {
                            String M04 = fi6.M0(2131748601, "LinkedChannel");
                            String str4 = M03.title;
                            pub pubVar15 = this.R;
                            if (pubVar15 != null && pubVar15.getVisibility() == 0) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            pubVar14.u(M04, str4, false, 2131232098, z17);
                        } else {
                            String M05 = fi6.M0(2131748601, "LinkedChannel");
                            String j = o40.j("@", K2);
                            pub pubVar16 = this.R;
                            if (pubVar16 != null && pubVar16.getVisibility() == 0) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            pubVar14.u(M05, j, false, 2131232098, z16);
                        }
                    }
                }
            } else {
                pubVar12.setVisibility(8);
            }
        }
        pub pubVar17 = this.I;
        if (pubVar17 != null) {
            TLRPC.ChatFull chatFull3 = this.y0;
            if (chatFull3 != null && chatFull3.can_set_location) {
                pubVar17.setVisibility(0);
                TLRPC.ChannelLocation channelLocation = this.y0.location;
                boolean z18 = channelLocation instanceof TLRPC.TL_channelLocation;
                pub pubVar18 = this.I;
                if (z18) {
                    pubVar18.q(fi6.M0(2131753946, "AttachLocation"), ((TLRPC.TL_channelLocation) channelLocation).address, z2, true);
                } else {
                    pubVar18.q(fi6.M0(2131753946, "AttachLocation"), "Unknown address", z2, true);
                }
            } else {
                pubVar17.setVisibility(8);
            }
        }
        if (this.J != null) {
            TLRPC.ChatFull chatFull4 = this.y0;
            if (chatFull4 != null && (chatFull4.location instanceof TLRPC.TL_channelLocation)) {
                if (!t0) {
                    format = fi6.M0(2131743487, "TypeLocationGroupEdit");
                } else {
                    format = String.format(o40.l(new StringBuilder("https://"), getMessagesController().P2, "/%s"), bf2.K(this.x0, false));
                }
                String str5 = format;
                pub pubVar19 = this.J;
                String M06 = fi6.M0(2131743488, "TypeLocationGroup");
                pub pubVar20 = this.O;
                if ((pubVar20 != null && pubVar20.getVisibility() == 0) || (((pubVar6 = this.K) != null && pubVar6.getVisibility() == 0) || ((pubVar7 = this.R) != null && pubVar7.getVisibility() == 0))) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                pubVar19.u(M06, str5, false, 2131232098, z15);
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
                    M0 = fi6.M0(i11, str3);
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
                    M0 = fi6.M0(i10, str2);
                }
                String str6 = M0;
                boolean z20 = this.J0;
                pub pubVar21 = this.J;
                if (z20) {
                    String M07 = fi6.M0(2131752236, "ChannelType");
                    pub pubVar22 = this.O;
                    if ((pubVar22 != null && pubVar22.getVisibility() == 0) || (((pubVar4 = this.K) != null && pubVar4.getVisibility() == 0) || ((pubVar5 = this.R) != null && pubVar5.getVisibility() == 0))) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    pubVar21.u(M07, str6, false, 2131232098, z14);
                } else {
                    String M08 = fi6.M0(2131749113, "GroupType");
                    pub pubVar23 = this.O;
                    if ((pubVar23 != null && pubVar23.getVisibility() == 0) || (((pubVar2 = this.K) != null && pubVar2.getVisibility() == 0) || ((pubVar3 = this.R) != null && pubVar3.getVisibility() == 0))) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    pubVar21.u(M08, str6, false, 2131232185, z13);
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
            String M09 = fi6.M0(i8, str);
            pub pubVar24 = this.O;
            String M010 = fi6.M0(2131752188, "ChatHistoryShort");
            if (this.R != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            pubVar24.u(M010, M09, z2, 2131232122, z11);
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
                        this.O.setTranslationY((-pubVar.getHeight()) / 2.0f);
                    }
                    this.O.setVisibility(0);
                    for (int i16 = 0; i16 < arrayList.size(); i16++) {
                        ((View) arrayList.get(i16)).setTranslationY((1.0f - this.O.getAlpha()) * (-this.O.getHeight()));
                    }
                    pub pubVar25 = this.O;
                    if (z2) {
                        float alpha = pubVar25.getAlpha();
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
                        pubVar25.setAlpha(f);
                        pub pubVar26 = this.O;
                        float f5 = (-pubVar26.getHeight()) / 2.0f;
                        if (z12) {
                            f2 = 0.0f;
                        } else {
                            f2 = 1.0f;
                        }
                        pubVar26.setTranslationY(f5 * f2);
                        pub pubVar27 = this.O;
                        if (!z12) {
                            f4 = 0.0f;
                        }
                        pubVar27.setScaleY((f4 * 0.8f) + 0.2f);
                        pub pubVar28 = this.O;
                        if (z12) {
                            i9 = 0;
                        } else {
                            i9 = 8;
                        }
                        pubVar28.setVisibility(i9);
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
                pub pubVar29 = this.V;
                if (pubVar29 != null) {
                    if (pubVar29.getParent() == null) {
                        i = 0;
                        this.S.addView(this.V, this.S.indexOfChild(this.U) + 1, x2f.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    pub pubVar30 = this.V;
                    if (this.y0.requests_pending > 0) {
                        i7 = i;
                    } else {
                        i7 = 8;
                    }
                    pubVar30.setVisibility(i7);
                } else {
                    i = 0;
                }
                if (this.J0 && !bf2.Y(this.x0)) {
                    pub pubVar31 = this.U;
                    String M011 = fi6.M0(2131752249, "ChannelSubscribers");
                    Object[] objArr = new Object[1];
                    objArr[i] = Integer.valueOf(this.y0.participants_count);
                    pubVar31.u(M011, String.format("%d", objArr), false, 2131232185, true);
                    pub pubVar32 = this.Y;
                    CharSequence M012 = fi6.M0(2131752421, null);
                    TLRPC.ChatFull chatFull5 = this.y0;
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = Integer.valueOf(Math.max(chatFull5.banned_count, chatFull5.kicked_count));
                    CharSequence format2 = String.format("%d", objArr2);
                    pub pubVar33 = this.Z;
                    if (pubVar33 != null && pubVar33.getVisibility() == 0) {
                        z10 = 1;
                    } else {
                        z10 = i;
                    }
                    pubVar32.u(M012, format2, false, 2131232425, z10);
                    z3 = z2;
                } else {
                    boolean T = bf2.T(this.x0);
                    pub pubVar34 = this.U;
                    if (T) {
                        CharSequence M013 = fi6.M0(2131752343, "ChannelMembers");
                        Object[] objArr3 = new Object[1];
                        objArr3[i] = Integer.valueOf(this.y0.participants_count);
                        pubVar34.u(M013, String.format("%d", objArr3), false, 2131232185, true);
                    } else {
                        CharSequence M014 = fi6.M0(2131752343, "ChannelMembers");
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(this.y0.participants.participants.size());
                        CharSequence format3 = String.format("%d", objArr4);
                        if (this.V.getVisibility() == 0) {
                            z7 = 1;
                        } else {
                            z7 = i;
                        }
                        pubVar34.u(M014, format3, false, 2131232185, z7);
                    }
                    TLRPC.Chat chat = this.x0;
                    if (chat.gigagroup && !bf2.Y(chat)) {
                        pub pubVar35 = this.Y;
                        CharSequence M015 = fi6.M0(2131752421, null);
                        TLRPC.ChatFull chatFull6 = this.y0;
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(Math.max(chatFull6.banned_count, chatFull6.kicked_count));
                        CharSequence format4 = String.format("%d", objArr5);
                        pub pubVar36 = this.Z;
                        if (pubVar36 != null && pubVar36.getVisibility() == 0) {
                            z9 = 1;
                        } else {
                            z9 = i;
                        }
                        pubVar35.u(M015, format4, false, 2131232425, z9);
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
                        pub pubVar37 = this.Y;
                        String M016 = fi6.M0(2131752297, null);
                        Integer valueOf = Integer.valueOf(i4);
                        Integer valueOf2 = Integer.valueOf(i5);
                        Object[] objArr6 = new Object[2];
                        objArr6[i] = valueOf;
                        objArr6[1] = valueOf2;
                        pubVar37.u(M016, String.format("%d/%d", objArr6), z2, 2131232286, true);
                        z3 = z2;
                    }
                    pub pubVar38 = this.V;
                    if (pubVar38 != null) {
                        CharSequence M017 = fi6.M0(2131748353, "MemberRequests");
                        Object[] objArr7 = new Object[1];
                        objArr7[i] = Integer.valueOf(this.y0.requests_pending);
                        CharSequence format5 = String.format("%d", objArr7);
                        pub pubVar39 = this.Z;
                        if (pubVar39 != null && pubVar39.getVisibility() == 0) {
                            z8 = 1;
                        } else {
                            z8 = i;
                        }
                        pubVar38.u(M017, format5, false, 2131232350, z8);
                    }
                }
                pub pubVar40 = this.X;
                String M018 = fi6.M0(2131752486, "ChannelAdministrators");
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
                pubVar40.u(M018, String.format("%d", objArr8), false, 2131232059, true);
            } else {
                z3 = z2;
                i = 0;
                if (this.J0 && !bf2.Y(this.x0)) {
                    this.U.o(2131232185, fi6.M0(2131752249, "ChannelSubscribers"), true);
                    pub pubVar41 = this.Y;
                    String M019 = fi6.M0(2131752421, null);
                    pub pubVar42 = this.Z;
                    if (pubVar42 != null && pubVar42.getVisibility() == 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    pubVar41.o(2131232100, M019, z6);
                } else {
                    pub pubVar43 = this.U;
                    String M020 = fi6.M0(2131752343, "ChannelMembers");
                    pub pubVar44 = this.Z;
                    if (pubVar44 != null && pubVar44.getVisibility() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    pubVar43.o(2131232185, M020, z4);
                    boolean z23 = this.x0.gigagroup;
                    pub pubVar45 = this.Y;
                    if (z23) {
                        String M021 = fi6.M0(2131752421, null);
                        pub pubVar46 = this.Z;
                        if (pubVar46 != null && pubVar46.getVisibility() == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        pubVar45.o(2131232100, M021, z5);
                    } else {
                        pubVar45.o(2131232286, fi6.M0(2131752297, null), true);
                    }
                }
                this.X.o(2131232059, fi6.M0(2131752486, "ChannelAdministrators"), true);
            }
            pub pubVar47 = this.P;
            if (bf2.w(1, this.x0)) {
                i2 = i;
            } else {
                i2 = 8;
            }
            pubVar47.setVisibility(i2);
            y0(z3);
            if (this.y0 != null && bf2.y(3, this.x0) && (!t0 || !this.x0.creator)) {
                int i21 = this.y0.invitesCount;
                pub pubVar48 = this.W;
                if (i21 > 0) {
                    pubVar48.u(fi6.M0(2131748861, "InviteLinks"), Integer.toString(this.y0.invitesCount), false, 2131232214, true);
                } else {
                    pubVar48.u(fi6.M0(2131748861, "InviteLinks"), "1", false, 2131232214, true);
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
        nm3 nm3Var;
        fl3 fl3Var;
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
                            ov7.e().j(gw1Var.ia);
                        }
                        if (z && !this.H0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.w0);
                            ((ActionBarLayout) getParentLayout()).b(i, new s9c(bundle));
                            i++;
                        }
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof s9c)) {
                    s9c s9cVar = (s9c) fragmentStack.get(i);
                    if (s9cVar.f() != null && s9cVar.f().id == this.w0) {
                        ((ActionBarLayout) getParentLayout()).b0(s9cVar, false);
                        i--;
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof nm3) && (nm3Var = (nm3) fragmentStack.get(i)) != null && (fl3Var = nm3Var.H3) != null && fl3Var.c()) {
                    nm3Var.H3.a();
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
            this.l0.u(fi6.M0(2131752979, null), fi6.a0(null, null, 2131752978, Integer.valueOf(i), Integer.valueOf(this.D0.usernames.size())), false, 2131232214, true);
            return;
        }
        this.l0.u(fi6.M0(2131752980, null), "t.me/" + this.D0.username, false, 2131232214, true);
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
                        str2 = fi6.M0(2131746021, null);
                    } else {
                        str2 = String.valueOf(i);
                    }
                } else {
                    int min = Math.min(getMediaDataController().n.size(), i);
                    if (min == 0) {
                        str2 = fi6.M0(2131746021, null);
                    } else {
                        str2 = fi6.a0(null, null, 2131746026, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
                    }
                }
            } else {
                str2 = fi6.M0(2131746028, null);
            }
        } else {
            String M0 = fi6.M0(2131746021, null);
            if (N0 != null && N0.paid_reactions_available) {
                str2 = "1";
            } else {
                str = M0;
                this.P.u(fi6.M0(2131746029, null), str, z, 2131232334, true);
            }
        }
        str = str2;
        this.P.u(fi6.M0(2131746029, null), str, z, 2131232334, true);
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
                this.L.u(fi6.M0(2131746738, null), g9b.c1(false, fi6.a0(null, null, 2131746712, Long.valueOf(j)), 0.66f, null), false, 2131232226, true);
                return;
            }
            this.L.u(fi6.M0(2131746738, null), fi6.M0(2131746728, null), false, 2131232226, true);
        }
    }

    @Override
    public final void U() {
    }
}
