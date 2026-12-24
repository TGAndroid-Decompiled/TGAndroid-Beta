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
import org.telegram.tlgen.TLMethod_bots_setBotInfo;
import org.telegram.tlgen.TLMethod_messages_editChatAbout;
import org.telegram.tlgen.TLMethod_messages_getExportedChatInvites;
import org.telegram.tlgen.TLMethod_photos_updateProfilePhoto;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public class eb2 extends e implements uu5, tw7 {
    public TLRPC.TL_chatAdminRights A0;
    public TLRPC.TL_chatBannedRights B0;
    public TLRPC.TL_chatBannedRights C0;
    public final long D0;
    public LinearLayout E;
    public TLRPC.User E0;
    public EditTextBoldCursor F;
    public TLRPC.UserFull F0;
    public LinearLayout G;
    public boolean G0;
    public aoa H;
    public boolean H0;
    public gxb I;
    public boolean I0;
    public gxb J;
    public boolean J0;
    public gxb K;
    public boolean K0;
    public gxb L;
    public boolean L0;
    public gxb M;
    public TLRPC.ChatReactions M0;
    public sd8 N;
    public TL_stories.TL_premium_boostsStatus N0;
    public gxb O;
    public boolean O0;
    public gxb P;
    public boolean P0;
    public gxb Q;
    public boolean Q0;
    public wxb R;
    public final ArrayList R0;
    public gxb S;
    public final ab2 S0;
    public LinearLayout T;
    public cd9 T0;
    public LinearLayout U;
    public ValueAnimator U0;
    public gxb V;
    public gxb W;
    public gxb X;
    public gxb Y;
    public gxb Z;
    public gxa a;
    public gxb a0;
    public de b;
    public gxb b0;
    public UndoView c;
    public gxb c0;
    public LinearLayout d;
    public bb2 d0;
    public vc0 e;
    public FrameLayout e0;
    public k91 f;
    public fzb f0;
    public gxb g0;
    public AnimatorSet h;
    public gxb h0;
    public iq2 i0;
    public wxb j0;
    public gxb k0;
    public wxb l0;
    public gxb m0;
    public RadialProgressView n;
    public gxb n0;
    public gxb o0;
    public gxb p0;
    public gxb q0;
    public final ad0 r;
    public gxb r0;
    public final vu5 s;
    public gxb s0;
    public wxb t0;
    public wxb u0;
    public gxb v0;
    public nx3 w;
    public TLRPC.FileLocation w0;
    public u1 x;
    public long x0;
    public h9a y;
    public TLRPC.Chat y0;
    public TLRPC.ChatFull z0;

    public eb2(Bundle bundle) {
        super(bundle);
        int i;
        this.R0 = new ArrayList();
        this.S0 = new ab2(this);
        this.r = new ad0((k0c) null);
        this.x0 = bundle.getLong("chat_id", 0L);
        this.D0 = bundle.getLong("user_id", 0L);
        if (this.x0 != 0) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.x0));
            if (M0 != null && bf2.V(M0)) {
                i = 1;
            } else {
                i = 2;
            }
            this.s = new vu5(i, true, true);
            return;
        }
        this.s = new vu5(0, false, false);
    }

    public static dxa Z(eb2 eb2Var) {
        return eb2Var.simpleActionBar;
    }

    public static dxa a0(eb2 eb2Var) {
        return eb2Var.simpleActionBar;
    }

    public static SpannableStringBuilder b0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        ij4 ij4Var = new ij4(10);
        ij4Var.a.setTypeface(bm.r1("fonts/num.otf"));
        ij4Var.f = p0c.v0(null, p0c.uk, false);
        ij4Var.n = false;
        spannableStringBuilder.setSpan(ij4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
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
    public final void I(float f) {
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
        bm.g3(new kj1(this, photoSize2, inputFile, inputFile2, videoSize, photoSize, d, str));
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.g6));
        hashSet.add(Integer.valueOf(p0c.qj));
        hashSet.add(Integer.valueOf(p0c.pj));
        hashSet.add(Integer.valueOf(p0c.oj));
        hashSet.add(Integer.valueOf(p0c.O7));
        hashSet.add(Integer.valueOf(p0c.N7));
        hashSet.add(Integer.valueOf(p0c.M7));
        hashSet.add(Integer.valueOf(p0c.L7));
        hashSet.add(Integer.valueOf(p0c.K7));
        hashSet.add(Integer.valueOf(p0c.J7));
        hashSet.add(Integer.valueOf(p0c.I7));
        hashSet.add(Integer.valueOf(p0c.D7));
        hashSet.add(Integer.valueOf(p0c.v6));
        hashSet.add(Integer.valueOf(p0c.V6));
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
    }

    public final boolean c0(boolean z) {
        nx3 nx3Var;
        EditTextBoldCursor editTextBoldCursor;
        String str;
        EditTextBoldCursor editTextBoldCursor2;
        String str2;
        String str3 = "";
        if (this.D0 != 0) {
            TLRPC.UserFull userFull = this.F0;
            if (userFull != null && (str2 = userFull.about) != null) {
                str3 = str2;
            }
            nx3 nx3Var2 = this.w;
            if ((nx3Var2 != null && !this.E0.first_name.equals(nx3Var2.getText().toString())) || ((editTextBoldCursor2 = this.F) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = wi6.M0(2131743203, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = wi6.M0(2131752958, null);
                    alertDialog$Builder.j(wi6.M0(2131754201, null), new xa2(this, (byte) 0));
                    alertDialog$Builder.g(wi6.M0(2131747173, null), new xa2(this, (byte) 1));
                    showDialog(deVar);
                    return false;
                }
                return false;
            }
            return true;
        }
        TLRPC.ChatFull chatFull = this.z0;
        if (chatFull != null && (str = chatFull.about) != null) {
            str3 = str;
        }
        if ((chatFull != null && bf2.T(this.y0) && this.z0.hidden_prehistory != this.L0) || (((nx3Var = this.w) != null && !this.y0.title.equals(nx3Var.getText().toString())) || (((editTextBoldCursor = this.F) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.G0 != this.y0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = wi6.M0(2131743203, "UserRestrictionsApplyChanges");
                de deVar2 = alertDialog$Builder2.a;
                deVar2.S = M02;
                if (this.K0) {
                    deVar2.U = wi6.M0(2131752262, "ChannelSettingsChangedAlert");
                } else {
                    deVar2.U = wi6.M0(2131749073, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(wi6.M0(2131754201, "ApplyTheme"), new xa2(this, (byte) 2));
                alertDialog$Builder2.g(wi6.M0(2131747173, "PassportDiscard"), new xa2(this, (byte) 3));
                showDialog(deVar2);
            }
            return false;
        }
        return true;
    }

    @Override
    public final android.view.View createView(android.content.Context r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eb2.createView(android.content.Context):android.view.View");
    }

    @Override
    public final boolean d() {
        return true;
    }

    public final void d0() {
        String str;
        if (this.g0 == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) getMessagesController().J2.f(-this.x0);
        if (arrayList != null && !arrayList.isEmpty()) {
            fc7 fc7Var = (fc7) o40.h(1, arrayList);
            if (!TextUtils.isEmpty(fc7Var.z)) {
                str = fc7Var.z.toString();
            } else if (!TextUtils.isEmpty(fc7Var.v)) {
                str = fc7Var.v.toString();
            } else {
                str = "";
            }
        } else {
            str = null;
        }
        TLRPC.ChatFull chatFull = this.z0;
        if (chatFull != null && !chatFull.has_welcome_messages && str == null) {
            str = wi6.M0(2131742266, null);
        }
        this.g0.u(wi6.M0(2131742272, null), str, false, 2131231938, true);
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

    public final void f0() {
        fj1 fj1Var = new fj1(-this.y0.id);
        fj1Var.m0 = this;
        presentFragment(fj1Var);
        pk7.u1(this.currentAccount).a4.edit().putInt("boostingappearance", pk7.u1(this.currentAccount).a4.getInt("boostingappearance", 0) + 1).apply();
    }

    public final void g0(de deVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, long j, fi1 fi1Var) {
        deVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        qb6 qb6Var = new qb6(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        qb6Var.n1(fi1Var);
        qb6Var.m1(tL_premium_boostsStatus, true);
        qb6Var.o1(j);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            qb6Var.H2 = new dz1(this, M0, (byte) 23);
        }
        showDialog(qb6Var);
    }

    @Override
    public final rn8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override
    public final h9a getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        bb2 bb2Var = this.d0;
        int i = p0c.c6;
        arrayList.add(new t1c(bb2Var, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.d0, 4, new Class[]{gxb.class}, new String[]{"textView"}, (Drawable[]) null, (s1c) null, p0c.o6));
        arrayList.add(new t1c(this.d0, 0, new Class[]{gxb.class}, new String[]{"imageView"}, (Drawable[]) null, (s1c) null, p0c.p6));
        arrayList.add(new t1c(this.V, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.Y, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.X, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        gxb gxbVar = this.W;
        if (gxbVar != null) {
            arrayList.add(new t1c(gxbVar, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        }
        arrayList.add(new t1c(this.Z, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.a0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.J, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.P, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.I, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.e6));
        arrayList.add(new t1c(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.f6));
        LinearLayout linearLayout = this.E;
        int i2 = p0c.X5;
        arrayList.add(new t1c(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(this.G, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(this.e0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(this.T, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(this.f0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.f0, 4, new Class[]{fzb.class}, new String[]{"textView"}, (Drawable[]) null, (s1c) null, p0c.j7));
        arrayList.add(new t1c((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.Q, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        gxb gxbVar2 = this.M;
        if (gxbVar2 != null) {
            arrayList.add(new t1c(gxbVar2, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        }
        gxb gxbVar3 = this.c0;
        if (gxbVar3 != null) {
            arrayList.add(new t1c(gxbVar3, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        }
        return arrayList;
    }

    public final void h0(FrameLayout frameLayout, View view) {
        SpannableStringBuilder W2;
        if (!this.H0) {
            TLRPC.ChatFull chatFull = this.z0;
            if (chatFull != null && chatFull.linked_chat_id != 0) {
                W2 = bm.W2(wi6.M0(2131752237, "ChannelTopicsDiscussionForbidden"));
            } else {
                W2 = bm.W2(wi6.G(getMessagesController().n4.D1.f(), "ChannelTopicsForbidden", new Object[0]));
            }
            j41.b0(this).Q(2131624294, 36, W2).j();
            try {
                frameLayout.performHapticFeedback(3);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        ?? eVar = new e(null);
        eVar.a = -this.x0;
        eVar.setResourceProvider(this.resourceProvider);
        boolean z = this.G0;
        boolean z2 = this.I0;
        boolean z3 = this.J0;
        xp0 xp0Var = new xp0(this, view, (byte) 1);
        eVar.c = z;
        eVar.d = z2;
        eVar.e = z3;
        eVar.h = xp0Var;
        presentFragment((e) eVar);
    }

    public final void i0() {
        int i = this.currentAccount;
        TL_bots.BotVerifierSettings botVerifierSettings = this.F0.bot_info.verifier_settings;
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        Bundle j = ho4.j(16, "onlySelect", "dialogsType", true);
        j.putBoolean("resetDelegate", false);
        om3 om3Var = new om3(j);
        om3Var.setCurrentAccount(i);
        om3Var.E2 = new ag(om3Var, i, this.D0, botVerifierSettings);
        T.presentFragment(om3Var);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(long j, long j2) {
        pk7.u1(this.currentAccount).a3(j, j2, true, false, new ka2(this, (byte) 1));
    }

    public final void k0() {
        this.Q0 = true;
        xw7 f = xw7.f(this.currentAccount);
        int i = pk7.w5;
        f.k(2, 2);
    }

    public final void l0() {
        this.w0 = null;
        long j = this.D0;
        if (j == 0) {
            pk7.u1(this.currentAccount).z(this.x0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            TLMethod_photos_updateProfilePhoto tLMethod_photos_updateProfilePhoto = new TLMethod_photos_updateProfilePhoto();
            tLMethod_photos_updateProfilePhoto.bot = getMessagesController().q1(j);
            tLMethod_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
            getConnectionsManager().sendRequest(tLMethod_photos_updateProfilePhoto, new wa2(this, (byte) 2));
        }
        t0(false, true);
        vc0 vc0Var = this.e;
        Object obj = this.E0;
        if (obj == null) {
            obj = this.y0;
        }
        vc0Var.n(null, null, this.r, obj);
        this.T0.I(0);
        this.d0.e.d();
    }

    public final void m0() {
        TLMethod_messages_getExportedChatInvites tLMethod_messages_getExportedChatInvites = new TLMethod_messages_getExportedChatInvites();
        tLMethod_messages_getExportedChatInvites.peer = getMessagesController().l1(-this.x0);
        tLMethod_messages_getExportedChatInvites.admin_id = getMessagesController().s1(getUserConfig().f());
        tLMethod_messages_getExportedChatInvites.limit = 0;
        getConnectionsManager().sendRequest(tLMethod_messages_getExportedChatInvites, new wa2(this, (byte) 0));
    }

    public final void n0() {
        boolean z;
        if (this.w0 != null) {
            z = true;
        } else {
            z = false;
        }
        this.s.n(z, new ya2(this, (byte) 0), new o1(this, (byte) 18), 0);
        this.T0.I(0);
        this.T0.L(43);
        this.d0.e.d();
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.s.h(i, i2, intent);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        nx3 nx3Var = this.w;
        if (nx3Var != null && nx3Var.e) {
            if (z) {
                nx3Var.m(true);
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
        vu5 vu5Var = this.s;
        if (vu5Var != null) {
            vu5Var.c();
        }
        if (this.y0 != null) {
            getNotificationCenter().n(this, xw7.V);
            getNotificationCenter().n(this, xw7.z5);
            getNotificationCenter().n(this, xw7.f5);
            getNotificationCenter().n(this, xw7.S3);
        } else {
            getNotificationCenter().n(this, xw7.G0);
            if (this.E0.bot) {
                getNotificationCenter().n(this, xw7.I3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, xw7.A1);
        getNotificationCenter().n(this, xw7.d1);
        nx3 nx3Var = this.w;
        if (nx3Var != null) {
            nx3Var.q();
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
        ArrayList arrayList = this.R0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((qm) obj).n(null);
        }
        nx3 nx3Var = this.w;
        if (nx3Var != null) {
            nx3Var.u();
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
        nx3 nx3Var = this.w;
        if (nx3Var != null) {
            nx3Var.v();
            this.w.getEditText().requestFocus();
        }
        u0();
        bm.Z2(getParentActivity(), this.classGuid);
        v0(true, true);
        this.s.k();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.F;
            if (editTextBoldCursor != null) {
                r1c.l(editTextBoldCursor, 30, p0c.A6, null);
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
        nx3 nx3Var;
        boolean z;
        boolean z2;
        String str;
        String str2;
        if (!this.P0 && (nx3Var = this.w) != null) {
            if (nx3Var.a.length() == 0) {
                Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                bm.D3(this.w);
                return;
            }
            boolean z3 = true;
            this.P0 = true;
            String str3 = "";
            if (this.E0 != null) {
                TLMethod_bots_setBotInfo tLMethod_bots_setBotInfo = new TLMethod_bots_setBotInfo();
                tLMethod_bots_setBotInfo.bot = getMessagesController().s1(this.E0);
                tLMethod_bots_setBotInfo.lang_code = "";
                if (!this.E0.first_name.equals(this.w.getText().toString())) {
                    tLMethod_bots_setBotInfo.name = this.w.getText().toString();
                }
                TLRPC.UserFull userFull = this.F0;
                if (userFull != null && (str2 = userFull.about) != null) {
                    str3 = str2;
                }
                EditTextBoldCursor editTextBoldCursor = this.F;
                if (editTextBoldCursor != null && !str3.equals(editTextBoldCursor.getText().toString())) {
                    tLMethod_bots_setBotInfo.about = this.F.getText().toString();
                }
                this.b = new de(3, null, getParentActivity());
                this.b.setOnCancelListener(new lu0(this, getConnectionsManager().sendRequest(tLMethod_bots_setBotInfo, new km(this, tLMethod_bots_setBotInfo, (byte) 20)), (byte) 4));
                this.b.show();
            } else if (!bf2.T(this.y0) && (!this.L0 || this.G0)) {
                getMessagesController().R(getParentActivity(), this.x0, this, new xa2(this, (byte) 6), null);
            } else {
                if (this.z0 != null && bf2.T(this.y0)) {
                    TLRPC.ChatFull chatFull = this.z0;
                    boolean z4 = chatFull.hidden_prehistory;
                    boolean z5 = this.L0;
                    if (z4 != z5) {
                        chatFull.hidden_prehistory = z5;
                        getMessagesController().s5(this.x0, this.L0);
                    }
                }
                if (this.s.g()) {
                    this.O0 = true;
                    de deVar = new de(3, null, getParentActivity());
                    this.b = deVar;
                    deVar.setOnCancelListener(new ht0(this, (byte) 6));
                    this.b.show();
                    return;
                }
                if (!this.y0.title.equals(this.w.getText().toString())) {
                    getMessagesController().A(this.x0, this.w.getText().toString(), null);
                }
                TLRPC.ChatFull chatFull2 = this.z0;
                if (chatFull2 != null && (str = chatFull2.about) != null) {
                    str3 = str;
                }
                EditTextBoldCursor editTextBoldCursor2 = this.F;
                if (editTextBoldCursor2 != null && !str3.equals(editTextBoldCursor2.getText().toString())) {
                    pk7 messagesController = getMessagesController();
                    long j = this.x0;
                    String obj = this.F.getText().toString();
                    TLRPC.ChatFull chatFull3 = this.z0;
                    messagesController.getClass();
                    TLMethod_messages_editChatAbout tLMethod_messages_editChatAbout = new TLMethod_messages_editChatAbout();
                    tLMethod_messages_editChatAbout.peer = messagesController.l1(-j);
                    tLMethod_messages_editChatAbout.about = obj;
                    messagesController.getConnectionsManager().sendRequest(tLMethod_messages_editChatAbout, new jd5(messagesController, chatFull3, obj, (byte) 23), 64);
                }
                boolean z6 = this.G0;
                TLRPC.Chat chat = this.y0;
                boolean z7 = chat.forum;
                if (z6 != z7 || this.I0 != chat.forum_tabs || this.J0 != chat.forum_sidebar) {
                    if (this.I0 != chat.forum_tabs) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.J0 != chat.forum_sidebar) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z6 == z7) {
                        z3 = false;
                    }
                    getMessagesController().r5(this.x0, this.G0, this.I0, this.J0);
                    if (this.G0 && !this.I0 && (z3 || z)) {
                        List fragmentStack = getParentLayout().getFragmentStack();
                        for (int i = 0; i < fragmentStack.size(); i++) {
                            if ((fragmentStack.get(i) instanceof zv1) && ((zv1) fragmentStack.get(i)).getArguments().getLong("chat_id") == this.x0) {
                                ((ActionBarLayout) getParentLayout()).Z(i);
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", this.x0);
                                tr5 parentLayout = getParentLayout();
                                HashSet hashSet = scc.s1;
                                ((ActionBarLayout) parentLayout).b(i, scc.G0(getMessagesController(), getMessagesStorage(), bundle));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eb2.q0():void");
    }

    public final void r0(TLRPC.ChatFull chatFull) {
        boolean z;
        qm qmVar;
        this.z0 = chatFull;
        if (chatFull != null) {
            TLRPC.Chat chat = this.y0;
            if (chat == null) {
                chat = getMessagesController().M0(Long.valueOf(this.x0));
                this.y0 = chat;
            }
            if (bf2.T(chat) && !this.z0.hidden_prehistory) {
                z = false;
            } else {
                z = true;
            }
            this.L0 = z;
            this.M0 = this.z0.available_reactions;
            this.R0.clear();
            ArrayList arrayList = this.R0;
            TLRPC.Chat chat2 = this.y0;
            TLRPC.ChatFull chatFull2 = this.z0;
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
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) uz6.e0(znc.t0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (tL_availableReaction != null) {
                                qmVar = qm.l(znc.t0, qm.f(), tL_availableReaction.activate_animation);
                            }
                        } else if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                            qmVar = qm.m(znc.t0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, qm.f());
                        } else {
                            qmVar = null;
                        }
                        if (qmVar != null) {
                            arrayList2.add(qmVar);
                            qmVar.a(null);
                        }
                    }
                } else if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                    ArrayList arrayList4 = uz6.e0(znc.t0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction2 != null) {
                            qm l = qm.l(znc.t0, qm.f(), tL_availableReaction2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.b0 != null && getMessagesController().n4.R2.f && bf2.V(this.y0)) {
                this.b0.setVisibility(0);
            }
        }
        d0();
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        vu5 vu5Var = this.s;
        if (vu5Var != null) {
            vu5Var.f = bundle.getString("path");
        }
    }

    public final void s0(TLRPC.UserFull userFull) {
        TL_bots.BotInfo botInfo;
        int i;
        TL_bots.BotInfo botInfo2;
        boolean z;
        TL_payments.starRefProgram starrefprogram;
        String format;
        TLRPC.User Z1;
        this.F0 = userFull;
        if (userFull != null) {
            if (this.E0 == null) {
                long j = this.D0;
                if (j == 0) {
                    Z1 = null;
                } else {
                    Z1 = getMessagesController().Z1(Long.valueOf(j));
                }
                this.E0 = Z1;
            }
            gxb gxbVar = this.p0;
            int i2 = 0;
            if (gxbVar != null) {
                if (this.F0 == null) {
                    z = true;
                } else {
                    z = false;
                }
                gxbVar.h(45, z, true);
                TLRPC.UserFull userFull2 = this.F0;
                if (userFull2 != null) {
                    gxb gxbVar2 = this.p0;
                    if (userFull2.starref_program == null) {
                        format = wi6.M0(2131754330, null);
                    } else {
                        format = String.format(Locale.US, "%.1f%%", Float.valueOf(starrefprogram.commission_permille / 10.0f));
                    }
                    gxbVar2.w(format, false);
                }
            }
            gxb gxbVar3 = this.v0;
            if (gxbVar3 != null) {
                TLRPC.UserFull userFull3 = this.F0;
                if (userFull3 != null && (botInfo2 = userFull3.bot_info) != null && botInfo2.verifier_settings != null) {
                    i = 0;
                } else {
                    i = 8;
                }
                gxbVar3.setVisibility(i);
            }
            wxb wxbVar = this.u0;
            if (wxbVar != null) {
                TLRPC.UserFull userFull4 = this.F0;
                if (userFull4 == null || (botInfo = userFull4.bot_info) == null || botInfo.verifier_settings == null) {
                    i2 = 8;
                }
                wxbVar.setVisibility(i2);
            }
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        vu5 vu5Var = this.s;
        if (vu5Var != null && (str = vu5Var.f) != null) {
            bundle.putString("path", str);
        }
        nx3 nx3Var = this.w;
        if (nx3Var != null) {
            String obj = nx3Var.getText().toString();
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
            this.h.addListener(new a8((byte) 15, this, z));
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
        gxb gxbVar;
        gxb gxbVar2;
        boolean z;
        ie8 ie8Var;
        int u0;
        boolean o;
        int i;
        ArrayList<Integer> arrayList;
        int i2;
        int i3;
        sd8 sd8Var = this.N;
        if (sd8Var != null) {
            TLRPC.Chat chat = this.y0;
            gxb gxbVar3 = this.P;
            if ((gxbVar3 != null && gxbVar3.getVisibility() == 0) || (((gxbVar = this.S) != null && gxbVar.getVisibility() == 0) || ((bf2.n0(this.y0) && bf2.N(this.y0)) || ((gxbVar2 = this.O) != null && gxbVar2.getVisibility() == 0)))) {
                z = true;
            } else {
                z = false;
            }
            Paint paint = sd8Var.n;
            int i4 = sd8Var.a;
            k0c k0cVar = sd8Var.d;
            if (chat != null) {
                sd8Var.w = z;
                fk7 fk7Var = null;
                sd8Var.r = new dxb(sy3.m(chat.title, p0c.i2.getFontMetricsInt(), false, null, 0), 13.0f, bm.o());
                ie8 ie8Var2 = sd8Var.x;
                if (ie8Var2 != null) {
                    ie8Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = chat.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i5 = ie8.j;
                    int i6 = tL_emojiStatusCollectible.center_color | (-16777216);
                    ie8Var = new ie8(i6, i6, i6, tL_emojiStatusCollectible.document_id);
                    sd8Var.x = ie8Var;
                } else {
                    if (bf2.I(chat) >= 0) {
                        ie8 c = ie8.c(i4, bf2.I(chat));
                        c.a = bm.M(11.0f);
                        c.d();
                        ie8Var = c;
                    } else {
                        ie8Var = null;
                    }
                    sd8Var.x = ie8Var;
                }
                if (ie8Var != null) {
                    ie8Var.e(sd8Var);
                }
                TLRPC.PeerColor peerColor = chat.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    if (k0cVar != null) {
                        o = k0cVar.a();
                    } else {
                        o = p0c.I.o();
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
                    sd8Var.r.m(i);
                    paint.setColor(p0c.p1(0.1f, i));
                    ie8 ie8Var3 = new ie8(intValue, i2, i3, tL_peerColorCollectible.gift_emoji_id);
                    ie8Var3.a = bm.M(11.0f);
                    ie8Var3.d();
                    sd8Var.y = ie8Var3;
                    ie8Var3.e(sd8Var);
                    return;
                }
                int F = bf2.F(chat);
                if (F < 7) {
                    int i7 = p0c.l8[F];
                    sd8Var.s = i7;
                    u0 = p0c.u0(i7, k0cVar);
                } else {
                    gk7 gk7Var = pk7.u1(znc.t0).H3;
                    if (gk7Var != null) {
                        fk7Var = gk7Var.d(F);
                    }
                    if (fk7Var != null) {
                        sd8Var.s = -1;
                        u0 = fk7Var.f();
                    } else {
                        int i8 = p0c.l8[0];
                        sd8Var.s = i8;
                        u0 = p0c.u0(i8, k0cVar);
                    }
                }
                sd8Var.r.m(u0);
                paint.setColor(p0c.p1(0.1f, u0));
                ie8 a = ie8.a(i4, F);
                a.a = bm.M(11.0f);
                a.d();
                sd8Var.y = a;
                a.e(sd8Var);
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
        gxb gxbVar;
        TLRPC.ChatFull chatFull;
        String str2;
        int i10;
        String M0;
        gxb gxbVar2;
        gxb gxbVar3;
        boolean z13;
        gxb gxbVar4;
        gxb gxbVar5;
        boolean z14;
        String str3;
        int i11;
        String format;
        gxb gxbVar6;
        gxb gxbVar7;
        boolean z15;
        boolean z16;
        boolean z17;
        int i12;
        int i13;
        gxb gxbVar8;
        gxb gxbVar9;
        gxb gxbVar10;
        TLRPC.Chat M02;
        if (z && (M02 = getMessagesController().M0(Long.valueOf(this.x0))) != null) {
            this.y0 = M02;
        }
        boolean t0 = bf2.t0(this.y0);
        wxb wxbVar = this.R;
        if (wxbVar != null) {
            if (this.J == null && this.K == null && (((gxbVar8 = this.L) == null || gxbVar8.getVisibility() != 0) && (((gxbVar9 = this.P) == null || gxbVar9.getVisibility() != 0) && ((gxbVar10 = this.I) == null || gxbVar10.getVisibility() != 0)))) {
                i13 = 8;
            } else {
                i13 = 0;
            }
            wxbVar.setVisibility(i13);
        }
        gxb gxbVar11 = this.a0;
        if (gxbVar11 != null) {
            if (bf2.T(this.y0)) {
                i12 = 0;
            } else {
                i12 = 8;
            }
            gxbVar11.setVisibility(i12);
        }
        gxb gxbVar12 = this.L;
        if (gxbVar12 != null) {
            TLRPC.ChatFull chatFull2 = this.z0;
            if (chatFull2 != null && (this.K0 || chatFull2.linked_chat_id != 0)) {
                gxbVar12.setVisibility(0);
                if (this.z0.linked_chat_id == 0) {
                    this.L.u(wi6.M0(2131751345, "Discussion"), wi6.M0(2131751337, "DiscussionInfoShort"), false, 2131232126, true);
                } else {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(this.z0.linked_chat_id));
                    if (M03 == null) {
                        this.L.setVisibility(8);
                    } else if (this.K0) {
                        String K = bf2.K(M03, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        gxb gxbVar13 = this.L;
                        if (isEmpty) {
                            gxbVar13.u(wi6.M0(2131751345, "Discussion"), M03.title, false, 2131232126, true);
                        } else {
                            gxbVar13.u(wi6.M0(2131751345, "Discussion"), o40.j("@", K), false, 2131232126, true);
                        }
                    } else {
                        String K2 = bf2.K(M03, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        gxb gxbVar14 = this.L;
                        if (isEmpty2) {
                            String M04 = wi6.M0(2131748552, "LinkedChannel");
                            String str4 = M03.title;
                            gxb gxbVar15 = this.S;
                            if (gxbVar15 != null && gxbVar15.getVisibility() == 0) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            gxbVar14.u(M04, str4, false, 2131232102, z17);
                        } else {
                            String M05 = wi6.M0(2131748552, "LinkedChannel");
                            String j = o40.j("@", K2);
                            gxb gxbVar16 = this.S;
                            if (gxbVar16 != null && gxbVar16.getVisibility() == 0) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            gxbVar14.u(M05, j, false, 2131232102, z16);
                        }
                    }
                }
            } else {
                gxbVar12.setVisibility(8);
            }
        }
        gxb gxbVar17 = this.I;
        if (gxbVar17 != null) {
            TLRPC.ChatFull chatFull3 = this.z0;
            if (chatFull3 != null && chatFull3.can_set_location) {
                gxbVar17.setVisibility(0);
                TLRPC.ChannelLocation channelLocation = this.z0.location;
                boolean z18 = channelLocation instanceof TLRPC.TL_channelLocation;
                gxb gxbVar18 = this.I;
                if (z18) {
                    gxbVar18.q(wi6.M0(2131753946, "AttachLocation"), ((TLRPC.TL_channelLocation) channelLocation).address, z2, true);
                } else {
                    gxbVar18.q(wi6.M0(2131753946, "AttachLocation"), "Unknown address", z2, true);
                }
            } else {
                gxbVar17.setVisibility(8);
            }
        }
        if (this.J != null) {
            TLRPC.ChatFull chatFull4 = this.z0;
            if (chatFull4 != null && (chatFull4.location instanceof TLRPC.TL_channelLocation)) {
                if (!t0) {
                    format = wi6.M0(2131743406, "TypeLocationGroupEdit");
                } else {
                    format = String.format(o40.l(new StringBuilder("https://"), getMessagesController().P2, "/%s"), bf2.K(this.y0, false));
                }
                String str5 = format;
                gxb gxbVar19 = this.J;
                String M06 = wi6.M0(2131743407, "TypeLocationGroup");
                gxb gxbVar20 = this.P;
                if ((gxbVar20 != null && gxbVar20.getVisibility() == 0) || (((gxbVar6 = this.L) != null && gxbVar6.getVisibility() == 0) || ((gxbVar7 = this.S) != null && gxbVar7.getVisibility() == 0))) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                gxbVar19.u(M06, str5, false, 2131232102, z15);
            } else {
                boolean z19 = this.y0.noforwards;
                if (this.K0) {
                    if (!t0) {
                        if (z19) {
                            str3 = "TypePrivateRestrictedForwards";
                            i11 = 2131743398;
                        } else {
                            str3 = "TypePrivate";
                            i11 = 2131743401;
                        }
                    } else {
                        str3 = "TypePublic";
                        i11 = 2131743397;
                    }
                    M0 = wi6.M0(i11, str3);
                } else {
                    if (!t0) {
                        if (z19) {
                            str2 = "TypePrivateGroupRestrictedForwards";
                            i10 = 2131743399;
                        } else {
                            str2 = "TypePrivateGroup";
                            i10 = 2131743400;
                        }
                    } else {
                        str2 = "TypePublicGroup";
                        i10 = 2131743396;
                    }
                    M0 = wi6.M0(i10, str2);
                }
                String str6 = M0;
                boolean z20 = this.K0;
                gxb gxbVar21 = this.J;
                if (z20) {
                    String M07 = wi6.M0(2131752233, "ChannelType");
                    gxb gxbVar22 = this.P;
                    if ((gxbVar22 != null && gxbVar22.getVisibility() == 0) || (((gxbVar4 = this.L) != null && gxbVar4.getVisibility() == 0) || ((gxbVar5 = this.S) != null && gxbVar5.getVisibility() == 0))) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    gxbVar21.u(M07, str6, false, 2131232102, z14);
                } else {
                    String M08 = wi6.M0(2131749064, "GroupType");
                    gxb gxbVar23 = this.P;
                    if ((gxbVar23 != null && gxbVar23.getVisibility() == 0) || (((gxbVar2 = this.L) != null && gxbVar2.getVisibility() == 0) || ((gxbVar3 = this.S) != null && gxbVar3.getVisibility() == 0))) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    gxbVar21.u(M08, str6, false, 2131232189, z13);
                }
            }
        }
        if (this.P != null) {
            if (this.L0 && !this.G0) {
                str = "ChatHistoryHidden";
                i8 = 2131752188;
            } else {
                str = "ChatHistoryVisible";
                i8 = 2131752184;
            }
            String M09 = wi6.M0(i8, str);
            gxb gxbVar24 = this.P;
            String M010 = wi6.M0(2131752185, "ChatHistoryShort");
            if (this.S != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            gxbVar24.u(M010, M09, z2, 2131232126, z11);
            this.P.setEnabled(!this.G0);
            if (!this.G0 && !t0 && ((chatFull = this.z0) == null || (chatFull.linked_chat_id == 0 && !(chatFull.location instanceof TLRPC.TL_channelLocation)))) {
                z12 = true;
            } else {
                z12 = false;
            }
            ValueAnimator valueAnimator = this.U0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f3 = 0.0f;
            if (this.P.getAlpha() <= 0.0f && !z12) {
                this.P.setVisibility(8);
                u0();
            } else {
                float f4 = 1.0f;
                if (this.P.getVisibility() != 0 || this.P.getAlpha() < 1.0f || !z12) {
                    ArrayList arrayList = new ArrayList();
                    int i14 = 0;
                    boolean z21 = false;
                    while (i14 < this.G.getChildCount()) {
                        LinearLayout linearLayout = this.G;
                        if (!z21) {
                            if (linearLayout.getChildAt(i14) == this.P) {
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
                    if (this.P.getVisibility() != 0) {
                        this.P.setAlpha(0.0f);
                        this.P.setTranslationY((-gxbVar.getHeight()) / 2.0f);
                    }
                    this.P.setVisibility(0);
                    for (int i16 = 0; i16 < arrayList.size(); i16++) {
                        ((View) arrayList.get(i16)).setTranslationY((1.0f - this.P.getAlpha()) * (-this.P.getHeight()));
                    }
                    gxb gxbVar25 = this.P;
                    if (z2) {
                        float alpha = gxbVar25.getAlpha();
                        if (z12) {
                            f3 = 1.0f;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f3);
                        this.U0 = ofFloat;
                        ofFloat.addUpdateListener(new fl(this, arrayList, (byte) 9));
                        this.U0.addListener(new nx(this, z12, arrayList, (byte) 2));
                        this.U0.setDuration(320L);
                        this.U0.setInterpolator(a73.h);
                        this.U0.start();
                    } else {
                        if (z12) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        gxbVar25.setAlpha(f);
                        gxb gxbVar26 = this.P;
                        float f5 = (-gxbVar26.getHeight()) / 2.0f;
                        if (z12) {
                            f2 = 0.0f;
                        } else {
                            f2 = 1.0f;
                        }
                        gxbVar26.setTranslationY(f5 * f2);
                        gxb gxbVar27 = this.P;
                        if (!z12) {
                            f4 = 0.0f;
                        }
                        gxbVar27.setScaleY((f4 * 0.8f) + 0.2f);
                        gxb gxbVar28 = this.P;
                        if (z12) {
                            i9 = 0;
                        } else {
                            i9 = 8;
                        }
                        gxbVar28.setVisibility(i9);
                        for (int i17 = 0; i17 < arrayList.size(); i17++) {
                            ((View) arrayList.get(i17)).setTranslationY(0.0f);
                        }
                        this.U0 = null;
                    }
                }
            }
        }
        if (this.V != null) {
            if (this.z0 != null) {
                gxb gxbVar29 = this.W;
                if (gxbVar29 != null) {
                    if (gxbVar29.getParent() == null) {
                        i = 0;
                        this.T.addView(this.W, this.T.indexOfChild(this.V) + 1, o6f.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    gxb gxbVar30 = this.W;
                    if (this.z0.requests_pending > 0) {
                        i7 = i;
                    } else {
                        i7 = 8;
                    }
                    gxbVar30.setVisibility(i7);
                } else {
                    i = 0;
                }
                if (this.K0 && !bf2.Y(this.y0)) {
                    gxb gxbVar31 = this.V;
                    String M011 = wi6.M0(2131752246, "ChannelSubscribers");
                    Object[] objArr = new Object[1];
                    objArr[i] = Integer.valueOf(this.z0.participants_count);
                    gxbVar31.u(M011, String.format("%d", objArr), false, 2131232189, true);
                    gxb gxbVar32 = this.Z;
                    CharSequence M012 = wi6.M0(2131752421, null);
                    TLRPC.ChatFull chatFull5 = this.z0;
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = Integer.valueOf(Math.max(chatFull5.banned_count, chatFull5.kicked_count));
                    CharSequence format2 = String.format("%d", objArr2);
                    gxb gxbVar33 = this.a0;
                    if (gxbVar33 != null && gxbVar33.getVisibility() == 0) {
                        z10 = 1;
                    } else {
                        z10 = i;
                    }
                    gxbVar32.u(M012, format2, false, 2131232429, z10);
                    z3 = z2;
                } else {
                    boolean T = bf2.T(this.y0);
                    gxb gxbVar34 = this.V;
                    if (T) {
                        CharSequence M013 = wi6.M0(2131752340, "ChannelMembers");
                        Object[] objArr3 = new Object[1];
                        objArr3[i] = Integer.valueOf(this.z0.participants_count);
                        gxbVar34.u(M013, String.format("%d", objArr3), false, 2131232189, true);
                    } else {
                        CharSequence M014 = wi6.M0(2131752340, "ChannelMembers");
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(this.z0.participants.participants.size());
                        CharSequence format3 = String.format("%d", objArr4);
                        if (this.W.getVisibility() == 0) {
                            z7 = 1;
                        } else {
                            z7 = i;
                        }
                        gxbVar34.u(M014, format3, false, 2131232189, z7);
                    }
                    TLRPC.Chat chat = this.y0;
                    if (chat.gigagroup && !bf2.Y(chat)) {
                        gxb gxbVar35 = this.Z;
                        CharSequence M015 = wi6.M0(2131752421, null);
                        TLRPC.ChatFull chatFull6 = this.z0;
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(Math.max(chatFull6.banned_count, chatFull6.kicked_count));
                        CharSequence format4 = String.format("%d", objArr5);
                        gxb gxbVar36 = this.a0;
                        if (gxbVar36 != null && gxbVar36.getVisibility() == 0) {
                            z9 = 1;
                        } else {
                            z9 = i;
                        }
                        gxbVar35.u(M015, format4, false, 2131232429, z9);
                        z3 = z2;
                    } else {
                        if (this.G0) {
                            i3 = 16;
                        } else {
                            i3 = 15;
                        }
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.y0.default_banned_rights;
                        if (tL_chatBannedRights != null) {
                            int i18 = !tL_chatBannedRights.send_plain ? 1 : 0;
                            if (!tL_chatBannedRights.edit_rank) {
                                i18++;
                            }
                            i4 = ji2.p0(tL_chatBannedRights) + i18;
                            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = this.y0.default_banned_rights;
                            if (!tL_chatBannedRights2.pin_messages) {
                                i4++;
                            }
                            if (!tL_chatBannedRights2.invite_users) {
                                i4++;
                            }
                            if (this.G0 && !tL_chatBannedRights2.manage_topics) {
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
                        gxb gxbVar37 = this.Z;
                        String M016 = wi6.M0(2131752294, null);
                        Integer valueOf = Integer.valueOf(i4);
                        Integer valueOf2 = Integer.valueOf(i5);
                        Object[] objArr6 = new Object[2];
                        objArr6[i] = valueOf;
                        objArr6[1] = valueOf2;
                        gxbVar37.u(M016, String.format("%d/%d", objArr6), z2, 2131232290, true);
                        z3 = z2;
                    }
                    gxb gxbVar38 = this.W;
                    if (gxbVar38 != null) {
                        CharSequence M017 = wi6.M0(2131748304, "MemberRequests");
                        Object[] objArr7 = new Object[1];
                        objArr7[i] = Integer.valueOf(this.z0.requests_pending);
                        CharSequence format5 = String.format("%d", objArr7);
                        gxb gxbVar39 = this.a0;
                        if (gxbVar39 != null && gxbVar39.getVisibility() == 0) {
                            z8 = 1;
                        } else {
                            z8 = i;
                        }
                        gxbVar38.u(M017, format5, false, 2131232354, z8);
                    }
                }
                gxb gxbVar40 = this.Y;
                String M018 = wi6.M0(2131752486, "ChannelAdministrators");
                boolean T2 = bf2.T(this.y0);
                TLRPC.ChatFull chatFull7 = this.z0;
                if (T2) {
                    i6 = chatFull7.admins_count;
                } else if (chatFull7 == null) {
                    i6 = 1;
                } else {
                    int size = chatFull7.participants.participants.size();
                    int i19 = i;
                    int i20 = i19;
                    while (i19 < size) {
                        TLRPC.ChatParticipant chatParticipant = this.z0.participants.participants.get(i19);
                        if ((chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) || (chatParticipant instanceof TLRPC.TL_chatParticipantCreator)) {
                            i20++;
                        }
                        i19++;
                    }
                    i6 = i20;
                }
                Object[] objArr8 = new Object[1];
                objArr8[i] = Integer.valueOf(i6);
                gxbVar40.u(M018, String.format("%d", objArr8), false, 2131232063, true);
            } else {
                z3 = z2;
                i = 0;
                if (this.K0 && !bf2.Y(this.y0)) {
                    this.V.o(2131232189, wi6.M0(2131752246, "ChannelSubscribers"), true);
                    gxb gxbVar41 = this.Z;
                    String M019 = wi6.M0(2131752421, null);
                    gxb gxbVar42 = this.a0;
                    if (gxbVar42 != null && gxbVar42.getVisibility() == 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    gxbVar41.o(2131232104, M019, z6);
                } else {
                    gxb gxbVar43 = this.V;
                    String M020 = wi6.M0(2131752340, "ChannelMembers");
                    gxb gxbVar44 = this.a0;
                    if (gxbVar44 != null && gxbVar44.getVisibility() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    gxbVar43.o(2131232189, M020, z4);
                    boolean z23 = this.y0.gigagroup;
                    gxb gxbVar45 = this.Z;
                    if (z23) {
                        String M021 = wi6.M0(2131752421, null);
                        gxb gxbVar46 = this.a0;
                        if (gxbVar46 != null && gxbVar46.getVisibility() == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        gxbVar45.o(2131232104, M021, z5);
                    } else {
                        gxbVar45.o(2131232290, wi6.M0(2131752294, null), true);
                    }
                }
                this.Y.o(2131232063, wi6.M0(2131752486, "ChannelAdministrators"), true);
            }
            gxb gxbVar47 = this.Q;
            if (bf2.w(1, this.y0)) {
                i2 = i;
            } else {
                i2 = 8;
            }
            gxbVar47.setVisibility(i2);
            y0(z3);
            if (this.z0 != null && bf2.y(3, this.y0) && (!t0 || !this.y0.creator)) {
                int i21 = this.z0.invitesCount;
                gxb gxbVar48 = this.X;
                if (i21 > 0) {
                    gxbVar48.u(wi6.M0(2131748812, "InviteLinks"), Integer.toString(this.z0.invitesCount), false, 2131232218, true);
                } else {
                    gxbVar48.u(wi6.M0(2131748812, "InviteLinks"), "1", false, 2131232218, true);
                }
            } else {
                this.X.setVisibility(8);
            }
        }
        if (this.M != null) {
            z0(null);
        }
    }

    public final void w0(boolean z) {
        om3 om3Var;
        fl3 fl3Var;
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int i = 0;
            while (i < fragmentStack.size()) {
                if (fragmentStack.get(i) instanceof zv1) {
                    zv1 zv1Var = (zv1) fragmentStack.get(i);
                    if (zv1Var.getArguments().getLong("chat_id") == this.x0) {
                        ((ActionBarLayout) getParentLayout()).b0(zv1Var, false);
                        zv1Var.clearViews();
                        if (((ActionBarLayout) getParentLayout()).b(i, zv1Var)) {
                            xw7.e().j(zv1Var.ka);
                        }
                        if (z && !this.I0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.x0);
                            ((ActionBarLayout) getParentLayout()).b(i, new scc(bundle));
                            i++;
                        }
                    }
                } else if (z && this.I0 && (fragmentStack.get(i) instanceof scc)) {
                    scc sccVar = (scc) fragmentStack.get(i);
                    if (sccVar.f() != null && sccVar.f().id == this.x0) {
                        ((ActionBarLayout) getParentLayout()).b0(sccVar, false);
                        i--;
                    }
                } else if (z && this.I0 && (fragmentStack.get(i) instanceof om3) && (om3Var = (om3) fragmentStack.get(i)) != null && (fl3Var = om3Var.H3) != null && fl3Var.c()) {
                    om3Var.H3.a();
                }
                i++;
            }
        }
    }

    @Override
    public final boolean x() {
        return false;
    }

    public final void x0() {
        if (this.m0 == null) {
            return;
        }
        if (this.E0.usernames.size() > 1) {
            ArrayList<TLRPC.TL_username> arrayList = this.E0.usernames;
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
            this.m0.u(wi6.M0(2131752979, null), wi6.a0(null, null, 2131752978, Integer.valueOf(i), Integer.valueOf(this.E0.usernames.size())), false, 2131232218, true);
            return;
        }
        this.m0.u(wi6.M0(2131752980, null), "t.me/" + this.E0.username, false, 2131232218, true);
    }

    public final void y0(boolean z) {
        String str;
        String str2;
        TLRPC.ChatFull N0 = getMessagesController().N0(this.x0);
        boolean V = bf2.V(this.y0);
        TLRPC.ChatReactions chatReactions = this.M0;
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
                        str2 = wi6.M0(2131745971, null);
                    } else {
                        str2 = String.valueOf(i);
                    }
                } else {
                    int min = Math.min(getMediaDataController().n.size(), i);
                    if (min == 0) {
                        str2 = wi6.M0(2131745971, null);
                    } else {
                        str2 = wi6.a0(null, null, 2131745976, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
                    }
                }
            } else {
                str2 = wi6.M0(2131745978, null);
            }
        } else {
            String M0 = wi6.M0(2131745971, null);
            if (N0 != null && N0.paid_reactions_available) {
                str2 = "1";
            } else {
                str = M0;
                this.Q.u(wi6.M0(2131745979, null), str, z, 2131232338, true);
            }
        }
        str = str2;
        this.Q.u(wi6.M0(2131745979, null), str, z, 2131232338, true);
    }

    public final void z0(Long l) {
        boolean z;
        TLRPC.Chat chat = this.y0;
        if (chat != null && this.M != null) {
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
                TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.y0.linked_monoforum_id));
                if (l != null) {
                    j = l.longValue();
                } else if (M0 != null) {
                    j = M0.send_paid_messages_stars;
                }
                this.M.u(wi6.M0(2131746688, null), fbb.c1(false, wi6.a0(null, null, 2131746662, Long.valueOf(j)), 0.66f, null), false, 2131232230, true);
                return;
            }
            this.M.u(wi6.M0(2131746688, null), wi6.M0(2131746678, null), false, 2131232230, true);
        }
    }

    @Override
    public final void T() {
    }
}
