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
public class cb2 extends e implements kt5, nu7 {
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
    public mka H;
    public boolean H0;
    public btb I;
    public boolean I0;
    public btb J;
    public boolean J0;
    public btb K;
    public boolean K0;
    public btb L;
    public TLRPC.ChatReactions L0;
    public va8 M;
    public TL_stories.TL_premium_boostsStatus M0;
    public btb N;
    public boolean N0;
    public btb O;
    public boolean O0;
    public btb P;
    public boolean P0;
    public rtb Q;
    public final ArrayList Q0;
    public btb R;
    public final ya2 R0;
    public LinearLayout S;
    public z99 S0;
    public LinearLayout T;
    public ValueAnimator T0;
    public btb U;
    public btb V;
    public btb W;
    public btb X;
    public btb Y;
    public btb Z;
    public tta a;
    public btb a0;
    public ce b;
    public btb b0;
    public UndoView c;
    public za2 c0;
    public LinearLayout d;
    public FrameLayout d0;
    public uc0 e;
    public avb e0;
    public k91 f;
    public btb f0;
    public btb g0;
    public AnimatorSet h;
    public yp2 h0;
    public rtb i0;
    public btb j0;
    public rtb k0;
    public btb l0;
    public btb m0;
    public RadialProgressView n;
    public btb n0;
    public btb o0;
    public btb p0;
    public btb q0;
    public final zc0 r;
    public btb r0;
    public final lt5 s;
    public rtb s0;
    public rtb t0;
    public btb u0;
    public TLRPC.FileLocation v0;
    public vw3 w;
    public long w0;
    public u1 x;
    public TLRPC.Chat x0;
    public c6a y;
    public TLRPC.ChatFull y0;
    public TLRPC.TL_chatAdminRights z0;

    public cb2(Bundle bundle) {
        super(bundle);
        int i;
        this.Q0 = new ArrayList();
        this.R0 = new ya2(this);
        this.r = new zc0((ewb) null);
        this.w0 = bundle.getLong("chat_id", 0L);
        this.C0 = bundle.getLong("user_id", 0L);
        if (this.w0 != 0) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.w0));
            if (M0 != null && ve2.V(M0)) {
                i = 1;
            } else {
                i = 2;
            }
            this.s = new lt5(i, true, true);
            return;
        }
        this.s = new lt5(0, false, false);
    }

    public static qta a0(cb2 cb2Var) {
        return cb2Var.simpleActionBar;
    }

    public static qta b0(cb2 cb2Var) {
        return cb2Var.simpleActionBar;
    }

    public static SpannableStringBuilder c0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        wi4 wi4Var = new wi4(10);
        wi4Var.a.setTypeface(am.q1("fonts/num.otf"));
        wi4Var.f = jwb.x0(null, jwb.Ak, false);
        wi4Var.n = false;
        spannableStringBuilder.setSpan(wi4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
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
        am.f3(new kj1(this, photoSize2, inputFile, inputFile2, videoSize, photoSize, d, str));
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.m6));
        hashSet.add(Integer.valueOf(jwb.wj));
        hashSet.add(Integer.valueOf(jwb.vj));
        hashSet.add(Integer.valueOf(jwb.uj));
        hashSet.add(Integer.valueOf(jwb.U7));
        hashSet.add(Integer.valueOf(jwb.T7));
        hashSet.add(Integer.valueOf(jwb.S7));
        hashSet.add(Integer.valueOf(jwb.R7));
        hashSet.add(Integer.valueOf(jwb.Q7));
        hashSet.add(Integer.valueOf(jwb.P7));
        hashSet.add(Integer.valueOf(jwb.O7));
        hashSet.add(Integer.valueOf(jwb.J7));
        hashSet.add(Integer.valueOf(jwb.B6));
        hashSet.add(Integer.valueOf(jwb.b7));
        hashSet.add(Integer.valueOf(jwb.z6));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
    }

    @Override
    public final android.view.View createView(android.content.Context r40) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cb2.createView(android.content.Context):android.view.View");
    }

    public final boolean d0(boolean z) {
        vw3 vw3Var;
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
            vw3 vw3Var2 = this.w;
            if ((vw3Var2 != null && !this.D0.first_name.equals(vw3Var2.getText().toString())) || ((editTextBoldCursor2 = this.F) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = jh6.M0(2131743300, null);
                    ce ceVar = alertDialog$Builder.a;
                    ceVar.S = M0;
                    ceVar.U = jh6.M0(2131752958, null);
                    alertDialog$Builder.j(jh6.M0(2131754201, null), new va2(this, (byte) 0));
                    alertDialog$Builder.g(jh6.M0(2131747238, null), new va2(this, (byte) 1));
                    showDialog(ceVar);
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
        if ((chatFull != null && ve2.T(this.x0) && this.y0.hidden_prehistory != this.K0) || (((vw3Var = this.w) != null && !this.x0.title.equals(vw3Var.getText().toString())) || (((editTextBoldCursor = this.F) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.F0 != this.x0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = jh6.M0(2131743300, "UserRestrictionsApplyChanges");
                ce ceVar2 = alertDialog$Builder2.a;
                ceVar2.S = M02;
                if (this.J0) {
                    ceVar2.U = jh6.M0(2131752265, "ChannelSettingsChangedAlert");
                } else {
                    ceVar2.U = jh6.M0(2131749131, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(jh6.M0(2131754201, "ApplyTheme"), new va2(this, (byte) 2));
                alertDialog$Builder2.g(jh6.M0(2131747238, "PassportDiscard"), new va2(this, (byte) 3));
                showDialog(ceVar2);
            }
            return false;
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int r13, int r14, java.lang.Object... r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cb2.didReceivedNotification(int, int, java.lang.Object[]):void");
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
            ca7 ca7Var = (ca7) j10.g(1, arrayList);
            if (!TextUtils.isEmpty(ca7Var.z)) {
                str = ca7Var.z.toString();
            } else if (!TextUtils.isEmpty(ca7Var.v)) {
                str = ca7Var.v.toString();
            } else {
                str = "";
            }
        } else {
            str = null;
        }
        TLRPC.ChatFull chatFull = this.y0;
        if (chatFull != null && !chatFull.has_welcome_messages && str == null) {
            str = jh6.M0(2131742369, null);
        }
        this.f0.u(jh6.M0(2131742375, null), str, false, 2131231934, true);
    }

    public final void g0() {
        fj1 fj1Var = new fj1(-this.x0.id);
        fj1Var.m0 = this;
        presentFragment(fj1Var);
        li7.s1(this.currentAccount).a4.edit().putInt("boostingappearance", li7.s1(this.currentAccount).a4.getInt("boostingappearance", 0) + 1).apply();
    }

    @Override
    public final vk8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override
    public final c6a getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        za2 za2Var = this.c0;
        int i = jwb.i6;
        arrayList.add(new jxb(za2Var, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.c0, 4, new Class[]{btb.class}, new String[]{"textView"}, (Drawable[]) null, (ixb) null, jwb.u6));
        arrayList.add(new jxb(this.c0, 0, new Class[]{btb.class}, new String[]{"imageView"}, (Drawable[]) null, (ixb) null, jwb.v6));
        arrayList.add(new jxb(this.U, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.X, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.W, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        btb btbVar = this.V;
        if (btbVar != null) {
            arrayList.add(new jxb(btbVar, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        }
        arrayList.add(new jxb(this.Y, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.Z, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.J, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.O, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.I, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.k6));
        arrayList.add(new jxb(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.l6));
        LinearLayout linearLayout = this.E;
        int i2 = jwb.d6;
        arrayList.add(new jxb(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i2));
        arrayList.add(new jxb(this.G, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i2));
        arrayList.add(new jxb(this.d0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i2));
        arrayList.add(new jxb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i2));
        arrayList.add(new jxb(this.S, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i2));
        arrayList.add(new jxb(this.e0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.e0, 4, new Class[]{avb.class}, new String[]{"textView"}, (Drawable[]) null, (ixb) null, jwb.p7));
        arrayList.add(new jxb((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.P, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        btb btbVar2 = this.L;
        if (btbVar2 != null) {
            arrayList.add(new jxb(btbVar2, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        }
        btb btbVar3 = this.b0;
        if (btbVar3 != null) {
            arrayList.add(new jxb(btbVar3, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        }
        return arrayList;
    }

    public final void h0(ce ceVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, long j, fi1 fi1Var) {
        ceVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        da6 da6Var = new da6(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        da6Var.m1(fi1Var);
        da6Var.l1(tL_premium_boostsStatus, true);
        da6Var.n1(j);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            da6Var.H2 = new gz1(this, M0, (byte) 25);
        }
        showDialog(da6Var);
    }

    public final void i0(FrameLayout frameLayout, View view) {
        SpannableStringBuilder V2;
        if (!this.G0) {
            TLRPC.ChatFull chatFull = this.y0;
            if (chatFull != null && chatFull.linked_chat_id != 0) {
                V2 = am.V2(jh6.M0(2131752240, "ChannelTopicsDiscussionForbidden"));
            } else {
                V2 = am.V2(jh6.G(getMessagesController().n4.y1.f(), "ChannelTopicsForbidden", new Object[0]));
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
        Bundle j = ah4.j(16, "onlySelect", "dialogsType", true);
        j.putBoolean("resetDelegate", false);
        am3 am3Var = new am3(j);
        am3Var.setCurrentAccount(i);
        am3Var.E2 = new zf(am3Var, i, this.C0, botVerifierSettings);
        S.presentFragment(am3Var);
    }

    public final void k0(long j, long j2) {
        li7.s1(this.currentAccount).Z2(j, j2, true, false, new ia2(this, (byte) 1));
    }

    public final void l0() {
        this.P0 = true;
        ru7 f = ru7.f(this.currentAccount);
        int i = li7.w5;
        f.k(2, 2);
    }

    public final void m0() {
        this.v0 = null;
        long j = this.C0;
        if (j == 0) {
            li7.s1(this.currentAccount).z(this.w0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
            tL_photos_updateProfilePhoto.bot = getMessagesController().o1(j);
            tL_photos_updateProfilePhoto.flags |= 2;
            tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
            getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new ua2(this, (byte) 2));
        }
        t0(false, true);
        uc0 uc0Var = this.e;
        Object obj = this.D0;
        if (obj == null) {
            obj = this.x0;
        }
        uc0Var.n(null, null, this.r, obj);
        this.S0.I(0);
        this.c0.e.d();
    }

    public final void n0() {
        TLRPC.TL_messages_getExportedChatInvites tL_messages_getExportedChatInvites = new TLRPC.TL_messages_getExportedChatInvites();
        tL_messages_getExportedChatInvites.peer = getMessagesController().j1(-this.w0);
        tL_messages_getExportedChatInvites.admin_id = getMessagesController().q1(getUserConfig().f());
        tL_messages_getExportedChatInvites.limit = 0;
        getConnectionsManager().sendRequest(tL_messages_getExportedChatInvites, new ua2(this, (byte) 0));
    }

    public final void o0() {
        boolean z;
        if (this.v0 != null) {
            z = true;
        } else {
            z = false;
        }
        this.s.n(z, new wa2(this, (byte) 0), new o1(this, (byte) 18), 0);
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
        vw3 vw3Var = this.w;
        if (vw3Var != null && vw3Var.e) {
            if (z) {
                vw3Var.m(true);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cb2.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        lt5 lt5Var = this.s;
        if (lt5Var != null) {
            lt5Var.c();
        }
        if (this.x0 != null) {
            getNotificationCenter().n(this, ru7.V);
            getNotificationCenter().n(this, ru7.w5);
            getNotificationCenter().n(this, ru7.c5);
            getNotificationCenter().n(this, ru7.P3);
        } else {
            getNotificationCenter().n(this, ru7.G0);
            if (this.D0.bot) {
                getNotificationCenter().n(this, ru7.F3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ru7.A1);
        getNotificationCenter().n(this, ru7.d1);
        vw3 vw3Var = this.w;
        if (vw3Var != null) {
            vw3Var.q();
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
            ((pm) obj).n(null);
        }
        vw3 vw3Var = this.w;
        if (vw3Var != null) {
            vw3Var.u();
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
        vw3 vw3Var = this.w;
        if (vw3Var != null) {
            vw3Var.v();
            this.w.getEditText().requestFocus();
        }
        u0();
        am.Y2(getParentActivity(), this.classGuid);
        v0(true, true);
        this.s.k();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.F;
            if (editTextBoldCursor != null) {
                hxb.l(editTextBoldCursor, 30, jwb.G6, null);
            }
            uc0 uc0Var = this.e;
            if (uc0Var != null) {
                uc0Var.invalidate();
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void p0() {
        vw3 vw3Var;
        boolean z;
        boolean z2;
        String str;
        String str2;
        if (!this.O0 && (vw3Var = this.w) != null) {
            if (vw3Var.a.length() == 0) {
                Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                am.C3(this.w);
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
                this.b = new ce(3, null, getParentActivity());
                this.b.setOnCancelListener(new pu0(this, getConnectionsManager().sendRequest(setbotinfo, new jm(this, setbotinfo, (byte) 20)), (byte) 4));
                this.b.show();
            } else if (!ve2.T(this.x0) && (!this.K0 || this.F0)) {
                getMessagesController().R(getParentActivity(), this.w0, this, new va2(this, (byte) 5), null);
            } else {
                if (this.y0 != null && ve2.T(this.x0)) {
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
                    ce ceVar = new ce(3, null, getParentActivity());
                    this.b = ceVar;
                    ceVar.setOnCancelListener(new lt0(this, (byte) 6));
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
                    li7 messagesController = getMessagesController();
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
                            if ((fragmentStack.get(i) instanceof hw1) && ((hw1) fragmentStack.get(i)).getArguments().getLong("chat_id") == this.w0) {
                                ((ActionBarLayout) getParentLayout()).Z(i);
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", this.w0);
                                iq5 parentLayout = getParentLayout();
                                HashSet hashSet = z7c.s1;
                                ((ActionBarLayout) parentLayout).b(i, z7c.G0(getMessagesController(), getMessagesStorage(), bundle));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cb2.q0():void");
    }

    public final void r0(TLRPC.ChatFull chatFull) {
        boolean z;
        pm pmVar;
        this.y0 = chatFull;
        if (chatFull != null) {
            TLRPC.Chat chat = this.x0;
            if (chat == null) {
                chat = getMessagesController().M0(Long.valueOf(this.w0));
                this.x0 = chat;
            }
            if (ve2.T(chat) && !this.y0.hidden_prehistory) {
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
            if (chatFull2 != null && ve2.V(chat2)) {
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
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) rx6.d0(djc.t0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (tL_availableReaction != null) {
                                pmVar = pm.l(djc.t0, pm.f(), tL_availableReaction.activate_animation);
                            }
                        } else if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                            pmVar = pm.m(djc.t0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, pm.f());
                        } else {
                            pmVar = null;
                        }
                        if (pmVar != null) {
                            arrayList2.add(pmVar);
                            pmVar.a(null);
                        }
                    }
                } else if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                    ArrayList arrayList4 = rx6.d0(djc.t0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction2 != null) {
                            pm l = pm.l(djc.t0, pm.f(), tL_availableReaction2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.a0 != null && getMessagesController().n4.M2.f && ve2.V(this.x0)) {
                this.a0.setVisibility(0);
            }
        }
        e0();
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        lt5 lt5Var = this.s;
        if (lt5Var != null) {
            lt5Var.f = bundle.getString("path");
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
            btb btbVar = this.o0;
            int i2 = 0;
            if (btbVar != null) {
                if (this.E0 == null) {
                    z = true;
                } else {
                    z = false;
                }
                btbVar.h(45, z, true);
                TLRPC.UserFull userFull2 = this.E0;
                if (userFull2 != null) {
                    btb btbVar2 = this.o0;
                    if (userFull2.starref_program == null) {
                        format = jh6.M0(2131754330, null);
                    } else {
                        format = String.format(Locale.US, "%.1f%%", Float.valueOf(starrefprogram.commission_permille / 10.0f));
                    }
                    btbVar2.w(format, false);
                }
            }
            btb btbVar3 = this.u0;
            if (btbVar3 != null) {
                TLRPC.UserFull userFull3 = this.E0;
                if (userFull3 != null && (botInfo2 = userFull3.bot_info) != null && botInfo2.verifier_settings != null) {
                    i = 0;
                } else {
                    i = 8;
                }
                btbVar3.setVisibility(i);
            }
            rtb rtbVar = this.t0;
            if (rtbVar != null) {
                TLRPC.UserFull userFull4 = this.E0;
                if (userFull4 == null || (botInfo = userFull4.bot_info) == null || botInfo.verifier_settings == null) {
                    i2 = 8;
                }
                rtbVar.setVisibility(i2);
            }
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        lt5 lt5Var = this.s;
        if (lt5Var != null && (str = lt5Var.f) != null) {
            bundle.putString("path", str);
        }
        vw3 vw3Var = this.w;
        if (vw3Var != null) {
            String obj = vw3Var.getText().toString();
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
        btb btbVar;
        btb btbVar2;
        boolean z;
        mb8 mb8Var;
        int w0;
        boolean o;
        int i;
        ArrayList<Integer> arrayList;
        int i2;
        int i3;
        va8 va8Var = this.M;
        if (va8Var != null) {
            TLRPC.Chat chat = this.x0;
            btb btbVar3 = this.O;
            if ((btbVar3 != null && btbVar3.getVisibility() == 0) || (((btbVar = this.R) != null && btbVar.getVisibility() == 0) || ((ve2.n0(this.x0) && ve2.N(this.x0)) || ((btbVar2 = this.N) != null && btbVar2.getVisibility() == 0)))) {
                z = true;
            } else {
                z = false;
            }
            Paint paint = va8Var.n;
            int i4 = va8Var.a;
            ewb ewbVar = va8Var.d;
            if (chat != null) {
                va8Var.w = z;
                ai7 ai7Var = null;
                va8Var.r = new ysb(ay3.m(chat.title, jwb.o2.getFontMetricsInt(), false, null, 0), 13.0f, am.o());
                mb8 mb8Var2 = va8Var.x;
                if (mb8Var2 != null) {
                    mb8Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = chat.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i5 = mb8.j;
                    int i6 = tL_emojiStatusCollectible.center_color | (-16777216);
                    mb8Var = new mb8(i6, i6, i6, tL_emojiStatusCollectible.document_id);
                    va8Var.x = mb8Var;
                } else {
                    if (ve2.I(chat) >= 0) {
                        mb8 c = mb8.c(i4, ve2.I(chat));
                        c.a = am.M(11.0f);
                        c.d();
                        mb8Var = c;
                    } else {
                        mb8Var = null;
                    }
                    va8Var.x = mb8Var;
                }
                if (mb8Var != null) {
                    mb8Var.e(va8Var);
                }
                TLRPC.PeerColor peerColor = chat.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    if (ewbVar != null) {
                        o = ewbVar.b();
                    } else {
                        o = jwb.I.o();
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
                    va8Var.r.m(i);
                    paint.setColor(jwb.r1(0.1f, i));
                    mb8 mb8Var3 = new mb8(intValue, i2, i3, tL_peerColorCollectible.gift_emoji_id);
                    mb8Var3.a = am.M(11.0f);
                    mb8Var3.d();
                    va8Var.y = mb8Var3;
                    mb8Var3.e(va8Var);
                    return;
                }
                int F = ve2.F(chat);
                if (F < 7) {
                    int i7 = jwb.r8[F];
                    va8Var.s = i7;
                    w0 = jwb.w0(i7, ewbVar);
                } else {
                    bi7 bi7Var = li7.s1(djc.t0).H3;
                    if (bi7Var != null) {
                        ai7Var = bi7Var.d(F);
                    }
                    if (ai7Var != null) {
                        va8Var.s = -1;
                        w0 = ai7Var.f();
                    } else {
                        int i8 = jwb.r8[0];
                        va8Var.s = i8;
                        w0 = jwb.w0(i8, ewbVar);
                    }
                }
                va8Var.r.m(w0);
                paint.setColor(jwb.r1(0.1f, w0));
                mb8 a = mb8.a(i4, F);
                a.a = am.M(11.0f);
                a.d();
                va8Var.y = a;
                a.e(va8Var);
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
        btb btbVar;
        TLRPC.ChatFull chatFull;
        String str2;
        int i10;
        String M0;
        btb btbVar2;
        btb btbVar3;
        boolean z13;
        btb btbVar4;
        btb btbVar5;
        boolean z14;
        String str3;
        int i11;
        String format;
        btb btbVar6;
        btb btbVar7;
        boolean z15;
        boolean z16;
        boolean z17;
        int i12;
        int i13;
        btb btbVar8;
        btb btbVar9;
        btb btbVar10;
        TLRPC.Chat M02;
        if (z && (M02 = getMessagesController().M0(Long.valueOf(this.w0))) != null) {
            this.x0 = M02;
        }
        boolean t0 = ve2.t0(this.x0);
        rtb rtbVar = this.Q;
        if (rtbVar != null) {
            if (this.J == null && (((btbVar8 = this.K) == null || btbVar8.getVisibility() != 0) && (((btbVar9 = this.O) == null || btbVar9.getVisibility() != 0) && ((btbVar10 = this.I) == null || btbVar10.getVisibility() != 0)))) {
                i13 = 8;
            } else {
                i13 = 0;
            }
            rtbVar.setVisibility(i13);
        }
        btb btbVar11 = this.Z;
        if (btbVar11 != null) {
            if (ve2.T(this.x0)) {
                i12 = 0;
            } else {
                i12 = 8;
            }
            btbVar11.setVisibility(i12);
        }
        btb btbVar12 = this.K;
        if (btbVar12 != null) {
            TLRPC.ChatFull chatFull2 = this.y0;
            if (chatFull2 != null && (this.J0 || chatFull2.linked_chat_id != 0)) {
                btbVar12.setVisibility(0);
                if (this.y0.linked_chat_id == 0) {
                    this.K.u(jh6.M0(2131751348, "Discussion"), jh6.M0(2131751340, "DiscussionInfoShort"), false, 2131232122, true);
                } else {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(this.y0.linked_chat_id));
                    if (M03 == null) {
                        this.K.setVisibility(8);
                    } else if (this.J0) {
                        String K = ve2.K(M03, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        btb btbVar13 = this.K;
                        if (isEmpty) {
                            btbVar13.u(jh6.M0(2131751348, "Discussion"), M03.title, false, 2131232122, true);
                        } else {
                            btbVar13.u(jh6.M0(2131751348, "Discussion"), j10.i("@", K), false, 2131232122, true);
                        }
                    } else {
                        String K2 = ve2.K(M03, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        btb btbVar14 = this.K;
                        if (isEmpty2) {
                            String M04 = jh6.M0(2131748610, "LinkedChannel");
                            String str4 = M03.title;
                            btb btbVar15 = this.R;
                            if (btbVar15 != null && btbVar15.getVisibility() == 0) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            btbVar14.u(M04, str4, false, 2131232098, z17);
                        } else {
                            String M05 = jh6.M0(2131748610, "LinkedChannel");
                            String i14 = j10.i("@", K2);
                            btb btbVar16 = this.R;
                            if (btbVar16 != null && btbVar16.getVisibility() == 0) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            btbVar14.u(M05, i14, false, 2131232098, z16);
                        }
                    }
                }
            } else {
                btbVar12.setVisibility(8);
            }
        }
        btb btbVar17 = this.I;
        if (btbVar17 != null) {
            TLRPC.ChatFull chatFull3 = this.y0;
            if (chatFull3 != null && chatFull3.can_set_location) {
                btbVar17.setVisibility(0);
                TLRPC.ChannelLocation channelLocation = this.y0.location;
                boolean z18 = channelLocation instanceof TLRPC.TL_channelLocation;
                btb btbVar18 = this.I;
                if (z18) {
                    btbVar18.q(jh6.M0(2131753946, "AttachLocation"), ((TLRPC.TL_channelLocation) channelLocation).address, z2, true);
                } else {
                    btbVar18.q(jh6.M0(2131753946, "AttachLocation"), "Unknown address", z2, true);
                }
            } else {
                btbVar17.setVisibility(8);
            }
        }
        if (this.J != null) {
            TLRPC.ChatFull chatFull4 = this.y0;
            if (chatFull4 != null && (chatFull4.location instanceof TLRPC.TL_channelLocation)) {
                if (!t0) {
                    format = jh6.M0(2131743503, "TypeLocationGroupEdit");
                } else {
                    format = String.format(j10.k(new StringBuilder("https://"), getMessagesController().P2, "/%s"), ve2.K(this.x0, false));
                }
                String str5 = format;
                btb btbVar19 = this.J;
                String M06 = jh6.M0(2131743504, "TypeLocationGroup");
                btb btbVar20 = this.O;
                if ((btbVar20 != null && btbVar20.getVisibility() == 0) || (((btbVar6 = this.K) != null && btbVar6.getVisibility() == 0) || ((btbVar7 = this.R) != null && btbVar7.getVisibility() == 0))) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                btbVar19.u(M06, str5, false, 2131232098, z15);
            } else {
                boolean z19 = this.x0.noforwards;
                if (this.J0) {
                    if (!t0) {
                        if (z19) {
                            str3 = "TypePrivateRestrictedForwards";
                            i11 = 2131743495;
                        } else {
                            str3 = "TypePrivate";
                            i11 = 2131743498;
                        }
                    } else {
                        str3 = "TypePublic";
                        i11 = 2131743494;
                    }
                    M0 = jh6.M0(i11, str3);
                } else {
                    if (!t0) {
                        if (z19) {
                            str2 = "TypePrivateGroupRestrictedForwards";
                            i10 = 2131743496;
                        } else {
                            str2 = "TypePrivateGroup";
                            i10 = 2131743497;
                        }
                    } else {
                        str2 = "TypePublicGroup";
                        i10 = 2131743493;
                    }
                    M0 = jh6.M0(i10, str2);
                }
                String str6 = M0;
                boolean z20 = this.J0;
                btb btbVar21 = this.J;
                if (z20) {
                    String M07 = jh6.M0(2131752236, "ChannelType");
                    btb btbVar22 = this.O;
                    if ((btbVar22 != null && btbVar22.getVisibility() == 0) || (((btbVar4 = this.K) != null && btbVar4.getVisibility() == 0) || ((btbVar5 = this.R) != null && btbVar5.getVisibility() == 0))) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    btbVar21.u(M07, str6, false, 2131232098, z14);
                } else {
                    String M08 = jh6.M0(2131749122, "GroupType");
                    btb btbVar23 = this.O;
                    if ((btbVar23 != null && btbVar23.getVisibility() == 0) || (((btbVar2 = this.K) != null && btbVar2.getVisibility() == 0) || ((btbVar3 = this.R) != null && btbVar3.getVisibility() == 0))) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    btbVar21.u(M08, str6, false, 2131232185, z13);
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
            String M09 = jh6.M0(i8, str);
            btb btbVar24 = this.O;
            String M010 = jh6.M0(2131752188, "ChatHistoryShort");
            if (this.R != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            btbVar24.u(M010, M09, z2, 2131232122, z11);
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
                        this.O.setTranslationY((-btbVar.getHeight()) / 2.0f);
                    }
                    this.O.setVisibility(0);
                    for (int i17 = 0; i17 < arrayList.size(); i17++) {
                        ((View) arrayList.get(i17)).setTranslationY((1.0f - this.O.getAlpha()) * (-this.O.getHeight()));
                    }
                    btb btbVar25 = this.O;
                    if (z2) {
                        float alpha = btbVar25.getAlpha();
                        if (z12) {
                            f3 = 1.0f;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f3);
                        this.T0 = ofFloat;
                        ofFloat.addUpdateListener(new el(this, arrayList, (byte) 9));
                        this.T0.addListener(new mx(this, z12, arrayList, (byte) 2));
                        this.T0.setDuration(320L);
                        this.T0.setInterpolator(r63.h);
                        this.T0.start();
                    } else {
                        if (z12) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        btbVar25.setAlpha(f);
                        btb btbVar26 = this.O;
                        float f5 = (-btbVar26.getHeight()) / 2.0f;
                        if (z12) {
                            f2 = 0.0f;
                        } else {
                            f2 = 1.0f;
                        }
                        btbVar26.setTranslationY(f5 * f2);
                        btb btbVar27 = this.O;
                        if (!z12) {
                            f4 = 0.0f;
                        }
                        btbVar27.setScaleY((f4 * 0.8f) + 0.2f);
                        btb btbVar28 = this.O;
                        if (z12) {
                            i9 = 0;
                        } else {
                            i9 = 8;
                        }
                        btbVar28.setVisibility(i9);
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
                btb btbVar29 = this.V;
                if (btbVar29 != null) {
                    if (btbVar29.getParent() == null) {
                        i = 0;
                        this.S.addView(this.V, this.S.indexOfChild(this.U) + 1, b1f.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    btb btbVar30 = this.V;
                    if (this.y0.requests_pending > 0) {
                        i7 = i;
                    } else {
                        i7 = 8;
                    }
                    btbVar30.setVisibility(i7);
                } else {
                    i = 0;
                }
                if (this.J0 && !ve2.Y(this.x0)) {
                    btb btbVar31 = this.U;
                    String M011 = jh6.M0(2131752249, "ChannelSubscribers");
                    Object[] objArr = new Object[1];
                    objArr[i] = Integer.valueOf(this.y0.participants_count);
                    btbVar31.u(M011, String.format("%d", objArr), false, 2131232185, true);
                    btb btbVar32 = this.Y;
                    CharSequence M012 = jh6.M0(2131752421, null);
                    TLRPC.ChatFull chatFull5 = this.y0;
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = Integer.valueOf(Math.max(chatFull5.banned_count, chatFull5.kicked_count));
                    CharSequence format2 = String.format("%d", objArr2);
                    btb btbVar33 = this.Z;
                    if (btbVar33 != null && btbVar33.getVisibility() == 0) {
                        z10 = 1;
                    } else {
                        z10 = i;
                    }
                    btbVar32.u(M012, format2, false, 2131232425, z10);
                    z3 = z2;
                } else {
                    boolean T = ve2.T(this.x0);
                    btb btbVar34 = this.U;
                    if (T) {
                        CharSequence M013 = jh6.M0(2131752343, "ChannelMembers");
                        Object[] objArr3 = new Object[1];
                        objArr3[i] = Integer.valueOf(this.y0.participants_count);
                        btbVar34.u(M013, String.format("%d", objArr3), false, 2131232185, true);
                    } else {
                        CharSequence M014 = jh6.M0(2131752343, "ChannelMembers");
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(this.y0.participants.participants.size());
                        CharSequence format3 = String.format("%d", objArr4);
                        if (this.V.getVisibility() == 0) {
                            z7 = 1;
                        } else {
                            z7 = i;
                        }
                        btbVar34.u(M014, format3, false, 2131232185, z7);
                    }
                    TLRPC.Chat chat = this.x0;
                    if (chat.gigagroup && !ve2.Y(chat)) {
                        btb btbVar35 = this.Y;
                        CharSequence M015 = jh6.M0(2131752421, null);
                        TLRPC.ChatFull chatFull6 = this.y0;
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(Math.max(chatFull6.banned_count, chatFull6.kicked_count));
                        CharSequence format4 = String.format("%d", objArr5);
                        btb btbVar36 = this.Z;
                        if (btbVar36 != null && btbVar36.getVisibility() == 0) {
                            z9 = 1;
                        } else {
                            z9 = i;
                        }
                        btbVar35.u(M015, format4, false, 2131232425, z9);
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
                            i4 = zh2.p0(tL_chatBannedRights) + i19;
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
                        btb btbVar37 = this.Y;
                        String M016 = jh6.M0(2131752297, null);
                        Integer valueOf = Integer.valueOf(i4);
                        Integer valueOf2 = Integer.valueOf(i5);
                        Object[] objArr6 = new Object[2];
                        objArr6[i] = valueOf;
                        objArr6[1] = valueOf2;
                        btbVar37.u(M016, String.format("%d/%d", objArr6), z2, 2131232286, true);
                        z3 = z2;
                    }
                    btb btbVar38 = this.V;
                    if (btbVar38 != null) {
                        CharSequence M017 = jh6.M0(2131748362, "MemberRequests");
                        Object[] objArr7 = new Object[1];
                        objArr7[i] = Integer.valueOf(this.y0.requests_pending);
                        CharSequence format5 = String.format("%d", objArr7);
                        btb btbVar39 = this.Z;
                        if (btbVar39 != null && btbVar39.getVisibility() == 0) {
                            z8 = 1;
                        } else {
                            z8 = i;
                        }
                        btbVar38.u(M017, format5, false, 2131232350, z8);
                    }
                }
                btb btbVar40 = this.X;
                String M018 = jh6.M0(2131752486, "ChannelAdministrators");
                boolean T2 = ve2.T(this.x0);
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
                btbVar40.u(M018, String.format("%d", objArr8), false, 2131232059, true);
            } else {
                z3 = z2;
                i = 0;
                if (this.J0 && !ve2.Y(this.x0)) {
                    this.U.o(2131232185, jh6.M0(2131752249, "ChannelSubscribers"), true);
                    btb btbVar41 = this.Y;
                    String M019 = jh6.M0(2131752421, null);
                    btb btbVar42 = this.Z;
                    if (btbVar42 != null && btbVar42.getVisibility() == 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    btbVar41.o(2131232100, M019, z6);
                } else {
                    btb btbVar43 = this.U;
                    String M020 = jh6.M0(2131752343, "ChannelMembers");
                    btb btbVar44 = this.Z;
                    if (btbVar44 != null && btbVar44.getVisibility() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    btbVar43.o(2131232185, M020, z4);
                    boolean z23 = this.x0.gigagroup;
                    btb btbVar45 = this.Y;
                    if (z23) {
                        String M021 = jh6.M0(2131752421, null);
                        btb btbVar46 = this.Z;
                        if (btbVar46 != null && btbVar46.getVisibility() == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        btbVar45.o(2131232100, M021, z5);
                    } else {
                        btbVar45.o(2131232286, jh6.M0(2131752297, null), true);
                    }
                }
                this.X.o(2131232059, jh6.M0(2131752486, "ChannelAdministrators"), true);
            }
            btb btbVar47 = this.P;
            if (ve2.w(1, this.x0)) {
                i2 = i;
            } else {
                i2 = 8;
            }
            btbVar47.setVisibility(i2);
            y0(z3);
            if (this.y0 != null && ve2.y(3, this.x0) && (!t0 || !this.x0.creator)) {
                int i22 = this.y0.invitesCount;
                btb btbVar48 = this.W;
                if (i22 > 0) {
                    btbVar48.u(jh6.M0(2131748870, "InviteLinks"), Integer.toString(this.y0.invitesCount), false, 2131232214, true);
                } else {
                    btbVar48.u(jh6.M0(2131748870, "InviteLinks"), "1", false, 2131232214, true);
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
        am3 am3Var;
        sk3 sk3Var;
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int i = 0;
            while (i < fragmentStack.size()) {
                if (fragmentStack.get(i) instanceof hw1) {
                    hw1 hw1Var = (hw1) fragmentStack.get(i);
                    if (hw1Var.getArguments().getLong("chat_id") == this.w0) {
                        ((ActionBarLayout) getParentLayout()).b0(hw1Var, false);
                        hw1Var.clearViews();
                        if (((ActionBarLayout) getParentLayout()).b(i, hw1Var)) {
                            ru7.e().j(hw1Var.ja);
                        }
                        if (z && !this.H0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.w0);
                            ((ActionBarLayout) getParentLayout()).b(i, new z7c(bundle));
                            i++;
                        }
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof z7c)) {
                    z7c z7cVar = (z7c) fragmentStack.get(i);
                    if (z7cVar.f() != null && z7cVar.f().id == this.w0) {
                        ((ActionBarLayout) getParentLayout()).b0(z7cVar, false);
                        i--;
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof am3) && (am3Var = (am3) fragmentStack.get(i)) != null && (sk3Var = am3Var.H3) != null && sk3Var.c()) {
                    am3Var.H3.a();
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
            this.l0.u(jh6.M0(2131752979, null), jh6.a0(null, null, 2131752978, Integer.valueOf(i), Integer.valueOf(this.D0.usernames.size())), false, 2131232214, true);
            return;
        }
        this.l0.u(jh6.M0(2131752980, null), "t.me/" + this.D0.username, false, 2131232214, true);
    }

    @Override
    public final boolean y() {
        return false;
    }

    public final void y0(boolean z) {
        String str;
        String str2;
        TLRPC.ChatFull N0 = getMessagesController().N0(this.w0);
        boolean V = ve2.V(this.x0);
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
                        str2 = jh6.M0(2131746037, null);
                    } else {
                        str2 = String.valueOf(i);
                    }
                } else {
                    int min = Math.min(getMediaDataController().n.size(), i);
                    if (min == 0) {
                        str2 = jh6.M0(2131746037, null);
                    } else {
                        str2 = jh6.a0(null, null, 2131746042, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
                    }
                }
            } else {
                str2 = jh6.M0(2131746044, null);
            }
        } else {
            String M0 = jh6.M0(2131746037, null);
            if (N0 != null && N0.paid_reactions_available) {
                str2 = "1";
            } else {
                str = M0;
                this.P.u(jh6.M0(2131746045, null), str, z, 2131232334, true);
            }
        }
        str = str2;
        this.P.u(jh6.M0(2131746045, null), str, z, 2131232334, true);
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
                this.L.u(jh6.M0(2131746754, null), t7b.c1(false, jh6.a0(null, null, 2131746728, Long.valueOf(j)), 0.66f, null), false, 2131232226, true);
                return;
            }
            this.L.u(jh6.M0(2131746754, null), jh6.M0(2131746744, null), false, 2131232226, true);
        }
    }

    @Override
    public final void U() {
    }
}
