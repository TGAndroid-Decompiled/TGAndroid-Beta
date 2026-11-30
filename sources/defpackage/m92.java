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
public class m92 extends e implements xo5, ap7 {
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
    public efa H;
    public boolean H0;
    public hnb I;
    public boolean I0;
    public hnb J;
    public boolean J0;
    public hnb K;
    public boolean K0;
    public hnb L;
    public TLRPC.ChatReactions L0;
    public j58 M;
    public TL_stories.TL_premium_boostsStatus M0;
    public hnb N;
    public boolean N0;
    public hnb O;
    public boolean O0;
    public hnb P;
    public boolean P0;
    public xnb Q;
    public final ArrayList Q0;
    public hnb R;
    public final j92 R0;
    public LinearLayout S;
    public j49 S0;
    public LinearLayout T;
    public ValueAnimator T0;
    public hnb U;
    public hnb V;
    public hnb W;
    public hnb X;
    public hnb Y;
    public hnb Z;
    public yna a;
    public hnb a0;
    public hd b;
    public hnb b0;
    public UndoView c;
    public k92 c0;
    public LinearLayout d;
    public FrameLayout d0;
    public mb0 e;
    public gpb e0;
    public b81 f;
    public hnb f0;
    public hnb g0;
    public AnimatorSet h;
    public io2 h0;
    public xnb i0;
    public hnb j0;
    public xnb k0;
    public hnb l0;
    public hnb m0;
    public RadialProgressView n;
    public hnb n0;
    public hnb o0;
    public hnb p0;
    public hnb q0;
    public final rb0 r;
    public hnb r0;
    public final yo5 s;
    public xnb s0;
    public xnb t0;
    public hnb u0;
    public TLRPC.FileLocation v0;
    public su3 w;
    public long w0;
    public u1 x;
    public TLRPC.Chat x0;
    public y0a y;
    public TLRPC.ChatFull y0;
    public TLRPC.TL_chatAdminRights z0;

    public m92(Bundle bundle) {
        super(bundle);
        int i;
        this.Q0 = new ArrayList();
        this.R0 = new j92(this);
        this.r = new rb0((kqb) null);
        this.w0 = bundle.getLong("chat_id", 0L);
        this.C0 = bundle.getLong("user_id", 0L);
        if (this.w0 != 0) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.w0));
            if (M0 != null && fd2.V(M0)) {
                i = 1;
            } else {
                i = 2;
            }
            this.s = new yo5(i, true, true);
            return;
        }
        this.s = new yo5(0, false, false);
    }

    public static vna X(m92 m92Var) {
        return m92Var.simpleActionBar;
    }

    public static vna Y(m92 m92Var) {
        return m92Var.simpleActionBar;
    }

    public static SpannableStringBuilder Z(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        ig4 ig4Var = new ig4(10);
        ig4Var.a.setTypeface(gl.o1("fonts/num.otf"));
        ig4Var.f = pqb.w0(null, pqb.Ck, false);
        ig4Var.n = false;
        spannableStringBuilder.setSpan(ig4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public static String c0(TLRPC.User user) {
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
    public final void G(float f) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override
    public final void N(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.n;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override
    public final void T(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        gl.d3(new ai1(this, photoSize2, inputFile, inputFile2, videoSize, photoSize, d, str));
    }

    public final boolean a0(boolean z) {
        su3 su3Var;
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
            su3 su3Var2 = this.w;
            if ((su3Var2 != null && !this.D0.first_name.equals(su3Var2.getText().toString())) || ((editTextBoldCursor2 = this.F) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = sc6.M0(2131743373, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    hdVar.U = sc6.M0(2131752956, null);
                    alertDialog$Builder.j(sc6.M0(2131754201, null), new g92(this, (byte) 0));
                    alertDialog$Builder.g(sc6.M0(2131747299, null), new g92(this, (byte) 1));
                    showDialog(hdVar);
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
        if ((chatFull != null && fd2.T(this.x0) && this.y0.hidden_prehistory != this.K0) || (((su3Var = this.w) != null && !this.x0.title.equals(su3Var.getText().toString())) || (((editTextBoldCursor = this.F) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.F0 != this.x0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = sc6.M0(2131743373, "UserRestrictionsApplyChanges");
                hd hdVar2 = alertDialog$Builder2.a;
                hdVar2.S = M02;
                if (this.J0) {
                    hdVar2.U = sc6.M0(2131752263, "ChannelSettingsChangedAlert");
                } else {
                    hdVar2.U = sc6.M0(2131749147, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(sc6.M0(2131754201, "ApplyTheme"), new g92(this, (byte) 2));
                alertDialog$Builder2.g(sc6.M0(2131747299, "PassportDiscard"), new g92(this, (byte) 3));
                showDialog(hdVar2);
            }
            return false;
        }
        return true;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.m6));
        hashSet.add(Integer.valueOf(pqb.yj));
        hashSet.add(Integer.valueOf(pqb.xj));
        hashSet.add(Integer.valueOf(pqb.wj));
        hashSet.add(Integer.valueOf(pqb.U7));
        hashSet.add(Integer.valueOf(pqb.T7));
        hashSet.add(Integer.valueOf(pqb.S7));
        hashSet.add(Integer.valueOf(pqb.R7));
        hashSet.add(Integer.valueOf(pqb.Q7));
        hashSet.add(Integer.valueOf(pqb.P7));
        hashSet.add(Integer.valueOf(pqb.O7));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.B6));
        hashSet.add(Integer.valueOf(pqb.b7));
        hashSet.add(Integer.valueOf(pqb.z6));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
    }

    public final void b0() {
        String str;
        if (this.f0 == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) getMessagesController().H2.f(-this.w0);
        if (arrayList != null && !arrayList.isEmpty()) {
            y57 y57Var = (y57) b00.g(1, arrayList);
            if (!TextUtils.isEmpty(y57Var.z)) {
                str = y57Var.z.toString();
            } else if (!TextUtils.isEmpty(y57Var.v)) {
                str = y57Var.v.toString();
            } else {
                str = "";
            }
        } else {
            str = null;
        }
        TLRPC.ChatFull chatFull = this.y0;
        if (chatFull != null && !chatFull.has_welcome_messages && str == null) {
            str = sc6.M0(2131742515, null);
        }
        this.f0.u(sc6.M0(2131742521, null), str, false, 2131231933, true);
    }

    @Override
    public final android.view.View createView(android.content.Context r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m92.createView(android.content.Context):android.view.View");
    }

    public final void d0() {
        yh1 yh1Var = new yh1(-this.x0.id);
        yh1Var.m0 = this;
        presentFragment(yh1Var);
        ce7.s1(this.currentAccount).Y3.edit().putInt("boostingappearance", ce7.s1(this.currentAccount).Y3.getInt("boostingappearance", 0) + 1).apply();
    }

    @Override
    public final void didReceivedNotification(int r13, int r14, java.lang.Object... r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m92.didReceivedNotification(int, int, java.lang.Object[]):void");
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

    public final void e0(hd hdVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, long j, yg1 yg1Var) {
        hdVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        o56 o56Var = new o56(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        o56Var.s1(yg1Var);
        o56Var.r1(tL_premium_boostsStatus, true);
        o56Var.t1(j);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            o56Var.L2 = new gy1(this, M0, (byte) 25);
        }
        showDialog(o56Var);
    }

    @Override
    public final boolean f() {
        return true;
    }

    public final void f0(FrameLayout frameLayout, View view) {
        SpannableStringBuilder T2;
        if (!this.G0) {
            TLRPC.ChatFull chatFull = this.y0;
            if (chatFull != null && chatFull.linked_chat_id != 0) {
                T2 = gl.T2(sc6.M0(2131752238, "ChannelTopicsDiscussionForbidden"));
            } else {
                T2 = gl.T2(sc6.G(getMessagesController().l4.w1.f(), "ChannelTopicsForbidden", new Object[0]));
            }
            e31.b0(this).Q(2131624292, 36, T2).j();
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
        qo0 qo0Var = new qo0(this, view, (byte) 1);
        eVar.c = z;
        eVar.d = z2;
        eVar.e = z3;
        eVar.h = qo0Var;
        presentFragment((e) eVar);
    }

    public final void g0() {
        int i = this.currentAccount;
        TL_bots.BotVerifierSettings botVerifierSettings = this.E0.bot_info.verifier_settings;
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        Bundle j = me4.j(16, "onlySelect", "dialogsType", true);
        j.putBoolean("resetDelegate", false);
        dk3 dk3Var = new dk3(j);
        dk3Var.setCurrentAccount(i);
        dk3Var.E2 = new ef(dk3Var, i, this.C0, botVerifierSettings);
        S.presentFragment(dk3Var);
    }

    @Override
    public final ff8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override
    public final y0a getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        k92 k92Var = this.c0;
        int i = pqb.i6;
        arrayList.add(new prb(k92Var, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.c0, 4, new Class[]{hnb.class}, new String[]{"textView"}, (Drawable[]) null, (orb) null, pqb.u6));
        arrayList.add(new prb(this.c0, 0, new Class[]{hnb.class}, new String[]{"imageView"}, (Drawable[]) null, (orb) null, pqb.v6));
        arrayList.add(new prb(this.U, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.X, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.W, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        hnb hnbVar = this.V;
        if (hnbVar != null) {
            arrayList.add(new prb(hnbVar, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        }
        arrayList.add(new prb(this.Y, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.Z, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.J, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.O, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.I, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.k6));
        arrayList.add(new prb(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.l6));
        LinearLayout linearLayout = this.E;
        int i2 = pqb.d6;
        arrayList.add(new prb(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb(this.G, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb(this.d0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb(this.S, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb(this.e0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.e0, 4, new Class[]{gpb.class}, new String[]{"textView"}, (Drawable[]) null, (orb) null, pqb.p7));
        arrayList.add(new prb((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.P, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        hnb hnbVar2 = this.L;
        if (hnbVar2 != null) {
            arrayList.add(new prb(hnbVar2, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        }
        hnb hnbVar3 = this.b0;
        if (hnbVar3 != null) {
            arrayList.add(new prb(hnbVar3, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        }
        return arrayList;
    }

    public final void h0(long j, long j2) {
        ce7.s1(this.currentAccount).Z2(j, j2, true, false, new t82(this, (byte) 1));
    }

    public final void i0() {
        this.P0 = true;
        ep7 f = ep7.f(this.currentAccount);
        int i = ce7.s5;
        f.k(2, 2);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        this.v0 = null;
        long j = this.C0;
        if (j == 0) {
            ce7.s1(this.currentAccount).z(this.w0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
            tL_photos_updateProfilePhoto.bot = getMessagesController().o1(j);
            tL_photos_updateProfilePhoto.flags |= 2;
            tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
            getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new f92(this, (byte) 2));
        }
        q0(false, true);
        mb0 mb0Var = this.e;
        Object obj = this.D0;
        if (obj == null) {
            obj = this.x0;
        }
        mb0Var.n(null, null, this.r, obj);
        this.S0.H(0);
        this.c0.e.d();
    }

    public final void k0() {
        TLRPC.TL_messages_getExportedChatInvites tL_messages_getExportedChatInvites = new TLRPC.TL_messages_getExportedChatInvites();
        tL_messages_getExportedChatInvites.peer = getMessagesController().j1(-this.w0);
        tL_messages_getExportedChatInvites.admin_id = getMessagesController().q1(getUserConfig().f());
        tL_messages_getExportedChatInvites.limit = 0;
        getConnectionsManager().sendRequest(tL_messages_getExportedChatInvites, new f92(this, (byte) 0));
    }

    public final void l0() {
        boolean z;
        if (this.v0 != null) {
            z = true;
        } else {
            z = false;
        }
        this.s.n(z, new h92(this, (byte) 0), new o1(this, (byte) 17), 0);
        this.S0.H(0);
        this.S0.K(43);
        this.c0.e.d();
    }

    public final void m0() {
        su3 su3Var;
        boolean z;
        boolean z2;
        String str;
        String str2;
        if (!this.O0 && (su3Var = this.w) != null) {
            if (su3Var.a.length() == 0) {
                Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                gl.A3(this.w);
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
                this.b = new hd(3, null, getParentActivity());
                this.b.setOnCancelListener(new gt0(this, getConnectionsManager().sendRequest(setbotinfo, new pl(this, setbotinfo, (byte) 20)), (byte) 4));
                this.b.show();
            } else if (!fd2.T(this.x0) && (!this.K0 || this.F0)) {
                getMessagesController().R(getParentActivity(), this.w0, this, new g92(this, (byte) 5), null);
            } else {
                if (this.y0 != null && fd2.T(this.x0)) {
                    TLRPC.ChatFull chatFull = this.y0;
                    boolean z4 = chatFull.hidden_prehistory;
                    boolean z5 = this.K0;
                    if (z4 != z5) {
                        chatFull.hidden_prehistory = z5;
                        getMessagesController().p5(this.w0, this.K0);
                    }
                }
                if (this.s.g()) {
                    this.N0 = true;
                    hd hdVar = new hd(3, null, getParentActivity());
                    this.b = hdVar;
                    hdVar.setOnCancelListener(new cs0(this, (byte) 5));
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
                    ce7 messagesController = getMessagesController();
                    long j = this.w0;
                    String obj = this.F.getText().toString();
                    TLRPC.ChatFull chatFull3 = this.y0;
                    messagesController.getClass();
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = messagesController.j1(-j);
                    tL_messages_editChatAbout.about = obj;
                    messagesController.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new j75(messagesController, chatFull3, obj, (byte) 20), 64);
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
                    getMessagesController().o5(this.w0, this.F0, this.H0, this.I0);
                    if (this.F0 && !this.H0 && (z3 || z)) {
                        List fragmentStack = getParentLayout().getFragmentStack();
                        for (int i = 0; i < fragmentStack.size(); i++) {
                            if ((fragmentStack.get(i) instanceof cv1) && ((cv1) fragmentStack.get(i)).getArguments().getLong("chat_id") == this.w0) {
                                ((ActionBarLayout) getParentLayout()).a0(i);
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", this.w0);
                                vl5 parentLayout = getParentLayout();
                                HashSet hashSet = k2c.s1;
                                ((ActionBarLayout) parentLayout).b(i, k2c.E0(getMessagesController(), getMessagesStorage(), bundle));
                            }
                        }
                    }
                    if (z || z2) {
                        t0(z);
                    }
                }
                finishFragment();
            }
        }
    }

    public final void n0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m92.n0():void");
    }

    public final void o0(TLRPC.ChatFull chatFull) {
        boolean z;
        vl vlVar;
        this.y0 = chatFull;
        if (chatFull != null) {
            TLRPC.Chat chat = this.x0;
            if (chat == null) {
                chat = getMessagesController().M0(Long.valueOf(this.w0));
                this.x0 = chat;
            }
            if (fd2.T(chat) && !this.y0.hidden_prehistory) {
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
            if (chatFull2 != null && fd2.V(chat2)) {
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
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ot6.d0(pdc.t0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (tL_availableReaction != null) {
                                vlVar = vl.l(pdc.t0, vl.f(), tL_availableReaction.activate_animation);
                            }
                        } else if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                            vlVar = vl.m(pdc.t0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, vl.f());
                        } else {
                            vlVar = null;
                        }
                        if (vlVar != null) {
                            arrayList2.add(vlVar);
                            vlVar.a(null);
                        }
                    }
                } else if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                    ArrayList arrayList4 = ot6.d0(pdc.t0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction2 != null) {
                            vl l = vl.l(pdc.t0, vl.f(), tL_availableReaction2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.a0 != null && getMessagesController().l4.K2.f && fd2.V(this.x0)) {
                this.a0.setVisibility(0);
            }
        }
        b0();
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.s.h(i, i2, intent);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        su3 su3Var = this.w;
        if (su3Var != null && su3Var.e) {
            if (z) {
                su3Var.k(true);
                return false;
            }
            return false;
        }
        return a0(z);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m92.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yo5 yo5Var = this.s;
        if (yo5Var != null) {
            yo5Var.c();
        }
        if (this.x0 != null) {
            getNotificationCenter().n(this, ep7.T);
            getNotificationCenter().n(this, ep7.u5);
            getNotificationCenter().n(this, ep7.a5);
            getNotificationCenter().n(this, ep7.O3);
        } else {
            getNotificationCenter().n(this, ep7.E0);
            if (this.D0.bot) {
                getNotificationCenter().n(this, ep7.E3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ep7.y1);
        getNotificationCenter().n(this, ep7.b1);
        su3 su3Var = this.w;
        if (su3Var != null) {
            su3Var.o();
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
            ((vl) obj).n(null);
        }
        su3 su3Var = this.w;
        if (su3Var != null) {
            su3Var.r();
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
        su3 su3Var = this.w;
        if (su3Var != null) {
            su3Var.s();
            this.w.getEditText().requestFocus();
        }
        r0();
        gl.W2(getParentActivity(), this.classGuid);
        s0(true, true);
        this.s.k();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.F;
            if (editTextBoldCursor != null) {
                nrb.l(editTextBoldCursor, 30, pqb.G6, null);
            }
            mb0 mb0Var = this.e;
            if (mb0Var != null) {
                mb0Var.invalidate();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void p0(TLRPC.UserFull userFull) {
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
            hnb hnbVar = this.o0;
            int i2 = 0;
            if (hnbVar != null) {
                if (this.E0 == null) {
                    z = true;
                } else {
                    z = false;
                }
                hnbVar.h(45, z, true);
                TLRPC.UserFull userFull2 = this.E0;
                if (userFull2 != null) {
                    hnb hnbVar2 = this.o0;
                    if (userFull2.starref_program == null) {
                        format = sc6.M0(2131754330, null);
                    } else {
                        format = String.format(Locale.US, "%.1f%%", Float.valueOf(starrefprogram.commission_permille / 10.0f));
                    }
                    hnbVar2.w(format, false);
                }
            }
            hnb hnbVar3 = this.u0;
            if (hnbVar3 != null) {
                TLRPC.UserFull userFull3 = this.E0;
                if (userFull3 != null && (botInfo2 = userFull3.bot_info) != null && botInfo2.verifier_settings != null) {
                    i = 0;
                } else {
                    i = 8;
                }
                hnbVar3.setVisibility(i);
            }
            xnb xnbVar = this.t0;
            if (xnbVar != null) {
                TLRPC.UserFull userFull4 = this.E0;
                if (userFull4 == null || (botInfo = userFull4.bot_info) == null || botInfo.verifier_settings == null) {
                    i2 = 8;
                }
                xnbVar.setVisibility(i2);
            }
        }
    }

    public final void q0(boolean z, boolean z2) {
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

    public final void r0() {
        hnb hnbVar;
        hnb hnbVar2;
        boolean z;
        a68 a68Var;
        int v0;
        boolean o;
        int i;
        ArrayList<Integer> arrayList;
        int i2;
        int i3;
        j58 j58Var = this.M;
        if (j58Var != null) {
            TLRPC.Chat chat = this.x0;
            hnb hnbVar3 = this.O;
            if ((hnbVar3 != null && hnbVar3.getVisibility() == 0) || (((hnbVar = this.R) != null && hnbVar.getVisibility() == 0) || ((fd2.n0(this.x0) && fd2.N(this.x0)) || ((hnbVar2 = this.N) != null && hnbVar2.getVisibility() == 0)))) {
                z = true;
            } else {
                z = false;
            }
            Paint paint = j58Var.n;
            int i4 = j58Var.a;
            kqb kqbVar = j58Var.d;
            if (chat != null) {
                j58Var.w = z;
                sd7 sd7Var = null;
                j58Var.r = new enb(yv3.m(chat.title, pqb.o2.getFontMetricsInt(), false, null, 0), 13.0f, gl.o());
                a68 a68Var2 = j58Var.x;
                if (a68Var2 != null) {
                    a68Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = chat.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i5 = a68.j;
                    int i6 = tL_emojiStatusCollectible.center_color | (-16777216);
                    a68Var = new a68(i6, i6, i6, tL_emojiStatusCollectible.document_id);
                    j58Var.x = a68Var;
                } else {
                    if (fd2.I(chat) >= 0) {
                        a68 c = a68.c(i4, fd2.I(chat));
                        c.a = gl.M(11.0f);
                        c.d();
                        a68Var = c;
                    } else {
                        a68Var = null;
                    }
                    j58Var.x = a68Var;
                }
                if (a68Var != null) {
                    a68Var.e(j58Var);
                }
                TLRPC.PeerColor peerColor = chat.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    if (kqbVar != null) {
                        o = kqbVar.a();
                    } else {
                        o = pqb.I.o();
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
                    j58Var.r.m(i);
                    paint.setColor(pqb.p1(0.1f, i));
                    a68 a68Var3 = new a68(intValue, i2, i3, tL_peerColorCollectible.gift_emoji_id);
                    a68Var3.a = gl.M(11.0f);
                    a68Var3.d();
                    j58Var.y = a68Var3;
                    a68Var3.e(j58Var);
                    return;
                }
                int F = fd2.F(chat);
                if (F < 7) {
                    int i7 = pqb.r8[F];
                    j58Var.s = i7;
                    v0 = pqb.v0(i7, kqbVar);
                } else {
                    td7 td7Var = ce7.s1(pdc.t0).F3;
                    if (td7Var != null) {
                        sd7Var = td7Var.d(F);
                    }
                    if (sd7Var != null) {
                        j58Var.s = -1;
                        v0 = sd7Var.f();
                    } else {
                        int i8 = pqb.r8[0];
                        j58Var.s = i8;
                        v0 = pqb.v0(i8, kqbVar);
                    }
                }
                j58Var.r.m(v0);
                paint.setColor(pqb.p1(0.1f, v0));
                a68 a = a68.a(i4, F);
                a.a = gl.M(11.0f);
                a.d();
                j58Var.y = a;
                a.e(j58Var);
            }
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        yo5 yo5Var = this.s;
        if (yo5Var != null) {
            yo5Var.f = bundle.getString("path");
        }
    }

    public final void s0(boolean z, boolean z2) {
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
        hnb hnbVar;
        TLRPC.ChatFull chatFull;
        String str2;
        int i10;
        String M0;
        hnb hnbVar2;
        hnb hnbVar3;
        boolean z13;
        hnb hnbVar4;
        hnb hnbVar5;
        boolean z14;
        String str3;
        int i11;
        String format;
        hnb hnbVar6;
        hnb hnbVar7;
        boolean z15;
        boolean z16;
        boolean z17;
        int i12;
        int i13;
        hnb hnbVar8;
        hnb hnbVar9;
        hnb hnbVar10;
        TLRPC.Chat M02;
        if (z && (M02 = getMessagesController().M0(Long.valueOf(this.w0))) != null) {
            this.x0 = M02;
        }
        boolean t0 = fd2.t0(this.x0);
        xnb xnbVar = this.Q;
        if (xnbVar != null) {
            if (this.J == null && (((hnbVar8 = this.K) == null || hnbVar8.getVisibility() != 0) && (((hnbVar9 = this.O) == null || hnbVar9.getVisibility() != 0) && ((hnbVar10 = this.I) == null || hnbVar10.getVisibility() != 0)))) {
                i13 = 8;
            } else {
                i13 = 0;
            }
            xnbVar.setVisibility(i13);
        }
        hnb hnbVar11 = this.Z;
        if (hnbVar11 != null) {
            if (fd2.T(this.x0)) {
                i12 = 0;
            } else {
                i12 = 8;
            }
            hnbVar11.setVisibility(i12);
        }
        hnb hnbVar12 = this.K;
        if (hnbVar12 != null) {
            TLRPC.ChatFull chatFull2 = this.y0;
            if (chatFull2 != null && (this.J0 || chatFull2.linked_chat_id != 0)) {
                hnbVar12.setVisibility(0);
                if (this.y0.linked_chat_id == 0) {
                    this.K.u(sc6.M0(2131751346, "Discussion"), sc6.M0(2131751338, "DiscussionInfoShort"), false, 2131232120, true);
                } else {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(this.y0.linked_chat_id));
                    if (M03 == null) {
                        this.K.setVisibility(8);
                    } else if (this.J0) {
                        String K = fd2.K(M03, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        hnb hnbVar13 = this.K;
                        if (isEmpty) {
                            hnbVar13.u(sc6.M0(2131751346, "Discussion"), M03.title, false, 2131232120, true);
                        } else {
                            hnbVar13.u(sc6.M0(2131751346, "Discussion"), b00.i("@", K), false, 2131232120, true);
                        }
                    } else {
                        String K2 = fd2.K(M03, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        hnb hnbVar14 = this.K;
                        if (isEmpty2) {
                            String M04 = sc6.M0(2131748629, "LinkedChannel");
                            String str4 = M03.title;
                            hnb hnbVar15 = this.R;
                            if (hnbVar15 != null && hnbVar15.getVisibility() == 0) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            hnbVar14.u(M04, str4, false, 2131232096, z17);
                        } else {
                            String M05 = sc6.M0(2131748629, "LinkedChannel");
                            String i14 = b00.i("@", K2);
                            hnb hnbVar16 = this.R;
                            if (hnbVar16 != null && hnbVar16.getVisibility() == 0) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            hnbVar14.u(M05, i14, false, 2131232096, z16);
                        }
                    }
                }
            } else {
                hnbVar12.setVisibility(8);
            }
        }
        hnb hnbVar17 = this.I;
        if (hnbVar17 != null) {
            TLRPC.ChatFull chatFull3 = this.y0;
            if (chatFull3 != null && chatFull3.can_set_location) {
                hnbVar17.setVisibility(0);
                TLRPC.ChannelLocation channelLocation = this.y0.location;
                boolean z18 = channelLocation instanceof TLRPC.TL_channelLocation;
                hnb hnbVar18 = this.I;
                if (z18) {
                    hnbVar18.q(sc6.M0(2131753946, "AttachLocation"), ((TLRPC.TL_channelLocation) channelLocation).address, z2, true);
                } else {
                    hnbVar18.q(sc6.M0(2131753946, "AttachLocation"), "Unknown address", z2, true);
                }
            } else {
                hnbVar17.setVisibility(8);
            }
        }
        if (this.J != null) {
            TLRPC.ChatFull chatFull4 = this.y0;
            if (chatFull4 != null && (chatFull4.location instanceof TLRPC.TL_channelLocation)) {
                if (!t0) {
                    format = sc6.M0(2131743576, "TypeLocationGroupEdit");
                } else {
                    format = String.format(b00.k(new StringBuilder("https://"), getMessagesController().N2, "/%s"), fd2.K(this.x0, false));
                }
                String str5 = format;
                hnb hnbVar19 = this.J;
                String M06 = sc6.M0(2131743577, "TypeLocationGroup");
                hnb hnbVar20 = this.O;
                if ((hnbVar20 != null && hnbVar20.getVisibility() == 0) || (((hnbVar6 = this.K) != null && hnbVar6.getVisibility() == 0) || ((hnbVar7 = this.R) != null && hnbVar7.getVisibility() == 0))) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                hnbVar19.u(M06, str5, false, 2131232096, z15);
            } else {
                boolean z19 = this.x0.noforwards;
                if (this.J0) {
                    if (!t0) {
                        if (z19) {
                            str3 = "TypePrivateRestrictedForwards";
                            i11 = 2131743568;
                        } else {
                            str3 = "TypePrivate";
                            i11 = 2131743571;
                        }
                    } else {
                        str3 = "TypePublic";
                        i11 = 2131743567;
                    }
                    M0 = sc6.M0(i11, str3);
                } else {
                    if (!t0) {
                        if (z19) {
                            str2 = "TypePrivateGroupRestrictedForwards";
                            i10 = 2131743569;
                        } else {
                            str2 = "TypePrivateGroup";
                            i10 = 2131743570;
                        }
                    } else {
                        str2 = "TypePublicGroup";
                        i10 = 2131743566;
                    }
                    M0 = sc6.M0(i10, str2);
                }
                String str6 = M0;
                boolean z20 = this.J0;
                hnb hnbVar21 = this.J;
                if (z20) {
                    String M07 = sc6.M0(2131752234, "ChannelType");
                    hnb hnbVar22 = this.O;
                    if ((hnbVar22 != null && hnbVar22.getVisibility() == 0) || (((hnbVar4 = this.K) != null && hnbVar4.getVisibility() == 0) || ((hnbVar5 = this.R) != null && hnbVar5.getVisibility() == 0))) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    hnbVar21.u(M07, str6, false, 2131232096, z14);
                } else {
                    String M08 = sc6.M0(2131749138, "GroupType");
                    hnb hnbVar23 = this.O;
                    if ((hnbVar23 != null && hnbVar23.getVisibility() == 0) || (((hnbVar2 = this.K) != null && hnbVar2.getVisibility() == 0) || ((hnbVar3 = this.R) != null && hnbVar3.getVisibility() == 0))) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    hnbVar21.u(M08, str6, false, 2131232183, z13);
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
            String M09 = sc6.M0(i8, str);
            hnb hnbVar24 = this.O;
            String M010 = sc6.M0(2131752186, "ChatHistoryShort");
            if (this.R != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            hnbVar24.u(M010, M09, z2, 2131232120, z11);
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
                r0();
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
                        this.O.setTranslationY((-hnbVar.getHeight()) / 2.0f);
                    }
                    this.O.setVisibility(0);
                    for (int i17 = 0; i17 < arrayList.size(); i17++) {
                        ((View) arrayList.get(i17)).setTranslationY((1.0f - this.O.getAlpha()) * (-this.O.getHeight()));
                    }
                    hnb hnbVar25 = this.O;
                    if (z2) {
                        float alpha = hnbVar25.getAlpha();
                        if (z12) {
                            f3 = 1.0f;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f3);
                        this.T0 = ofFloat;
                        ofFloat.addUpdateListener(new kk(this, arrayList, (byte) 8));
                        this.T0.addListener(new qw(this, z12, arrayList, (byte) 2));
                        this.T0.setDuration(320L);
                        this.T0.setInterpolator(t43.h);
                        this.T0.start();
                    } else {
                        if (z12) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        hnbVar25.setAlpha(f);
                        hnb hnbVar26 = this.O;
                        float f5 = (-hnbVar26.getHeight()) / 2.0f;
                        if (z12) {
                            f2 = 0.0f;
                        } else {
                            f2 = 1.0f;
                        }
                        hnbVar26.setTranslationY(f5 * f2);
                        hnb hnbVar27 = this.O;
                        if (!z12) {
                            f4 = 0.0f;
                        }
                        hnbVar27.setScaleY((f4 * 0.8f) + 0.2f);
                        hnb hnbVar28 = this.O;
                        if (z12) {
                            i9 = 0;
                        } else {
                            i9 = 8;
                        }
                        hnbVar28.setVisibility(i9);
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
                hnb hnbVar29 = this.V;
                if (hnbVar29 != null) {
                    if (hnbVar29.getParent() == null) {
                        i = 0;
                        this.S.addView(this.V, this.S.indexOfChild(this.U) + 1, que.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    hnb hnbVar30 = this.V;
                    if (this.y0.requests_pending > 0) {
                        i7 = i;
                    } else {
                        i7 = 8;
                    }
                    hnbVar30.setVisibility(i7);
                } else {
                    i = 0;
                }
                if (this.J0 && !fd2.Y(this.x0)) {
                    hnb hnbVar31 = this.U;
                    String M011 = sc6.M0(2131752247, "ChannelSubscribers");
                    Object[] objArr = new Object[1];
                    objArr[i] = Integer.valueOf(this.y0.participants_count);
                    hnbVar31.u(M011, String.format("%d", objArr), false, 2131232183, true);
                    hnb hnbVar32 = this.Y;
                    CharSequence M012 = sc6.M0(2131752419, null);
                    TLRPC.ChatFull chatFull5 = this.y0;
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = Integer.valueOf(Math.max(chatFull5.banned_count, chatFull5.kicked_count));
                    CharSequence format2 = String.format("%d", objArr2);
                    hnb hnbVar33 = this.Z;
                    if (hnbVar33 != null && hnbVar33.getVisibility() == 0) {
                        z10 = 1;
                    } else {
                        z10 = i;
                    }
                    hnbVar32.u(M012, format2, false, 2131232423, z10);
                    z3 = z2;
                } else {
                    boolean T = fd2.T(this.x0);
                    hnb hnbVar34 = this.U;
                    if (T) {
                        CharSequence M013 = sc6.M0(2131752341, "ChannelMembers");
                        Object[] objArr3 = new Object[1];
                        objArr3[i] = Integer.valueOf(this.y0.participants_count);
                        hnbVar34.u(M013, String.format("%d", objArr3), false, 2131232183, true);
                    } else {
                        CharSequence M014 = sc6.M0(2131752341, "ChannelMembers");
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(this.y0.participants.participants.size());
                        CharSequence format3 = String.format("%d", objArr4);
                        if (this.V.getVisibility() == 0) {
                            z7 = 1;
                        } else {
                            z7 = i;
                        }
                        hnbVar34.u(M014, format3, false, 2131232183, z7);
                    }
                    TLRPC.Chat chat = this.x0;
                    if (chat.gigagroup && !fd2.Y(chat)) {
                        hnb hnbVar35 = this.Y;
                        CharSequence M015 = sc6.M0(2131752419, null);
                        TLRPC.ChatFull chatFull6 = this.y0;
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(Math.max(chatFull6.banned_count, chatFull6.kicked_count));
                        CharSequence format4 = String.format("%d", objArr5);
                        hnb hnbVar36 = this.Z;
                        if (hnbVar36 != null && hnbVar36.getVisibility() == 0) {
                            z9 = 1;
                        } else {
                            z9 = i;
                        }
                        hnbVar35.u(M015, format4, false, 2131232423, z9);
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
                            i4 = kg2.m0(tL_chatBannedRights) + i19;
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
                        hnb hnbVar37 = this.Y;
                        String M016 = sc6.M0(2131752295, null);
                        Integer valueOf = Integer.valueOf(i4);
                        Integer valueOf2 = Integer.valueOf(i5);
                        Object[] objArr6 = new Object[2];
                        objArr6[i] = valueOf;
                        objArr6[1] = valueOf2;
                        hnbVar37.u(M016, String.format("%d/%d", objArr6), z2, 2131232284, true);
                        z3 = z2;
                    }
                    hnb hnbVar38 = this.V;
                    if (hnbVar38 != null) {
                        CharSequence M017 = sc6.M0(2131748381, "MemberRequests");
                        Object[] objArr7 = new Object[1];
                        objArr7[i] = Integer.valueOf(this.y0.requests_pending);
                        CharSequence format5 = String.format("%d", objArr7);
                        hnb hnbVar39 = this.Z;
                        if (hnbVar39 != null && hnbVar39.getVisibility() == 0) {
                            z8 = 1;
                        } else {
                            z8 = i;
                        }
                        hnbVar38.u(M017, format5, false, 2131232348, z8);
                    }
                }
                hnb hnbVar40 = this.X;
                String M018 = sc6.M0(2131752484, "ChannelAdministrators");
                boolean T2 = fd2.T(this.x0);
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
                hnbVar40.u(M018, String.format("%d", objArr8), false, 2131232057, true);
            } else {
                z3 = z2;
                i = 0;
                if (this.J0 && !fd2.Y(this.x0)) {
                    this.U.o(2131232183, sc6.M0(2131752247, "ChannelSubscribers"), true);
                    hnb hnbVar41 = this.Y;
                    String M019 = sc6.M0(2131752419, null);
                    hnb hnbVar42 = this.Z;
                    if (hnbVar42 != null && hnbVar42.getVisibility() == 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    hnbVar41.o(2131232098, M019, z6);
                } else {
                    hnb hnbVar43 = this.U;
                    String M020 = sc6.M0(2131752341, "ChannelMembers");
                    hnb hnbVar44 = this.Z;
                    if (hnbVar44 != null && hnbVar44.getVisibility() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    hnbVar43.o(2131232183, M020, z4);
                    boolean z23 = this.x0.gigagroup;
                    hnb hnbVar45 = this.Y;
                    if (z23) {
                        String M021 = sc6.M0(2131752419, null);
                        hnb hnbVar46 = this.Z;
                        if (hnbVar46 != null && hnbVar46.getVisibility() == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        hnbVar45.o(2131232098, M021, z5);
                    } else {
                        hnbVar45.o(2131232284, sc6.M0(2131752295, null), true);
                    }
                }
                this.X.o(2131232057, sc6.M0(2131752484, "ChannelAdministrators"), true);
            }
            hnb hnbVar47 = this.P;
            if (fd2.w(1, this.x0)) {
                i2 = i;
            } else {
                i2 = 8;
            }
            hnbVar47.setVisibility(i2);
            w0(z3);
            if (this.y0 != null && fd2.y(3, this.x0) && (!t0 || !this.x0.creator)) {
                int i22 = this.y0.invitesCount;
                hnb hnbVar48 = this.W;
                if (i22 > 0) {
                    hnbVar48.u(sc6.M0(2131748886, "InviteLinks"), Integer.toString(this.y0.invitesCount), false, 2131232212, true);
                } else {
                    hnbVar48.u(sc6.M0(2131748886, "InviteLinks"), "1", false, 2131232212, true);
                }
            } else {
                this.W.setVisibility(8);
            }
        }
        if (this.L != null) {
            x0(null);
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        yo5 yo5Var = this.s;
        if (yo5Var != null && (str = yo5Var.f) != null) {
            bundle.putString("path", str);
        }
        su3 su3Var = this.w;
        if (su3Var != null) {
            String obj = su3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    public final void t0(boolean z) {
        dk3 dk3Var;
        ui3 ui3Var;
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int i = 0;
            while (i < fragmentStack.size()) {
                if (fragmentStack.get(i) instanceof cv1) {
                    cv1 cv1Var = (cv1) fragmentStack.get(i);
                    if (cv1Var.getArguments().getLong("chat_id") == this.w0) {
                        ((ActionBarLayout) getParentLayout()).c0(cv1Var, false);
                        cv1Var.clearViews();
                        if (((ActionBarLayout) getParentLayout()).b(i, cv1Var)) {
                            ep7.e().j(cv1Var.ea);
                        }
                        if (z && !this.H0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.w0);
                            ((ActionBarLayout) getParentLayout()).b(i, new k2c(bundle));
                            i++;
                        }
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof k2c)) {
                    k2c k2cVar = (k2c) fragmentStack.get(i);
                    if (k2cVar.e() != null && k2cVar.e().id == this.w0) {
                        ((ActionBarLayout) getParentLayout()).c0(k2cVar, false);
                        i--;
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof dk3) && (dk3Var = (dk3) fragmentStack.get(i)) != null && (ui3Var = dk3Var.H3) != null && ui3Var.c()) {
                    dk3Var.H3.a();
                }
                i++;
            }
        }
    }

    public final void u0() {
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
            this.l0.u(sc6.M0(2131752977, null), sc6.a0(null, null, 2131752976, Integer.valueOf(i), Integer.valueOf(this.D0.usernames.size())), false, 2131232212, true);
            return;
        }
        this.l0.u(sc6.M0(2131752978, null), "t.me/" + this.D0.username, false, 2131232212, true);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void w0(boolean z) {
        String str;
        String str2;
        TLRPC.ChatFull N0 = getMessagesController().N0(this.w0);
        boolean V = fd2.V(this.x0);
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
                        str2 = sc6.M0(2131746098, null);
                    } else {
                        str2 = String.valueOf(i);
                    }
                } else {
                    int min = Math.min(getMediaDataController().n.size(), i);
                    if (min == 0) {
                        str2 = sc6.M0(2131746098, null);
                    } else {
                        str2 = sc6.a0(null, null, 2131746103, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
                    }
                }
            } else {
                str2 = sc6.M0(2131746105, null);
            }
        } else {
            String M0 = sc6.M0(2131746098, null);
            if (N0 != null && N0.paid_reactions_available) {
                str2 = "1";
            } else {
                str = M0;
                this.P.u(sc6.M0(2131746106, null), str, z, 2131232332, true);
            }
        }
        str = str2;
        this.P.u(sc6.M0(2131746106, null), str, z, 2131232332, true);
    }

    @Override
    public final boolean x() {
        return false;
    }

    public final void x0(Long l) {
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
                this.L.u(sc6.M0(2131746815, null), b2b.a1(false, sc6.a0(null, null, 2131746789, Long.valueOf(j)), 0.66f, null), false, 2131232224, true);
                return;
            }
            this.L.u(sc6.M0(2131746815, null), sc6.M0(2131746805, null), false, 2131232224, true);
        }
    }

    @Override
    public final void S() {
    }
}
