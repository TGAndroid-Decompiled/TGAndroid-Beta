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
public class ua2 extends e implements as5, nt7 {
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
    public mja H;
    public boolean H0;
    public dsb I;
    public boolean I0;
    public dsb J;
    public boolean J0;
    public dsb K;
    public boolean K0;
    public dsb L;
    public TLRPC.ChatReactions L0;
    public s98 M;
    public TL_stories.TL_premium_boostsStatus M0;
    public dsb N;
    public boolean N0;
    public dsb O;
    public boolean O0;
    public dsb P;
    public boolean P0;
    public tsb Q;
    public final ArrayList Q0;
    public dsb R;
    public final ra2 R0;
    public LinearLayout S;
    public u89 S0;
    public LinearLayout T;
    public ValueAnimator T0;
    public dsb U;
    public dsb V;
    public dsb W;
    public dsb X;
    public dsb Y;
    public dsb Z;
    public qsa a;
    public dsb a0;
    public qd b;
    public dsb b0;
    public UndoView c;
    public sa2 c0;
    public LinearLayout d;
    public FrameLayout d0;
    public kc0 e;
    public bub e0;
    public z81 f;
    public dsb f0;
    public dsb g0;
    public AnimatorSet h;
    public qp2 h0;
    public tsb i0;
    public dsb j0;
    public tsb k0;
    public dsb l0;
    public dsb m0;
    public RadialProgressView n;
    public dsb n0;
    public dsb o0;
    public dsb p0;
    public dsb q0;
    public final pc0 r;
    public dsb r0;
    public final bs5 s;
    public tsb s0;
    public tsb t0;
    public dsb u0;
    public TLRPC.FileLocation v0;
    public pw3 w;
    public long w0;
    public u1 x;
    public TLRPC.Chat x0;
    public g5a y;
    public TLRPC.ChatFull y0;
    public TLRPC.TL_chatAdminRights z0;

    public ua2(Bundle bundle) {
        super(bundle);
        int i;
        this.Q0 = new ArrayList();
        this.R0 = new ra2(this);
        this.r = new pc0((hvb) null);
        this.w0 = bundle.getLong("chat_id", 0L);
        this.C0 = bundle.getLong("user_id", 0L);
        if (this.w0 != 0) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.w0));
            if (M0 != null && ne2.V(M0)) {
                i = 1;
            } else {
                i = 2;
            }
            this.s = new bs5(i, true, true);
            return;
        }
        this.s = new bs5(0, false, false);
    }

    public static nsa Z(ua2 ua2Var) {
        return ua2Var.simpleActionBar;
    }

    public static nsa a0(ua2 ua2Var) {
        return ua2Var.simpleActionBar;
    }

    public static SpannableStringBuilder b0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        pi4 pi4Var = new pi4(10);
        pi4Var.a.setTypeface(pl.p1("fonts/num.otf"));
        pi4Var.f = lvb.w0(null, lvb.Ck, false);
        pi4Var.n = false;
        spannableStringBuilder.setSpan(pi4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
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
    public final void P(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        pl.e3(new zi1(this, photoSize2, inputFile, inputFile2, videoSize, photoSize, d, str));
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(lvb.m6));
        hashSet.add(Integer.valueOf(lvb.yj));
        hashSet.add(Integer.valueOf(lvb.xj));
        hashSet.add(Integer.valueOf(lvb.wj));
        hashSet.add(Integer.valueOf(lvb.U7));
        hashSet.add(Integer.valueOf(lvb.T7));
        hashSet.add(Integer.valueOf(lvb.S7));
        hashSet.add(Integer.valueOf(lvb.R7));
        hashSet.add(Integer.valueOf(lvb.Q7));
        hashSet.add(Integer.valueOf(lvb.P7));
        hashSet.add(Integer.valueOf(lvb.O7));
        hashSet.add(Integer.valueOf(lvb.J7));
        hashSet.add(Integer.valueOf(lvb.B6));
        hashSet.add(Integer.valueOf(lvb.b7));
        hashSet.add(Integer.valueOf(lvb.z6));
        hashSet.add(Integer.valueOf(lvb.t8));
        hashSet.add(Integer.valueOf(lvb.A8));
        hashSet.add(Integer.valueOf(lvb.v8));
    }

    public final boolean c0(boolean z) {
        pw3 pw3Var;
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
            pw3 pw3Var2 = this.w;
            if ((pw3Var2 != null && !this.D0.first_name.equals(pw3Var2.getText().toString())) || ((editTextBoldCursor2 = this.F) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = ag6.M0(2131743322, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = M0;
                    qdVar.U = ag6.M0(2131752956, null);
                    alertDialog$Builder.j(ag6.M0(2131754201, null), new oa2(this, (byte) 0));
                    alertDialog$Builder.g(ag6.M0(2131747254, null), new oa2(this, (byte) 1));
                    showDialog(qdVar);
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
        if ((chatFull != null && ne2.T(this.x0) && this.y0.hidden_prehistory != this.K0) || (((pw3Var = this.w) != null && !this.x0.title.equals(pw3Var.getText().toString())) || (((editTextBoldCursor = this.F) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.F0 != this.x0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = ag6.M0(2131743322, "UserRestrictionsApplyChanges");
                qd qdVar2 = alertDialog$Builder2.a;
                qdVar2.S = M02;
                if (this.J0) {
                    qdVar2.U = ag6.M0(2131752263, "ChannelSettingsChangedAlert");
                } else {
                    qdVar2.U = ag6.M0(2131749147, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(ag6.M0(2131754201, "ApplyTheme"), new oa2(this, (byte) 2));
                alertDialog$Builder2.g(ag6.M0(2131747254, "PassportDiscard"), new oa2(this, (byte) 3));
                showDialog(qdVar2);
            }
            return false;
        }
        return true;
    }

    @Override
    public final android.view.View createView(android.content.Context r38) {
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
        ArrayList arrayList = (ArrayList) getMessagesController().J2.f(-this.w0);
        if (arrayList != null && !arrayList.isEmpty()) {
            e97 e97Var = (e97) a10.g(1, arrayList);
            if (!TextUtils.isEmpty(e97Var.z)) {
                str = e97Var.z.toString();
            } else if (!TextUtils.isEmpty(e97Var.v)) {
                str = e97Var.v.toString();
            } else {
                str = "";
            }
        } else {
            str = null;
        }
        TLRPC.ChatFull chatFull = this.y0;
        if (chatFull != null && !chatFull.has_welcome_messages && str == null) {
            str = ag6.M0(2131742391, null);
        }
        this.f0.u(ag6.M0(2131742397, null), str, false, 2131231933, true);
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
        kh7.s1(this.currentAccount).a4.edit().putInt("boostingappearance", kh7.s1(this.currentAccount).a4.getInt("boostingappearance", 0) + 1).apply();
    }

    public final void g0(qd qdVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, long j, xh1 xh1Var) {
        qdVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        u86 u86Var = new u86(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        u86Var.m1(xh1Var);
        u86Var.l1(tL_premium_boostsStatus, true);
        u86Var.n1(j);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            u86Var.H2 = new fz1(this, M0, (byte) 24);
        }
        showDialog(u86Var);
    }

    @Override
    public final pj8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override
    public final g5a getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        sa2 sa2Var = this.c0;
        int i = lvb.i6;
        arrayList.add(new lwb(sa2Var, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(this.c0, 4, new Class[]{dsb.class}, new String[]{"textView"}, (Drawable[]) null, (kwb) null, lvb.u6));
        arrayList.add(new lwb(this.c0, 0, new Class[]{dsb.class}, new String[]{"imageView"}, (Drawable[]) null, (kwb) null, lvb.v6));
        arrayList.add(new lwb(this.U, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(this.X, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(this.W, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        dsb dsbVar = this.V;
        if (dsbVar != null) {
            arrayList.add(new lwb(dsbVar, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        }
        arrayList.add(new lwb(this.Y, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(this.Z, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(this.J, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(this.O, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(this.I, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.k6));
        arrayList.add(new lwb(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.l6));
        LinearLayout linearLayout = this.E;
        int i2 = lvb.d6;
        arrayList.add(new lwb(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i2));
        arrayList.add(new lwb(this.G, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i2));
        arrayList.add(new lwb(this.d0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i2));
        arrayList.add(new lwb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i2));
        arrayList.add(new lwb(this.S, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i2));
        arrayList.add(new lwb(this.e0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(this.e0, 4, new Class[]{bub.class}, new String[]{"textView"}, (Drawable[]) null, (kwb) null, lvb.p7));
        arrayList.add(new lwb((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(this.P, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        dsb dsbVar2 = this.L;
        if (dsbVar2 != null) {
            arrayList.add(new lwb(dsbVar2, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        }
        dsb dsbVar3 = this.b0;
        if (dsbVar3 != null) {
            arrayList.add(new lwb(dsbVar3, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        }
        return arrayList;
    }

    public final void h0(FrameLayout frameLayout, View view) {
        SpannableStringBuilder U2;
        if (!this.G0) {
            TLRPC.ChatFull chatFull = this.y0;
            if (chatFull != null && chatFull.linked_chat_id != 0) {
                U2 = pl.U2(ag6.M0(2131752238, "ChannelTopicsDiscussionForbidden"));
            } else {
                U2 = pl.U2(ag6.G(getMessagesController().n4.z1.f(), "ChannelTopicsForbidden", new Object[0]));
            }
            c41.b0(this).Q(2131624292, 36, U2).j();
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
        op0 op0Var = new op0(this, view, (byte) 1);
        eVar.c = z;
        eVar.d = z2;
        eVar.e = z3;
        eVar.h = op0Var;
        presentFragment((e) eVar);
    }

    public final void i0() {
        int i = this.currentAccount;
        TL_bots.BotVerifierSettings botVerifierSettings = this.E0.bot_info.verifier_settings;
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        Bundle j = tg4.j(16, "onlySelect", "dialogsType", true);
        j.putBoolean("resetDelegate", false);
        rl3 rl3Var = new rl3(j);
        rl3Var.setCurrentAccount(i);
        rl3Var.E2 = new of(rl3Var, i, this.C0, botVerifierSettings);
        S.presentFragment(rl3Var);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(long j, long j2) {
        kh7.s1(this.currentAccount).Z2(j, j2, true, false, new ba2(this, (byte) 1));
    }

    public final void k0() {
        this.P0 = true;
        rt7 f = rt7.f(this.currentAccount);
        int i = kh7.u5;
        f.k(2, 2);
    }

    public final void l0() {
        this.v0 = null;
        long j = this.C0;
        if (j == 0) {
            kh7.s1(this.currentAccount).z(this.w0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
            tL_photos_updateProfilePhoto.bot = getMessagesController().o1(j);
            tL_photos_updateProfilePhoto.flags |= 2;
            tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
            getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new na2(this, (byte) 2));
        }
        s0(false, true);
        kc0 kc0Var = this.e;
        Object obj = this.D0;
        if (obj == null) {
            obj = this.x0;
        }
        kc0Var.n(null, null, this.r, obj);
        this.S0.I(0);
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
        this.S0.I(0);
        this.S0.L(43);
        this.c0.e.d();
    }

    public final void o0() {
        pw3 pw3Var;
        boolean z;
        boolean z2;
        String str;
        String str2;
        if (!this.O0 && (pw3Var = this.w) != null) {
            if (pw3Var.a.length() == 0) {
                Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                pl.B3(this.w);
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
                this.b = new qd(3, null, getParentActivity());
                this.b.setOnCancelListener(new fu0(this, getConnectionsManager().sendRequest(setbotinfo, new yl(this, setbotinfo, (byte) 20)), (byte) 4));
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
                        getMessagesController().q5(this.w0, this.K0);
                    }
                }
                if (this.s.g()) {
                    this.N0 = true;
                    qd qdVar = new qd(3, null, getParentActivity());
                    this.b = qdVar;
                    qdVar.setOnCancelListener(new bt0(this, (byte) 6));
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
                    kh7 messagesController = getMessagesController();
                    long j = this.w0;
                    String obj = this.F.getText().toString();
                    TLRPC.ChatFull chatFull3 = this.y0;
                    messagesController.getClass();
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = messagesController.j1(-j);
                    tL_messages_editChatAbout.about = obj;
                    messagesController.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new oa5(messagesController, chatFull3, obj, (byte) 20), 64);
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
                            if ((fragmentStack.get(i) instanceof bw1) && ((bw1) fragmentStack.get(i)).getArguments().getLong("chat_id") == this.w0) {
                                ((ActionBarLayout) getParentLayout()).a0(i);
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", this.w0);
                                zo5 parentLayout = getParentLayout();
                                HashSet hashSet = f7c.s1;
                                ((ActionBarLayout) parentLayout).b(i, f7c.F0(getMessagesController(), getMessagesStorage(), bundle));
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
        pw3 pw3Var = this.w;
        if (pw3Var != null && pw3Var.e) {
            if (z) {
                pw3Var.m(true);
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
        bs5 bs5Var = this.s;
        if (bs5Var != null) {
            bs5Var.c();
        }
        if (this.x0 != null) {
            getNotificationCenter().n(this, rt7.V);
            getNotificationCenter().n(this, rt7.w5);
            getNotificationCenter().n(this, rt7.c5);
            getNotificationCenter().n(this, rt7.P3);
        } else {
            getNotificationCenter().n(this, rt7.G0);
            if (this.D0.bot) {
                getNotificationCenter().n(this, rt7.F3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, rt7.A1);
        getNotificationCenter().n(this, rt7.d1);
        pw3 pw3Var = this.w;
        if (pw3Var != null) {
            pw3Var.q();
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
            ((em) obj).n(null);
        }
        pw3 pw3Var = this.w;
        if (pw3Var != null) {
            pw3Var.u();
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
        pw3 pw3Var = this.w;
        if (pw3Var != null) {
            pw3Var.v();
            this.w.getEditText().requestFocus();
        }
        t0();
        pl.X2(getParentActivity(), this.classGuid);
        u0(true, true);
        this.s.k();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.F;
            if (editTextBoldCursor != null) {
                jwb.l(editTextBoldCursor, 30, lvb.G6, null);
            }
            kc0 kc0Var = this.e;
            if (kc0Var != null) {
                kc0Var.invalidate();
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public final void p0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ua2.p0():void");
    }

    public final void q0(TLRPC.ChatFull chatFull) {
        boolean z;
        em emVar;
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
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) sw6.d0(nic.t0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (tL_availableReaction != null) {
                                emVar = em.l(nic.t0, em.f(), tL_availableReaction.activate_animation);
                            }
                        } else if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                            emVar = em.m(nic.t0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, em.f());
                        } else {
                            emVar = null;
                        }
                        if (emVar != null) {
                            arrayList2.add(emVar);
                            emVar.a(null);
                        }
                    }
                } else if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                    ArrayList arrayList4 = sw6.d0(nic.t0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction2 != null) {
                            em l = em.l(nic.t0, em.f(), tL_availableReaction2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.a0 != null && getMessagesController().n4.N2.f && ne2.V(this.x0)) {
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
            dsb dsbVar = this.o0;
            int i2 = 0;
            if (dsbVar != null) {
                if (this.E0 == null) {
                    z = true;
                } else {
                    z = false;
                }
                dsbVar.h(45, z, true);
                TLRPC.UserFull userFull2 = this.E0;
                if (userFull2 != null) {
                    dsb dsbVar2 = this.o0;
                    if (userFull2.starref_program == null) {
                        format = ag6.M0(2131754330, null);
                    } else {
                        format = String.format(Locale.US, "%.1f%%", Float.valueOf(starrefprogram.commission_permille / 10.0f));
                    }
                    dsbVar2.w(format, false);
                }
            }
            dsb dsbVar3 = this.u0;
            if (dsbVar3 != null) {
                TLRPC.UserFull userFull3 = this.E0;
                if (userFull3 != null && (botInfo2 = userFull3.bot_info) != null && botInfo2.verifier_settings != null) {
                    i = 0;
                } else {
                    i = 8;
                }
                dsbVar3.setVisibility(i);
            }
            tsb tsbVar = this.t0;
            if (tsbVar != null) {
                TLRPC.UserFull userFull4 = this.E0;
                if (userFull4 == null || (botInfo = userFull4.bot_info) == null || botInfo.verifier_settings == null) {
                    i2 = 8;
                }
                tsbVar.setVisibility(i2);
            }
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        bs5 bs5Var = this.s;
        if (bs5Var != null) {
            bs5Var.f = bundle.getString("path");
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
            this.h.addListener(new z7((byte) 16, this, z));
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
        bs5 bs5Var = this.s;
        if (bs5Var != null && (str = bs5Var.f) != null) {
            bundle.putString("path", str);
        }
        pw3 pw3Var = this.w;
        if (pw3Var != null) {
            String obj = pw3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    public final void t0() {
        dsb dsbVar;
        dsb dsbVar2;
        boolean z;
        ja8 ja8Var;
        int v0;
        boolean o;
        int i;
        ArrayList<Integer> arrayList;
        int i2;
        int i3;
        s98 s98Var = this.M;
        if (s98Var != null) {
            TLRPC.Chat chat = this.x0;
            dsb dsbVar3 = this.O;
            if ((dsbVar3 != null && dsbVar3.getVisibility() == 0) || (((dsbVar = this.R) != null && dsbVar.getVisibility() == 0) || ((ne2.n0(this.x0) && ne2.N(this.x0)) || ((dsbVar2 = this.N) != null && dsbVar2.getVisibility() == 0)))) {
                z = true;
            } else {
                z = false;
            }
            Paint paint = s98Var.n;
            int i4 = s98Var.a;
            hvb hvbVar = s98Var.d;
            if (chat != null) {
                s98Var.w = z;
                ah7 ah7Var = null;
                s98Var.r = new asb(ux3.m(chat.title, lvb.o2.getFontMetricsInt(), false, null, 0), 13.0f, pl.o());
                ja8 ja8Var2 = s98Var.x;
                if (ja8Var2 != null) {
                    ja8Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = chat.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i5 = ja8.j;
                    int i6 = tL_emojiStatusCollectible.center_color | (-16777216);
                    ja8Var = new ja8(i6, i6, i6, tL_emojiStatusCollectible.document_id);
                    s98Var.x = ja8Var;
                } else {
                    if (ne2.I(chat) >= 0) {
                        ja8 c = ja8.c(i4, ne2.I(chat));
                        c.a = pl.M(11.0f);
                        c.d();
                        ja8Var = c;
                    } else {
                        ja8Var = null;
                    }
                    s98Var.x = ja8Var;
                }
                if (ja8Var != null) {
                    ja8Var.e(s98Var);
                }
                TLRPC.PeerColor peerColor = chat.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    if (hvbVar != null) {
                        o = hvbVar.b();
                    } else {
                        o = lvb.I.o();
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
                    s98Var.r.m(i);
                    paint.setColor(lvb.p1(0.1f, i));
                    ja8 ja8Var3 = new ja8(intValue, i2, i3, tL_peerColorCollectible.gift_emoji_id);
                    ja8Var3.a = pl.M(11.0f);
                    ja8Var3.d();
                    s98Var.y = ja8Var3;
                    ja8Var3.e(s98Var);
                    return;
                }
                int F = ne2.F(chat);
                if (F < 7) {
                    int i7 = lvb.r8[F];
                    s98Var.s = i7;
                    v0 = lvb.v0(i7, hvbVar);
                } else {
                    bh7 bh7Var = kh7.s1(nic.t0).H3;
                    if (bh7Var != null) {
                        ah7Var = bh7Var.d(F);
                    }
                    if (ah7Var != null) {
                        s98Var.s = -1;
                        v0 = ah7Var.f();
                    } else {
                        int i8 = lvb.r8[0];
                        s98Var.s = i8;
                        v0 = lvb.v0(i8, hvbVar);
                    }
                }
                s98Var.r.m(v0);
                paint.setColor(lvb.p1(0.1f, v0));
                ja8 a = ja8.a(i4, F);
                a.a = pl.M(11.0f);
                a.d();
                s98Var.y = a;
                a.e(s98Var);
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
        dsb dsbVar;
        TLRPC.ChatFull chatFull;
        String str2;
        int i10;
        String M0;
        dsb dsbVar2;
        dsb dsbVar3;
        boolean z13;
        dsb dsbVar4;
        dsb dsbVar5;
        boolean z14;
        String str3;
        int i11;
        String format;
        dsb dsbVar6;
        dsb dsbVar7;
        boolean z15;
        boolean z16;
        boolean z17;
        int i12;
        int i13;
        dsb dsbVar8;
        dsb dsbVar9;
        dsb dsbVar10;
        TLRPC.Chat M02;
        if (z && (M02 = getMessagesController().M0(Long.valueOf(this.w0))) != null) {
            this.x0 = M02;
        }
        boolean t0 = ne2.t0(this.x0);
        tsb tsbVar = this.Q;
        if (tsbVar != null) {
            if (this.J == null && (((dsbVar8 = this.K) == null || dsbVar8.getVisibility() != 0) && (((dsbVar9 = this.O) == null || dsbVar9.getVisibility() != 0) && ((dsbVar10 = this.I) == null || dsbVar10.getVisibility() != 0)))) {
                i13 = 8;
            } else {
                i13 = 0;
            }
            tsbVar.setVisibility(i13);
        }
        dsb dsbVar11 = this.Z;
        if (dsbVar11 != null) {
            if (ne2.T(this.x0)) {
                i12 = 0;
            } else {
                i12 = 8;
            }
            dsbVar11.setVisibility(i12);
        }
        dsb dsbVar12 = this.K;
        if (dsbVar12 != null) {
            TLRPC.ChatFull chatFull2 = this.y0;
            if (chatFull2 != null && (this.J0 || chatFull2.linked_chat_id != 0)) {
                dsbVar12.setVisibility(0);
                if (this.y0.linked_chat_id == 0) {
                    this.K.u(ag6.M0(2131751346, "Discussion"), ag6.M0(2131751338, "DiscussionInfoShort"), false, 2131232120, true);
                } else {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(this.y0.linked_chat_id));
                    if (M03 == null) {
                        this.K.setVisibility(8);
                    } else if (this.J0) {
                        String K = ne2.K(M03, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        dsb dsbVar13 = this.K;
                        if (isEmpty) {
                            dsbVar13.u(ag6.M0(2131751346, "Discussion"), M03.title, false, 2131232120, true);
                        } else {
                            dsbVar13.u(ag6.M0(2131751346, "Discussion"), a10.i("@", K), false, 2131232120, true);
                        }
                    } else {
                        String K2 = ne2.K(M03, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        dsb dsbVar14 = this.K;
                        if (isEmpty2) {
                            String M04 = ag6.M0(2131748626, "LinkedChannel");
                            String str4 = M03.title;
                            dsb dsbVar15 = this.R;
                            if (dsbVar15 != null && dsbVar15.getVisibility() == 0) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            dsbVar14.u(M04, str4, false, 2131232096, z17);
                        } else {
                            String M05 = ag6.M0(2131748626, "LinkedChannel");
                            String i14 = a10.i("@", K2);
                            dsb dsbVar16 = this.R;
                            if (dsbVar16 != null && dsbVar16.getVisibility() == 0) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            dsbVar14.u(M05, i14, false, 2131232096, z16);
                        }
                    }
                }
            } else {
                dsbVar12.setVisibility(8);
            }
        }
        dsb dsbVar17 = this.I;
        if (dsbVar17 != null) {
            TLRPC.ChatFull chatFull3 = this.y0;
            if (chatFull3 != null && chatFull3.can_set_location) {
                dsbVar17.setVisibility(0);
                TLRPC.ChannelLocation channelLocation = this.y0.location;
                boolean z18 = channelLocation instanceof TLRPC.TL_channelLocation;
                dsb dsbVar18 = this.I;
                if (z18) {
                    dsbVar18.q(ag6.M0(2131753946, "AttachLocation"), ((TLRPC.TL_channelLocation) channelLocation).address, z2, true);
                } else {
                    dsbVar18.q(ag6.M0(2131753946, "AttachLocation"), "Unknown address", z2, true);
                }
            } else {
                dsbVar17.setVisibility(8);
            }
        }
        if (this.J != null) {
            TLRPC.ChatFull chatFull4 = this.y0;
            if (chatFull4 != null && (chatFull4.location instanceof TLRPC.TL_channelLocation)) {
                if (!t0) {
                    format = ag6.M0(2131743525, "TypeLocationGroupEdit");
                } else {
                    format = String.format(a10.k(new StringBuilder("https://"), getMessagesController().P2, "/%s"), ne2.K(this.x0, false));
                }
                String str5 = format;
                dsb dsbVar19 = this.J;
                String M06 = ag6.M0(2131743526, "TypeLocationGroup");
                dsb dsbVar20 = this.O;
                if ((dsbVar20 != null && dsbVar20.getVisibility() == 0) || (((dsbVar6 = this.K) != null && dsbVar6.getVisibility() == 0) || ((dsbVar7 = this.R) != null && dsbVar7.getVisibility() == 0))) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                dsbVar19.u(M06, str5, false, 2131232096, z15);
            } else {
                boolean z19 = this.x0.noforwards;
                if (this.J0) {
                    if (!t0) {
                        if (z19) {
                            str3 = "TypePrivateRestrictedForwards";
                            i11 = 2131743517;
                        } else {
                            str3 = "TypePrivate";
                            i11 = 2131743520;
                        }
                    } else {
                        str3 = "TypePublic";
                        i11 = 2131743516;
                    }
                    M0 = ag6.M0(i11, str3);
                } else {
                    if (!t0) {
                        if (z19) {
                            str2 = "TypePrivateGroupRestrictedForwards";
                            i10 = 2131743518;
                        } else {
                            str2 = "TypePrivateGroup";
                            i10 = 2131743519;
                        }
                    } else {
                        str2 = "TypePublicGroup";
                        i10 = 2131743515;
                    }
                    M0 = ag6.M0(i10, str2);
                }
                String str6 = M0;
                boolean z20 = this.J0;
                dsb dsbVar21 = this.J;
                if (z20) {
                    String M07 = ag6.M0(2131752234, "ChannelType");
                    dsb dsbVar22 = this.O;
                    if ((dsbVar22 != null && dsbVar22.getVisibility() == 0) || (((dsbVar4 = this.K) != null && dsbVar4.getVisibility() == 0) || ((dsbVar5 = this.R) != null && dsbVar5.getVisibility() == 0))) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    dsbVar21.u(M07, str6, false, 2131232096, z14);
                } else {
                    String M08 = ag6.M0(2131749138, "GroupType");
                    dsb dsbVar23 = this.O;
                    if ((dsbVar23 != null && dsbVar23.getVisibility() == 0) || (((dsbVar2 = this.K) != null && dsbVar2.getVisibility() == 0) || ((dsbVar3 = this.R) != null && dsbVar3.getVisibility() == 0))) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    dsbVar21.u(M08, str6, false, 2131232183, z13);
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
            String M09 = ag6.M0(i8, str);
            dsb dsbVar24 = this.O;
            String M010 = ag6.M0(2131752186, "ChatHistoryShort");
            if (this.R != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            dsbVar24.u(M010, M09, z2, 2131232120, z11);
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
                        this.O.setTranslationY((-dsbVar.getHeight()) / 2.0f);
                    }
                    this.O.setVisibility(0);
                    for (int i17 = 0; i17 < arrayList.size(); i17++) {
                        ((View) arrayList.get(i17)).setTranslationY((1.0f - this.O.getAlpha()) * (-this.O.getHeight()));
                    }
                    dsb dsbVar25 = this.O;
                    if (z2) {
                        float alpha = dsbVar25.getAlpha();
                        if (z12) {
                            f3 = 1.0f;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f3);
                        this.T0 = ofFloat;
                        ofFloat.addUpdateListener(new tk(this, arrayList, (byte) 9));
                        this.T0.addListener(new dx(this, z12, arrayList, (byte) 2));
                        this.T0.setDuration(320L);
                        this.T0.setInterpolator(j63.h);
                        this.T0.start();
                    } else {
                        if (z12) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        dsbVar25.setAlpha(f);
                        dsb dsbVar26 = this.O;
                        float f5 = (-dsbVar26.getHeight()) / 2.0f;
                        if (z12) {
                            f2 = 0.0f;
                        } else {
                            f2 = 1.0f;
                        }
                        dsbVar26.setTranslationY(f5 * f2);
                        dsb dsbVar27 = this.O;
                        if (!z12) {
                            f4 = 0.0f;
                        }
                        dsbVar27.setScaleY((f4 * 0.8f) + 0.2f);
                        dsb dsbVar28 = this.O;
                        if (z12) {
                            i9 = 0;
                        } else {
                            i9 = 8;
                        }
                        dsbVar28.setVisibility(i9);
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
                dsb dsbVar29 = this.V;
                if (dsbVar29 != null) {
                    if (dsbVar29.getParent() == null) {
                        i = 0;
                        this.S.addView(this.V, this.S.indexOfChild(this.U) + 1, j0f.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    dsb dsbVar30 = this.V;
                    if (this.y0.requests_pending > 0) {
                        i7 = i;
                    } else {
                        i7 = 8;
                    }
                    dsbVar30.setVisibility(i7);
                } else {
                    i = 0;
                }
                if (this.J0 && !ne2.Y(this.x0)) {
                    dsb dsbVar31 = this.U;
                    String M011 = ag6.M0(2131752247, "ChannelSubscribers");
                    Object[] objArr = new Object[1];
                    objArr[i] = Integer.valueOf(this.y0.participants_count);
                    dsbVar31.u(M011, String.format("%d", objArr), false, 2131232183, true);
                    dsb dsbVar32 = this.Y;
                    CharSequence M012 = ag6.M0(2131752419, null);
                    TLRPC.ChatFull chatFull5 = this.y0;
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = Integer.valueOf(Math.max(chatFull5.banned_count, chatFull5.kicked_count));
                    CharSequence format2 = String.format("%d", objArr2);
                    dsb dsbVar33 = this.Z;
                    if (dsbVar33 != null && dsbVar33.getVisibility() == 0) {
                        z10 = 1;
                    } else {
                        z10 = i;
                    }
                    dsbVar32.u(M012, format2, false, 2131232423, z10);
                    z3 = z2;
                } else {
                    boolean T = ne2.T(this.x0);
                    dsb dsbVar34 = this.U;
                    if (T) {
                        CharSequence M013 = ag6.M0(2131752341, "ChannelMembers");
                        Object[] objArr3 = new Object[1];
                        objArr3[i] = Integer.valueOf(this.y0.participants_count);
                        dsbVar34.u(M013, String.format("%d", objArr3), false, 2131232183, true);
                    } else {
                        CharSequence M014 = ag6.M0(2131752341, "ChannelMembers");
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(this.y0.participants.participants.size());
                        CharSequence format3 = String.format("%d", objArr4);
                        if (this.V.getVisibility() == 0) {
                            z7 = 1;
                        } else {
                            z7 = i;
                        }
                        dsbVar34.u(M014, format3, false, 2131232183, z7);
                    }
                    TLRPC.Chat chat = this.x0;
                    if (chat.gigagroup && !ne2.Y(chat)) {
                        dsb dsbVar35 = this.Y;
                        CharSequence M015 = ag6.M0(2131752419, null);
                        TLRPC.ChatFull chatFull6 = this.y0;
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(Math.max(chatFull6.banned_count, chatFull6.kicked_count));
                        CharSequence format4 = String.format("%d", objArr5);
                        dsb dsbVar36 = this.Z;
                        if (dsbVar36 != null && dsbVar36.getVisibility() == 0) {
                            z9 = 1;
                        } else {
                            z9 = i;
                        }
                        dsbVar35.u(M015, format4, false, 2131232423, z9);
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
                        dsb dsbVar37 = this.Y;
                        String M016 = ag6.M0(2131752295, null);
                        Integer valueOf = Integer.valueOf(i4);
                        Integer valueOf2 = Integer.valueOf(i5);
                        Object[] objArr6 = new Object[2];
                        objArr6[i] = valueOf;
                        objArr6[1] = valueOf2;
                        dsbVar37.u(M016, String.format("%d/%d", objArr6), z2, 2131232284, true);
                        z3 = z2;
                    }
                    dsb dsbVar38 = this.V;
                    if (dsbVar38 != null) {
                        CharSequence M017 = ag6.M0(2131748378, "MemberRequests");
                        Object[] objArr7 = new Object[1];
                        objArr7[i] = Integer.valueOf(this.y0.requests_pending);
                        CharSequence format5 = String.format("%d", objArr7);
                        dsb dsbVar39 = this.Z;
                        if (dsbVar39 != null && dsbVar39.getVisibility() == 0) {
                            z8 = 1;
                        } else {
                            z8 = i;
                        }
                        dsbVar38.u(M017, format5, false, 2131232348, z8);
                    }
                }
                dsb dsbVar40 = this.X;
                String M018 = ag6.M0(2131752484, "ChannelAdministrators");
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
                dsbVar40.u(M018, String.format("%d", objArr8), false, 2131232057, true);
            } else {
                z3 = z2;
                i = 0;
                if (this.J0 && !ne2.Y(this.x0)) {
                    this.U.o(2131232183, ag6.M0(2131752247, "ChannelSubscribers"), true);
                    dsb dsbVar41 = this.Y;
                    String M019 = ag6.M0(2131752419, null);
                    dsb dsbVar42 = this.Z;
                    if (dsbVar42 != null && dsbVar42.getVisibility() == 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    dsbVar41.o(2131232098, M019, z6);
                } else {
                    dsb dsbVar43 = this.U;
                    String M020 = ag6.M0(2131752341, "ChannelMembers");
                    dsb dsbVar44 = this.Z;
                    if (dsbVar44 != null && dsbVar44.getVisibility() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    dsbVar43.o(2131232183, M020, z4);
                    boolean z23 = this.x0.gigagroup;
                    dsb dsbVar45 = this.Y;
                    if (z23) {
                        String M021 = ag6.M0(2131752419, null);
                        dsb dsbVar46 = this.Z;
                        if (dsbVar46 != null && dsbVar46.getVisibility() == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        dsbVar45.o(2131232098, M021, z5);
                    } else {
                        dsbVar45.o(2131232284, ag6.M0(2131752295, null), true);
                    }
                }
                this.X.o(2131232057, ag6.M0(2131752484, "ChannelAdministrators"), true);
            }
            dsb dsbVar47 = this.P;
            if (ne2.w(1, this.x0)) {
                i2 = i;
            } else {
                i2 = 8;
            }
            dsbVar47.setVisibility(i2);
            x0(z3);
            if (this.y0 != null && ne2.y(3, this.x0) && (!t0 || !this.x0.creator)) {
                int i22 = this.y0.invitesCount;
                dsb dsbVar48 = this.W;
                if (i22 > 0) {
                    dsbVar48.u(ag6.M0(2131748886, "InviteLinks"), Integer.toString(this.y0.invitesCount), false, 2131232212, true);
                } else {
                    dsbVar48.u(ag6.M0(2131748886, "InviteLinks"), "1", false, 2131232212, true);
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
                            rt7.e().j(bw1Var.fa);
                        }
                        if (z && !this.H0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.w0);
                            ((ActionBarLayout) getParentLayout()).b(i, new f7c(bundle));
                            i++;
                        }
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof f7c)) {
                    f7c f7cVar = (f7c) fragmentStack.get(i);
                    if (f7cVar.f() != null && f7cVar.f().id == this.w0) {
                        ((ActionBarLayout) getParentLayout()).c0(f7cVar, false);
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
            this.l0.u(ag6.M0(2131752977, null), ag6.a0(null, null, 2131752976, Integer.valueOf(i), Integer.valueOf(this.D0.usernames.size())), false, 2131232212, true);
            return;
        }
        this.l0.u(ag6.M0(2131752978, null), "t.me/" + this.D0.username, false, 2131232212, true);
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
                        str2 = ag6.M0(2131746053, null);
                    } else {
                        str2 = String.valueOf(i);
                    }
                } else {
                    int min = Math.min(getMediaDataController().n.size(), i);
                    if (min == 0) {
                        str2 = ag6.M0(2131746053, null);
                    } else {
                        str2 = ag6.a0(null, null, 2131746058, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
                    }
                }
            } else {
                str2 = ag6.M0(2131746060, null);
            }
        } else {
            String M0 = ag6.M0(2131746053, null);
            if (N0 != null && N0.paid_reactions_available) {
                str2 = "1";
            } else {
                str = M0;
                this.P.u(ag6.M0(2131746061, null), str, z, 2131232332, true);
            }
        }
        str = str2;
        this.P.u(ag6.M0(2131746061, null), str, z, 2131232332, true);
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
                this.L.u(ag6.M0(2131746770, null), t6b.b1(false, ag6.a0(null, null, 2131746744, Long.valueOf(j)), 0.66f, null), false, 2131232224, true);
                return;
            }
            this.L.u(ag6.M0(2131746770, null), ag6.M0(2131746760, null), false, 2131232224, true);
        }
    }

    @Override
    public final void U() {
    }
}
