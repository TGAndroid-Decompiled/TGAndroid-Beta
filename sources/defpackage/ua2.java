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
public class ua2 extends e implements sr5, as7 {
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
    public fia H;
    public boolean H0;
    public qqb I;
    public boolean I0;
    public qqb J;
    public boolean J0;
    public qqb K;
    public boolean K0;
    public qqb L;
    public TLRPC.ChatReactions L0;
    public k88 M;
    public TL_stories.TL_premium_boostsStatus M0;
    public qqb N;
    public boolean N0;
    public qqb O;
    public boolean O0;
    public qqb P;
    public boolean P0;
    public grb Q;
    public final ArrayList Q0;
    public qqb R;
    public final ra2 R0;
    public LinearLayout S;
    public l79 S0;
    public LinearLayout T;
    public ValueAnimator T0;
    public qqb U;
    public qqb V;
    public qqb W;
    public qqb X;
    public qqb Y;
    public qqb Z;
    public era a;
    public qqb a0;
    public pd b;
    public qqb b0;
    public UndoView c;
    public sa2 c0;
    public LinearLayout d;
    public FrameLayout d0;
    public jc0 e;
    public osb e0;
    public y81 f;
    public qqb f0;
    public qqb g0;
    public AnimatorSet h;
    public pp2 h0;
    public grb i0;
    public qqb j0;
    public grb k0;
    public qqb l0;
    public qqb m0;
    public RadialProgressView n;
    public qqb n0;
    public qqb o0;
    public qqb p0;
    public qqb q0;
    public final oc0 r;
    public qqb r0;
    public final tr5 s;
    public grb s0;
    public grb t0;
    public qqb u0;
    public TLRPC.FileLocation v0;
    public nw3 w;
    public long w0;
    public u1 x;
    public TLRPC.Chat x0;
    public y3a y;
    public TLRPC.ChatFull y0;
    public TLRPC.TL_chatAdminRights z0;

    public ua2(Bundle bundle) {
        super(bundle);
        int i;
        this.Q0 = new ArrayList();
        this.R0 = new ra2(this);
        this.r = new oc0((stb) null);
        this.w0 = bundle.getLong("chat_id", 0L);
        this.C0 = bundle.getLong("user_id", 0L);
        if (this.w0 != 0) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.w0));
            if (M0 != null && ne2.V(M0)) {
                i = 1;
            } else {
                i = 2;
            }
            this.s = new tr5(i, true, true);
            return;
        }
        this.s = new tr5(0, false, false);
    }

    public static bra Z(ua2 ua2Var) {
        return ua2Var.simpleActionBar;
    }

    public static bra a0(ua2 ua2Var) {
        return ua2Var.simpleActionBar;
    }

    public static SpannableStringBuilder b0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        fi4 fi4Var = new fi4(10);
        fi4Var.a.setTypeface(ol.o1("fonts/num.otf"));
        fi4Var.f = xtb.w0(null, xtb.Ck, false);
        fi4Var.n = false;
        spannableStringBuilder.setSpan(fi4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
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
        ol.d3(new zi1(this, photoSize2, inputFile, inputFile2, videoSize, photoSize, d, str));
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xtb.m6));
        hashSet.add(Integer.valueOf(xtb.yj));
        hashSet.add(Integer.valueOf(xtb.xj));
        hashSet.add(Integer.valueOf(xtb.wj));
        hashSet.add(Integer.valueOf(xtb.U7));
        hashSet.add(Integer.valueOf(xtb.T7));
        hashSet.add(Integer.valueOf(xtb.S7));
        hashSet.add(Integer.valueOf(xtb.R7));
        hashSet.add(Integer.valueOf(xtb.Q7));
        hashSet.add(Integer.valueOf(xtb.P7));
        hashSet.add(Integer.valueOf(xtb.O7));
        hashSet.add(Integer.valueOf(xtb.J7));
        hashSet.add(Integer.valueOf(xtb.B6));
        hashSet.add(Integer.valueOf(xtb.b7));
        hashSet.add(Integer.valueOf(xtb.z6));
        hashSet.add(Integer.valueOf(xtb.t8));
        hashSet.add(Integer.valueOf(xtb.A8));
        hashSet.add(Integer.valueOf(xtb.v8));
    }

    public final boolean c0(boolean z) {
        nw3 nw3Var;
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
            nw3 nw3Var2 = this.w;
            if ((nw3Var2 != null && !this.D0.first_name.equals(nw3Var2.getText().toString())) || ((editTextBoldCursor2 = this.F) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = pf6.M0(2131743367, null);
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.S = M0;
                    pdVar.U = pf6.M0(2131752956, null);
                    alertDialog$Builder.j(pf6.M0(2131754201, null), new oa2(this, (byte) 0));
                    alertDialog$Builder.g(pf6.M0(2131747294, null), new oa2(this, (byte) 1));
                    showDialog(pdVar);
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
        if ((chatFull != null && ne2.T(this.x0) && this.y0.hidden_prehistory != this.K0) || (((nw3Var = this.w) != null && !this.x0.title.equals(nw3Var.getText().toString())) || (((editTextBoldCursor = this.F) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.F0 != this.x0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = pf6.M0(2131743367, "UserRestrictionsApplyChanges");
                pd pdVar2 = alertDialog$Builder2.a;
                pdVar2.S = M02;
                if (this.J0) {
                    pdVar2.U = pf6.M0(2131752263, "ChannelSettingsChangedAlert");
                } else {
                    pdVar2.U = pf6.M0(2131749147, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(pf6.M0(2131754201, "ApplyTheme"), new oa2(this, (byte) 2));
                alertDialog$Builder2.g(pf6.M0(2131747294, "PassportDiscard"), new oa2(this, (byte) 3));
                showDialog(pdVar2);
            }
            return false;
        }
        return true;
    }

    @Override
    public final android.view.View createView(android.content.Context r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ua2.createView(android.content.Context):android.view.View");
    }

    @Override
    public final boolean d() {
        return true;
    }

    public final void d0() {
        String str;
        if (this.f0 == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) getMessagesController().H2.f(-this.w0);
        if (arrayList != null && !arrayList.isEmpty()) {
            t87 t87Var = (t87) z00.g(1, arrayList);
            if (!TextUtils.isEmpty(t87Var.z)) {
                str = t87Var.z.toString();
            } else if (!TextUtils.isEmpty(t87Var.v)) {
                str = t87Var.v.toString();
            } else {
                str = "";
            }
        } else {
            str = null;
        }
        TLRPC.ChatFull chatFull = this.y0;
        if (chatFull != null && !chatFull.has_welcome_messages && str == null) {
            str = pf6.M0(2131742436, null);
        }
        this.f0.u(pf6.M0(2131742442, null), str, false, 2131231933, true);
    }

    @Override
    public final void didReceivedNotification(int r13, int r14, java.lang.Object... r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ua2.didReceivedNotification(int, int, java.lang.Object[]):void");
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
        xi1 xi1Var = new xi1(-this.x0.id);
        xi1Var.m0 = this;
        presentFragment(xi1Var);
        zg7.s1(this.currentAccount).Y3.edit().putInt("boostingappearance", zg7.s1(this.currentAccount).Y3.getInt("boostingappearance", 0) + 1).apply();
    }

    public final void g0(pd pdVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, long j, xh1 xh1Var) {
        pdVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        j86 j86Var = new j86(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        j86Var.m1(xh1Var);
        j86Var.l1(tL_premium_boostsStatus, true);
        j86Var.n1(j);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            j86Var.H2 = new fz1(this, M0, (byte) 24);
        }
        showDialog(j86Var);
    }

    @Override
    public final ii8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override
    public final y3a getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        sa2 sa2Var = this.c0;
        int i = xtb.i6;
        arrayList.add(new xub(sa2Var, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(this.c0, 4, new Class[]{qqb.class}, new String[]{"textView"}, (Drawable[]) null, (wub) null, xtb.u6));
        arrayList.add(new xub(this.c0, 0, new Class[]{qqb.class}, new String[]{"imageView"}, (Drawable[]) null, (wub) null, xtb.v6));
        arrayList.add(new xub(this.U, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(this.X, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(this.W, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        qqb qqbVar = this.V;
        if (qqbVar != null) {
            arrayList.add(new xub(qqbVar, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        }
        arrayList.add(new xub(this.Y, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(this.Z, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(this.J, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(this.O, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(this.I, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.k6));
        arrayList.add(new xub(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.l6));
        LinearLayout linearLayout = this.E;
        int i2 = xtb.d6;
        arrayList.add(new xub(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i2));
        arrayList.add(new xub(this.G, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i2));
        arrayList.add(new xub(this.d0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i2));
        arrayList.add(new xub((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i2));
        arrayList.add(new xub(this.S, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i2));
        arrayList.add(new xub(this.e0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(this.e0, 4, new Class[]{osb.class}, new String[]{"textView"}, (Drawable[]) null, (wub) null, xtb.p7));
        arrayList.add(new xub((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(this.P, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        qqb qqbVar2 = this.L;
        if (qqbVar2 != null) {
            arrayList.add(new xub(qqbVar2, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        }
        qqb qqbVar3 = this.b0;
        if (qqbVar3 != null) {
            arrayList.add(new xub(qqbVar3, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        }
        return arrayList;
    }

    public final void h0(FrameLayout frameLayout, View view) {
        SpannableStringBuilder T2;
        if (!this.G0) {
            TLRPC.ChatFull chatFull = this.y0;
            if (chatFull != null && chatFull.linked_chat_id != 0) {
                T2 = ol.T2(pf6.M0(2131752238, "ChannelTopicsDiscussionForbidden"));
            } else {
                T2 = ol.T2(pf6.G(getMessagesController().l4.x1.f(), "ChannelTopicsForbidden", new Object[0]));
            }
            b41.b0(this).Q(2131624292, 36, T2).j();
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
        np0 np0Var = new np0(this, view, (byte) 1);
        eVar.c = z;
        eVar.d = z2;
        eVar.e = z3;
        eVar.h = np0Var;
        presentFragment((e) eVar);
    }

    public final void i0() {
        int i = this.currentAccount;
        TL_bots.BotVerifierSettings botVerifierSettings = this.E0.bot_info.verifier_settings;
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        Bundle j = jg4.j(16, "onlySelect", "dialogsType", true);
        j.putBoolean("resetDelegate", false);
        rl3 rl3Var = new rl3(j);
        rl3Var.setCurrentAccount(i);
        rl3Var.E2 = new nf(rl3Var, i, this.C0, botVerifierSettings);
        S.presentFragment(rl3Var);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(long j, long j2) {
        zg7.s1(this.currentAccount).Y2(j, j2, true, false, new ba2(this, (byte) 1));
    }

    public final void k0() {
        this.P0 = true;
        es7 f = es7.f(this.currentAccount);
        int i = zg7.s5;
        f.k(2, 2);
    }

    public final void l0() {
        this.v0 = null;
        long j = this.C0;
        if (j == 0) {
            zg7.s1(this.currentAccount).z(this.w0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
            tL_photos_updateProfilePhoto.bot = getMessagesController().o1(j);
            tL_photos_updateProfilePhoto.flags |= 2;
            tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
            getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new na2(this, (byte) 2));
        }
        s0(false, true);
        jc0 jc0Var = this.e;
        Object obj = this.D0;
        if (obj == null) {
            obj = this.x0;
        }
        jc0Var.n(null, null, this.r, obj);
        this.S0.H(0);
        this.c0.e.d();
    }

    public final void m0() {
        TLRPC.TL_messages_getExportedChatInvites tL_messages_getExportedChatInvites = new TLRPC.TL_messages_getExportedChatInvites();
        tL_messages_getExportedChatInvites.peer = getMessagesController().j1(-this.w0);
        tL_messages_getExportedChatInvites.admin_id = getMessagesController().q1(getUserConfig().f());
        tL_messages_getExportedChatInvites.limit = 0;
        getConnectionsManager().sendRequest(tL_messages_getExportedChatInvites, new na2(this, (byte) 0));
    }

    public final void n0() {
        boolean z;
        if (this.v0 != null) {
            z = true;
        } else {
            z = false;
        }
        this.s.n(z, new pa2(this, (byte) 0), new o1(this, (byte) 18), 0);
        this.S0.H(0);
        this.S0.K(43);
        this.c0.e.d();
    }

    public final void o0() {
        nw3 nw3Var;
        boolean z;
        boolean z2;
        String str;
        String str2;
        if (!this.O0 && (nw3Var = this.w) != null) {
            if (nw3Var.a.length() == 0) {
                Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                ol.A3(this.w);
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
                this.b = new pd(3, null, getParentActivity());
                this.b.setOnCancelListener(new eu0(this, getConnectionsManager().sendRequest(setbotinfo, new xl(this, setbotinfo, (byte) 20)), (byte) 4));
                this.b.show();
            } else if (!ne2.T(this.x0) && (!this.K0 || this.F0)) {
                getMessagesController().R(getParentActivity(), this.w0, this, new oa2(this, (byte) 5), null);
            } else {
                if (this.y0 != null && ne2.T(this.x0)) {
                    TLRPC.ChatFull chatFull = this.y0;
                    boolean z4 = chatFull.hidden_prehistory;
                    boolean z5 = this.K0;
                    if (z4 != z5) {
                        chatFull.hidden_prehistory = z5;
                        getMessagesController().o5(this.w0, this.K0);
                    }
                }
                if (this.s.g()) {
                    this.N0 = true;
                    pd pdVar = new pd(3, null, getParentActivity());
                    this.b = pdVar;
                    pdVar.setOnCancelListener(new at0(this, (byte) 6));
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
                    zg7 messagesController = getMessagesController();
                    long j = this.w0;
                    String obj = this.F.getText().toString();
                    TLRPC.ChatFull chatFull3 = this.y0;
                    messagesController.getClass();
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = messagesController.j1(-j);
                    tL_messages_editChatAbout.about = obj;
                    messagesController.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new fa5(messagesController, chatFull3, obj, (byte) 20), 64);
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
                    getMessagesController().n5(this.w0, this.F0, this.H0, this.I0);
                    if (this.F0 && !this.H0 && (z3 || z)) {
                        List fragmentStack = getParentLayout().getFragmentStack();
                        for (int i = 0; i < fragmentStack.size(); i++) {
                            if ((fragmentStack.get(i) instanceof bw1) && ((bw1) fragmentStack.get(i)).getArguments().getLong("chat_id") == this.w0) {
                                ((ActionBarLayout) getParentLayout()).a0(i);
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", this.w0);
                                ro5 parentLayout = getParentLayout();
                                HashSet hashSet = r5c.s1;
                                ((ActionBarLayout) parentLayout).b(i, r5c.F0(getMessagesController(), getMessagesStorage(), bundle));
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
        nw3 nw3Var = this.w;
        if (nw3Var != null && nw3Var.e) {
            if (z) {
                nw3Var.m(true);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ua2.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        tr5 tr5Var = this.s;
        if (tr5Var != null) {
            tr5Var.c();
        }
        if (this.x0 != null) {
            getNotificationCenter().n(this, es7.T);
            getNotificationCenter().n(this, es7.u5);
            getNotificationCenter().n(this, es7.a5);
            getNotificationCenter().n(this, es7.N3);
        } else {
            getNotificationCenter().n(this, es7.E0);
            if (this.D0.bot) {
                getNotificationCenter().n(this, es7.D3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, es7.y1);
        getNotificationCenter().n(this, es7.b1);
        nw3 nw3Var = this.w;
        if (nw3Var != null) {
            nw3Var.q();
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
            ((dm) obj).n(null);
        }
        nw3 nw3Var = this.w;
        if (nw3Var != null) {
            nw3Var.u();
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
        nw3 nw3Var = this.w;
        if (nw3Var != null) {
            nw3Var.v();
            this.w.getEditText().requestFocus();
        }
        t0();
        ol.W2(getParentActivity(), this.classGuid);
        u0(true, true);
        this.s.k();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.F;
            if (editTextBoldCursor != null) {
                vub.l(editTextBoldCursor, 30, xtb.G6, null);
            }
            jc0 jc0Var = this.e;
            if (jc0Var != null) {
                jc0Var.invalidate();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final void p0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ua2.p0():void");
    }

    public final void q0(TLRPC.ChatFull chatFull) {
        boolean z;
        dm dmVar;
        this.y0 = chatFull;
        if (chatFull != null) {
            TLRPC.Chat chat = this.x0;
            if (chat == null) {
                chat = getMessagesController().M0(Long.valueOf(this.w0));
                this.x0 = chat;
            }
            if (ne2.T(chat) && !this.y0.hidden_prehistory) {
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
            if (chatFull2 != null && ne2.V(chat2)) {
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
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) hw6.d0(ygc.t0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (tL_availableReaction != null) {
                                dmVar = dm.l(ygc.t0, dm.f(), tL_availableReaction.activate_animation);
                            }
                        } else if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                            dmVar = dm.m(ygc.t0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, dm.f());
                        } else {
                            dmVar = null;
                        }
                        if (dmVar != null) {
                            arrayList2.add(dmVar);
                            dmVar.a(null);
                        }
                    }
                } else if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                    ArrayList arrayList4 = hw6.d0(ygc.t0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction2 != null) {
                            dm l = dm.l(ygc.t0, dm.f(), tL_availableReaction2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.a0 != null && getMessagesController().l4.L2.f && ne2.V(this.x0)) {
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
            qqb qqbVar = this.o0;
            int i2 = 0;
            if (qqbVar != null) {
                if (this.E0 == null) {
                    z = true;
                } else {
                    z = false;
                }
                qqbVar.h(45, z, true);
                TLRPC.UserFull userFull2 = this.E0;
                if (userFull2 != null) {
                    qqb qqbVar2 = this.o0;
                    if (userFull2.starref_program == null) {
                        format = pf6.M0(2131754330, null);
                    } else {
                        format = String.format(Locale.US, "%.1f%%", Float.valueOf(starrefprogram.commission_permille / 10.0f));
                    }
                    qqbVar2.w(format, false);
                }
            }
            qqb qqbVar3 = this.u0;
            if (qqbVar3 != null) {
                TLRPC.UserFull userFull3 = this.E0;
                if (userFull3 != null && (botInfo2 = userFull3.bot_info) != null && botInfo2.verifier_settings != null) {
                    i = 0;
                } else {
                    i = 8;
                }
                qqbVar3.setVisibility(i);
            }
            grb grbVar = this.t0;
            if (grbVar != null) {
                TLRPC.UserFull userFull4 = this.E0;
                if (userFull4 == null || (botInfo = userFull4.bot_info) == null || botInfo.verifier_settings == null) {
                    i2 = 8;
                }
                grbVar.setVisibility(i2);
            }
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        tr5 tr5Var = this.s;
        if (tr5Var != null) {
            tr5Var.f = bundle.getString("path");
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
        tr5 tr5Var = this.s;
        if (tr5Var != null && (str = tr5Var.f) != null) {
            bundle.putString("path", str);
        }
        nw3 nw3Var = this.w;
        if (nw3Var != null) {
            String obj = nw3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    public final void t0() {
        qqb qqbVar;
        qqb qqbVar2;
        boolean z;
        b98 b98Var;
        int v0;
        boolean o;
        int i;
        ArrayList<Integer> arrayList;
        int i2;
        int i3;
        k88 k88Var = this.M;
        if (k88Var != null) {
            TLRPC.Chat chat = this.x0;
            qqb qqbVar3 = this.O;
            if ((qqbVar3 != null && qqbVar3.getVisibility() == 0) || (((qqbVar = this.R) != null && qqbVar.getVisibility() == 0) || ((ne2.n0(this.x0) && ne2.N(this.x0)) || ((qqbVar2 = this.N) != null && qqbVar2.getVisibility() == 0)))) {
                z = true;
            } else {
                z = false;
            }
            Paint paint = k88Var.n;
            int i4 = k88Var.a;
            stb stbVar = k88Var.d;
            if (chat != null) {
                k88Var.w = z;
                pg7 pg7Var = null;
                k88Var.r = new nqb(sx3.m(chat.title, xtb.o2.getFontMetricsInt(), false, null, 0), 13.0f, ol.o());
                b98 b98Var2 = k88Var.x;
                if (b98Var2 != null) {
                    b98Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = chat.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i5 = b98.j;
                    int i6 = tL_emojiStatusCollectible.center_color | (-16777216);
                    b98Var = new b98(i6, i6, i6, tL_emojiStatusCollectible.document_id);
                    k88Var.x = b98Var;
                } else {
                    if (ne2.I(chat) >= 0) {
                        b98 c = b98.c(i4, ne2.I(chat));
                        c.a = ol.M(11.0f);
                        c.d();
                        b98Var = c;
                    } else {
                        b98Var = null;
                    }
                    k88Var.x = b98Var;
                }
                if (b98Var != null) {
                    b98Var.e(k88Var);
                }
                TLRPC.PeerColor peerColor = chat.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    if (stbVar != null) {
                        o = stbVar.b();
                    } else {
                        o = xtb.I.o();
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
                    k88Var.r.m(i);
                    paint.setColor(xtb.p1(0.1f, i));
                    b98 b98Var3 = new b98(intValue, i2, i3, tL_peerColorCollectible.gift_emoji_id);
                    b98Var3.a = ol.M(11.0f);
                    b98Var3.d();
                    k88Var.y = b98Var3;
                    b98Var3.e(k88Var);
                    return;
                }
                int F = ne2.F(chat);
                if (F < 7) {
                    int i7 = xtb.r8[F];
                    k88Var.s = i7;
                    v0 = xtb.v0(i7, stbVar);
                } else {
                    qg7 qg7Var = zg7.s1(ygc.t0).F3;
                    if (qg7Var != null) {
                        pg7Var = qg7Var.d(F);
                    }
                    if (pg7Var != null) {
                        k88Var.s = -1;
                        v0 = pg7Var.f();
                    } else {
                        int i8 = xtb.r8[0];
                        k88Var.s = i8;
                        v0 = xtb.v0(i8, stbVar);
                    }
                }
                k88Var.r.m(v0);
                paint.setColor(xtb.p1(0.1f, v0));
                b98 a = b98.a(i4, F);
                a.a = ol.M(11.0f);
                a.d();
                k88Var.y = a;
                a.e(k88Var);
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
        qqb qqbVar;
        TLRPC.ChatFull chatFull;
        String str2;
        int i10;
        String M0;
        qqb qqbVar2;
        qqb qqbVar3;
        boolean z13;
        qqb qqbVar4;
        qqb qqbVar5;
        boolean z14;
        String str3;
        int i11;
        String format;
        qqb qqbVar6;
        qqb qqbVar7;
        boolean z15;
        boolean z16;
        boolean z17;
        int i12;
        int i13;
        qqb qqbVar8;
        qqb qqbVar9;
        qqb qqbVar10;
        TLRPC.Chat M02;
        if (z && (M02 = getMessagesController().M0(Long.valueOf(this.w0))) != null) {
            this.x0 = M02;
        }
        boolean t0 = ne2.t0(this.x0);
        grb grbVar = this.Q;
        if (grbVar != null) {
            if (this.J == null && (((qqbVar8 = this.K) == null || qqbVar8.getVisibility() != 0) && (((qqbVar9 = this.O) == null || qqbVar9.getVisibility() != 0) && ((qqbVar10 = this.I) == null || qqbVar10.getVisibility() != 0)))) {
                i13 = 8;
            } else {
                i13 = 0;
            }
            grbVar.setVisibility(i13);
        }
        qqb qqbVar11 = this.Z;
        if (qqbVar11 != null) {
            if (ne2.T(this.x0)) {
                i12 = 0;
            } else {
                i12 = 8;
            }
            qqbVar11.setVisibility(i12);
        }
        qqb qqbVar12 = this.K;
        if (qqbVar12 != null) {
            TLRPC.ChatFull chatFull2 = this.y0;
            if (chatFull2 != null && (this.J0 || chatFull2.linked_chat_id != 0)) {
                qqbVar12.setVisibility(0);
                if (this.y0.linked_chat_id == 0) {
                    this.K.u(pf6.M0(2131751346, "Discussion"), pf6.M0(2131751338, "DiscussionInfoShort"), false, 2131232120, true);
                } else {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(this.y0.linked_chat_id));
                    if (M03 == null) {
                        this.K.setVisibility(8);
                    } else if (this.J0) {
                        String K = ne2.K(M03, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        qqb qqbVar13 = this.K;
                        if (isEmpty) {
                            qqbVar13.u(pf6.M0(2131751346, "Discussion"), M03.title, false, 2131232120, true);
                        } else {
                            qqbVar13.u(pf6.M0(2131751346, "Discussion"), z00.i("@", K), false, 2131232120, true);
                        }
                    } else {
                        String K2 = ne2.K(M03, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        qqb qqbVar14 = this.K;
                        if (isEmpty2) {
                            String M04 = pf6.M0(2131748626, "LinkedChannel");
                            String str4 = M03.title;
                            qqb qqbVar15 = this.R;
                            if (qqbVar15 != null && qqbVar15.getVisibility() == 0) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            qqbVar14.u(M04, str4, false, 2131232096, z17);
                        } else {
                            String M05 = pf6.M0(2131748626, "LinkedChannel");
                            String i14 = z00.i("@", K2);
                            qqb qqbVar16 = this.R;
                            if (qqbVar16 != null && qqbVar16.getVisibility() == 0) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            qqbVar14.u(M05, i14, false, 2131232096, z16);
                        }
                    }
                }
            } else {
                qqbVar12.setVisibility(8);
            }
        }
        qqb qqbVar17 = this.I;
        if (qqbVar17 != null) {
            TLRPC.ChatFull chatFull3 = this.y0;
            if (chatFull3 != null && chatFull3.can_set_location) {
                qqbVar17.setVisibility(0);
                TLRPC.ChannelLocation channelLocation = this.y0.location;
                boolean z18 = channelLocation instanceof TLRPC.TL_channelLocation;
                qqb qqbVar18 = this.I;
                if (z18) {
                    qqbVar18.q(pf6.M0(2131753946, "AttachLocation"), ((TLRPC.TL_channelLocation) channelLocation).address, z2, true);
                } else {
                    qqbVar18.q(pf6.M0(2131753946, "AttachLocation"), "Unknown address", z2, true);
                }
            } else {
                qqbVar17.setVisibility(8);
            }
        }
        if (this.J != null) {
            TLRPC.ChatFull chatFull4 = this.y0;
            if (chatFull4 != null && (chatFull4.location instanceof TLRPC.TL_channelLocation)) {
                if (!t0) {
                    format = pf6.M0(2131743570, "TypeLocationGroupEdit");
                } else {
                    format = String.format(z00.k(new StringBuilder("https://"), getMessagesController().N2, "/%s"), ne2.K(this.x0, false));
                }
                String str5 = format;
                qqb qqbVar19 = this.J;
                String M06 = pf6.M0(2131743571, "TypeLocationGroup");
                qqb qqbVar20 = this.O;
                if ((qqbVar20 != null && qqbVar20.getVisibility() == 0) || (((qqbVar6 = this.K) != null && qqbVar6.getVisibility() == 0) || ((qqbVar7 = this.R) != null && qqbVar7.getVisibility() == 0))) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                qqbVar19.u(M06, str5, false, 2131232096, z15);
            } else {
                boolean z19 = this.x0.noforwards;
                if (this.J0) {
                    if (!t0) {
                        if (z19) {
                            str3 = "TypePrivateRestrictedForwards";
                            i11 = 2131743562;
                        } else {
                            str3 = "TypePrivate";
                            i11 = 2131743565;
                        }
                    } else {
                        str3 = "TypePublic";
                        i11 = 2131743561;
                    }
                    M0 = pf6.M0(i11, str3);
                } else {
                    if (!t0) {
                        if (z19) {
                            str2 = "TypePrivateGroupRestrictedForwards";
                            i10 = 2131743563;
                        } else {
                            str2 = "TypePrivateGroup";
                            i10 = 2131743564;
                        }
                    } else {
                        str2 = "TypePublicGroup";
                        i10 = 2131743560;
                    }
                    M0 = pf6.M0(i10, str2);
                }
                String str6 = M0;
                boolean z20 = this.J0;
                qqb qqbVar21 = this.J;
                if (z20) {
                    String M07 = pf6.M0(2131752234, "ChannelType");
                    qqb qqbVar22 = this.O;
                    if ((qqbVar22 != null && qqbVar22.getVisibility() == 0) || (((qqbVar4 = this.K) != null && qqbVar4.getVisibility() == 0) || ((qqbVar5 = this.R) != null && qqbVar5.getVisibility() == 0))) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    qqbVar21.u(M07, str6, false, 2131232096, z14);
                } else {
                    String M08 = pf6.M0(2131749138, "GroupType");
                    qqb qqbVar23 = this.O;
                    if ((qqbVar23 != null && qqbVar23.getVisibility() == 0) || (((qqbVar2 = this.K) != null && qqbVar2.getVisibility() == 0) || ((qqbVar3 = this.R) != null && qqbVar3.getVisibility() == 0))) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    qqbVar21.u(M08, str6, false, 2131232183, z13);
                }
            }
        }
        if (this.O != null) {
            if (this.K0 && !this.F0) {
                str = "ChatHistoryHidden";
                i8 = 2131752189;
            } else {
                str = "ChatHistoryVisible";
                i8 = 2131752185;
            }
            String M09 = pf6.M0(i8, str);
            qqb qqbVar24 = this.O;
            String M010 = pf6.M0(2131752186, "ChatHistoryShort");
            if (this.R != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            qqbVar24.u(M010, M09, z2, 2131232120, z11);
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
                        this.O.setTranslationY((-qqbVar.getHeight()) / 2.0f);
                    }
                    this.O.setVisibility(0);
                    for (int i17 = 0; i17 < arrayList.size(); i17++) {
                        ((View) arrayList.get(i17)).setTranslationY((1.0f - this.O.getAlpha()) * (-this.O.getHeight()));
                    }
                    qqb qqbVar25 = this.O;
                    if (z2) {
                        float alpha = qqbVar25.getAlpha();
                        if (z12) {
                            f3 = 1.0f;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f3);
                        this.T0 = ofFloat;
                        ofFloat.addUpdateListener(new sk(this, arrayList, (byte) 9));
                        this.T0.addListener(new cx(this, z12, arrayList, (byte) 2));
                        this.T0.setDuration(320L);
                        this.T0.setInterpolator(j63.h);
                        this.T0.start();
                    } else {
                        if (z12) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        qqbVar25.setAlpha(f);
                        qqb qqbVar26 = this.O;
                        float f5 = (-qqbVar26.getHeight()) / 2.0f;
                        if (z12) {
                            f2 = 0.0f;
                        } else {
                            f2 = 1.0f;
                        }
                        qqbVar26.setTranslationY(f5 * f2);
                        qqb qqbVar27 = this.O;
                        if (!z12) {
                            f4 = 0.0f;
                        }
                        qqbVar27.setScaleY((f4 * 0.8f) + 0.2f);
                        qqb qqbVar28 = this.O;
                        if (z12) {
                            i9 = 0;
                        } else {
                            i9 = 8;
                        }
                        qqbVar28.setVisibility(i9);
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
                qqb qqbVar29 = this.V;
                if (qqbVar29 != null) {
                    if (qqbVar29.getParent() == null) {
                        i = 0;
                        this.S.addView(this.V, this.S.indexOfChild(this.U) + 1, tye.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    qqb qqbVar30 = this.V;
                    if (this.y0.requests_pending > 0) {
                        i7 = i;
                    } else {
                        i7 = 8;
                    }
                    qqbVar30.setVisibility(i7);
                } else {
                    i = 0;
                }
                if (this.J0 && !ne2.Y(this.x0)) {
                    qqb qqbVar31 = this.U;
                    String M011 = pf6.M0(2131752247, "ChannelSubscribers");
                    Object[] objArr = new Object[1];
                    objArr[i] = Integer.valueOf(this.y0.participants_count);
                    qqbVar31.u(M011, String.format("%d", objArr), false, 2131232183, true);
                    qqb qqbVar32 = this.Y;
                    CharSequence M012 = pf6.M0(2131752419, null);
                    TLRPC.ChatFull chatFull5 = this.y0;
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = Integer.valueOf(Math.max(chatFull5.banned_count, chatFull5.kicked_count));
                    CharSequence format2 = String.format("%d", objArr2);
                    qqb qqbVar33 = this.Z;
                    if (qqbVar33 != null && qqbVar33.getVisibility() == 0) {
                        z10 = 1;
                    } else {
                        z10 = i;
                    }
                    qqbVar32.u(M012, format2, false, 2131232423, z10);
                    z3 = z2;
                } else {
                    boolean T = ne2.T(this.x0);
                    qqb qqbVar34 = this.U;
                    if (T) {
                        CharSequence M013 = pf6.M0(2131752341, "ChannelMembers");
                        Object[] objArr3 = new Object[1];
                        objArr3[i] = Integer.valueOf(this.y0.participants_count);
                        qqbVar34.u(M013, String.format("%d", objArr3), false, 2131232183, true);
                    } else {
                        CharSequence M014 = pf6.M0(2131752341, "ChannelMembers");
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(this.y0.participants.participants.size());
                        CharSequence format3 = String.format("%d", objArr4);
                        if (this.V.getVisibility() == 0) {
                            z7 = 1;
                        } else {
                            z7 = i;
                        }
                        qqbVar34.u(M014, format3, false, 2131232183, z7);
                    }
                    TLRPC.Chat chat = this.x0;
                    if (chat.gigagroup && !ne2.Y(chat)) {
                        qqb qqbVar35 = this.Y;
                        CharSequence M015 = pf6.M0(2131752419, null);
                        TLRPC.ChatFull chatFull6 = this.y0;
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(Math.max(chatFull6.banned_count, chatFull6.kicked_count));
                        CharSequence format4 = String.format("%d", objArr5);
                        qqb qqbVar36 = this.Z;
                        if (qqbVar36 != null && qqbVar36.getVisibility() == 0) {
                            z9 = 1;
                        } else {
                            z9 = i;
                        }
                        qqbVar35.u(M015, format4, false, 2131232423, z9);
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
                            i4 = rh2.o0(tL_chatBannedRights) + i19;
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
                        qqb qqbVar37 = this.Y;
                        String M016 = pf6.M0(2131752295, null);
                        Integer valueOf = Integer.valueOf(i4);
                        Integer valueOf2 = Integer.valueOf(i5);
                        Object[] objArr6 = new Object[2];
                        objArr6[i] = valueOf;
                        objArr6[1] = valueOf2;
                        qqbVar37.u(M016, String.format("%d/%d", objArr6), z2, 2131232284, true);
                        z3 = z2;
                    }
                    qqb qqbVar38 = this.V;
                    if (qqbVar38 != null) {
                        CharSequence M017 = pf6.M0(2131748378, "MemberRequests");
                        Object[] objArr7 = new Object[1];
                        objArr7[i] = Integer.valueOf(this.y0.requests_pending);
                        CharSequence format5 = String.format("%d", objArr7);
                        qqb qqbVar39 = this.Z;
                        if (qqbVar39 != null && qqbVar39.getVisibility() == 0) {
                            z8 = 1;
                        } else {
                            z8 = i;
                        }
                        qqbVar38.u(M017, format5, false, 2131232348, z8);
                    }
                }
                qqb qqbVar40 = this.X;
                String M018 = pf6.M0(2131752484, "ChannelAdministrators");
                boolean T2 = ne2.T(this.x0);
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
                qqbVar40.u(M018, String.format("%d", objArr8), false, 2131232057, true);
            } else {
                z3 = z2;
                i = 0;
                if (this.J0 && !ne2.Y(this.x0)) {
                    this.U.o(2131232183, pf6.M0(2131752247, "ChannelSubscribers"), true);
                    qqb qqbVar41 = this.Y;
                    String M019 = pf6.M0(2131752419, null);
                    qqb qqbVar42 = this.Z;
                    if (qqbVar42 != null && qqbVar42.getVisibility() == 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    qqbVar41.o(2131232098, M019, z6);
                } else {
                    qqb qqbVar43 = this.U;
                    String M020 = pf6.M0(2131752341, "ChannelMembers");
                    qqb qqbVar44 = this.Z;
                    if (qqbVar44 != null && qqbVar44.getVisibility() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    qqbVar43.o(2131232183, M020, z4);
                    boolean z23 = this.x0.gigagroup;
                    qqb qqbVar45 = this.Y;
                    if (z23) {
                        String M021 = pf6.M0(2131752419, null);
                        qqb qqbVar46 = this.Z;
                        if (qqbVar46 != null && qqbVar46.getVisibility() == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        qqbVar45.o(2131232098, M021, z5);
                    } else {
                        qqbVar45.o(2131232284, pf6.M0(2131752295, null), true);
                    }
                }
                this.X.o(2131232057, pf6.M0(2131752484, "ChannelAdministrators"), true);
            }
            qqb qqbVar47 = this.P;
            if (ne2.w(1, this.x0)) {
                i2 = i;
            } else {
                i2 = 8;
            }
            qqbVar47.setVisibility(i2);
            x0(z3);
            if (this.y0 != null && ne2.y(3, this.x0) && (!t0 || !this.x0.creator)) {
                int i22 = this.y0.invitesCount;
                qqb qqbVar48 = this.W;
                if (i22 > 0) {
                    qqbVar48.u(pf6.M0(2131748886, "InviteLinks"), Integer.toString(this.y0.invitesCount), false, 2131232212, true);
                } else {
                    qqbVar48.u(pf6.M0(2131748886, "InviteLinks"), "1", false, 2131232212, true);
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
        rl3 rl3Var;
        jk3 jk3Var;
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int i = 0;
            while (i < fragmentStack.size()) {
                if (fragmentStack.get(i) instanceof bw1) {
                    bw1 bw1Var = (bw1) fragmentStack.get(i);
                    if (bw1Var.getArguments().getLong("chat_id") == this.w0) {
                        ((ActionBarLayout) getParentLayout()).c0(bw1Var, false);
                        bw1Var.clearViews();
                        if (((ActionBarLayout) getParentLayout()).b(i, bw1Var)) {
                            es7.e().j(bw1Var.fa);
                        }
                        if (z && !this.H0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.w0);
                            ((ActionBarLayout) getParentLayout()).b(i, new r5c(bundle));
                            i++;
                        }
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof r5c)) {
                    r5c r5cVar = (r5c) fragmentStack.get(i);
                    if (r5cVar.f() != null && r5cVar.f().id == this.w0) {
                        ((ActionBarLayout) getParentLayout()).c0(r5cVar, false);
                        i--;
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof rl3) && (rl3Var = (rl3) fragmentStack.get(i)) != null && (jk3Var = rl3Var.H3) != null && jk3Var.c()) {
                    rl3Var.H3.a();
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
            this.l0.u(pf6.M0(2131752977, null), pf6.a0(null, null, 2131752976, Integer.valueOf(i), Integer.valueOf(this.D0.usernames.size())), false, 2131232212, true);
            return;
        }
        this.l0.u(pf6.M0(2131752978, null), "t.me/" + this.D0.username, false, 2131232212, true);
    }

    @Override
    public final boolean x() {
        return false;
    }

    public final void x0(boolean z) {
        String str;
        String str2;
        TLRPC.ChatFull N0 = getMessagesController().N0(this.w0);
        boolean V = ne2.V(this.x0);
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
                        str2 = pf6.M0(2131746093, null);
                    } else {
                        str2 = String.valueOf(i);
                    }
                } else {
                    int min = Math.min(getMediaDataController().n.size(), i);
                    if (min == 0) {
                        str2 = pf6.M0(2131746093, null);
                    } else {
                        str2 = pf6.a0(null, null, 2131746098, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
                    }
                }
            } else {
                str2 = pf6.M0(2131746100, null);
            }
        } else {
            String M0 = pf6.M0(2131746093, null);
            if (N0 != null && N0.paid_reactions_available) {
                str2 = "1";
            } else {
                str = M0;
                this.P.u(pf6.M0(2131746101, null), str, z, 2131232332, true);
            }
        }
        str = str2;
        this.P.u(pf6.M0(2131746101, null), str, z, 2131232332, true);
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
                this.L.u(pf6.M0(2131746810, null), f5b.b1(false, pf6.a0(null, null, 2131746784, Long.valueOf(j)), 0.66f, null), false, 2131232224, true);
                return;
            }
            this.L.u(pf6.M0(2131746810, null), pf6.M0(2131746800, null), false, 2131232224, true);
        }
    }

    @Override
    public final void U() {
    }
}
