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
public class n92 extends e implements bq5, hq7 {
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
    public kga H;
    public boolean H0;
    public pob I;
    public boolean I0;
    public pob J;
    public boolean J0;
    public pob K;
    public boolean K0;
    public pob L;
    public TLRPC.ChatReactions L0;
    public q68 M;
    public TL_stories.TL_premium_boostsStatus M0;
    public pob N;
    public boolean N0;
    public pob O;
    public boolean O0;
    public pob P;
    public boolean P0;
    public fpb Q;
    public final ArrayList Q0;
    public pob R;
    public final k92 R0;
    public LinearLayout S;
    public p59 S0;
    public LinearLayout T;
    public ValueAnimator T0;
    public pob U;
    public pob V;
    public pob W;
    public pob X;
    public pob Y;
    public pob Z;
    public fpa a;
    public pob a0;
    public id b;
    public pob b0;
    public UndoView c;
    public l92 c0;
    public LinearLayout d;
    public FrameLayout d0;
    public mb0 e;
    public oqb e0;
    public b81 f;
    public pob f0;
    public pob g0;
    public AnimatorSet h;
    public jo2 h0;
    public fpb i0;
    public pob j0;
    public fpb k0;
    public pob l0;
    public pob m0;
    public RadialProgressView n;
    public pob n0;
    public pob o0;
    public pob p0;
    public pob q0;
    public final rb0 r;
    public pob r0;
    public final cq5 s;
    public fpb s0;
    public fpb t0;
    public pob u0;
    public TLRPC.FileLocation v0;
    public vu3 w;
    public long w0;
    public u1 x;
    public TLRPC.Chat x0;
    public f2a y;
    public TLRPC.ChatFull y0;
    public TLRPC.TL_chatAdminRights z0;

    public n92(Bundle bundle) {
        super(bundle);
        int i;
        this.Q0 = new ArrayList();
        this.R0 = new k92(this);
        this.r = new rb0((trb) null);
        this.w0 = bundle.getLong("chat_id", 0L);
        this.C0 = bundle.getLong("user_id", 0L);
        if (this.w0 != 0) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.w0));
            if (M0 != null && gd2.V(M0)) {
                i = 1;
            } else {
                i = 2;
            }
            this.s = new cq5(i, true, true);
            return;
        }
        this.s = new cq5(0, false, false);
    }

    public static cpa Y(n92 n92Var) {
        return n92Var.simpleActionBar;
    }

    public static cpa Z(n92 n92Var) {
        return n92Var.simpleActionBar;
    }

    public static SpannableStringBuilder a0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        og4 og4Var = new og4(10);
        og4Var.a.setTypeface(hl.o1("fonts/num.otf"));
        og4Var.f = xrb.w0(null, xrb.Ck, false);
        og4Var.n = false;
        spannableStringBuilder.setSpan(og4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public static String d0(TLRPC.User user) {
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
        hl.d3(new ai1(this, photoSize2, inputFile, inputFile2, videoSize, photoSize, d, str));
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.m6));
        hashSet.add(Integer.valueOf(xrb.yj));
        hashSet.add(Integer.valueOf(xrb.xj));
        hashSet.add(Integer.valueOf(xrb.wj));
        hashSet.add(Integer.valueOf(xrb.U7));
        hashSet.add(Integer.valueOf(xrb.T7));
        hashSet.add(Integer.valueOf(xrb.S7));
        hashSet.add(Integer.valueOf(xrb.R7));
        hashSet.add(Integer.valueOf(xrb.Q7));
        hashSet.add(Integer.valueOf(xrb.P7));
        hashSet.add(Integer.valueOf(xrb.O7));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.B6));
        hashSet.add(Integer.valueOf(xrb.b7));
        hashSet.add(Integer.valueOf(xrb.z6));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
    }

    public final boolean b0(boolean z) {
        vu3 vu3Var;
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
            vu3 vu3Var2 = this.w;
            if ((vu3Var2 != null && !this.D0.first_name.equals(vu3Var2.getText().toString())) || ((editTextBoldCursor2 = this.F) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = xd6.M0(2131743373, null);
                    id idVar = alertDialog$Builder.a;
                    idVar.S = M0;
                    idVar.U = xd6.M0(2131752956, null);
                    alertDialog$Builder.j(xd6.M0(2131754201, null), new h92(this, (byte) 0));
                    alertDialog$Builder.g(xd6.M0(2131747299, null), new h92(this, (byte) 1));
                    showDialog(idVar);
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
        if ((chatFull != null && gd2.T(this.x0) && this.y0.hidden_prehistory != this.K0) || (((vu3Var = this.w) != null && !this.x0.title.equals(vu3Var.getText().toString())) || (((editTextBoldCursor = this.F) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.F0 != this.x0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = xd6.M0(2131743373, "UserRestrictionsApplyChanges");
                id idVar2 = alertDialog$Builder2.a;
                idVar2.S = M02;
                if (this.J0) {
                    idVar2.U = xd6.M0(2131752263, "ChannelSettingsChangedAlert");
                } else {
                    idVar2.U = xd6.M0(2131749147, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(xd6.M0(2131754201, "ApplyTheme"), new h92(this, (byte) 2));
                alertDialog$Builder2.g(xd6.M0(2131747299, "PassportDiscard"), new h92(this, (byte) 3));
                showDialog(idVar2);
            }
            return false;
        }
        return true;
    }

    public final void c0() {
        String str;
        if (this.f0 == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) getMessagesController().H2.f(-this.w0);
        if (arrayList != null && !arrayList.isEmpty()) {
            a77 a77Var = (a77) b00.g(1, arrayList);
            if (!TextUtils.isEmpty(a77Var.z)) {
                str = a77Var.z.toString();
            } else if (!TextUtils.isEmpty(a77Var.v)) {
                str = a77Var.v.toString();
            } else {
                str = "";
            }
        } else {
            str = null;
        }
        TLRPC.ChatFull chatFull = this.y0;
        if (chatFull != null && !chatFull.has_welcome_messages && str == null) {
            str = xd6.M0(2131742442, null);
        }
        this.f0.u(xd6.M0(2131742448, null), str, false, 2131231933, true);
    }

    @Override
    public final android.view.View createView(android.content.Context r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n92.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int r13, int r14, java.lang.Object... r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n92.didReceivedNotification(int, int, java.lang.Object[]):void");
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

    public final void e0() {
        yh1 yh1Var = new yh1(-this.x0.id);
        yh1Var.m0 = this;
        presentFragment(yh1Var);
        ef7.s1(this.currentAccount).Y3.edit().putInt("boostingappearance", ef7.s1(this.currentAccount).Y3.getInt("boostingappearance", 0) + 1).apply();
    }

    @Override
    public final boolean f() {
        return true;
    }

    public final void f0(id idVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, long j, yg1 yg1Var) {
        idVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        s66 s66Var = new s66(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        s66Var.s1(yg1Var);
        s66Var.r1(tL_premium_boostsStatus, true);
        s66Var.t1(j);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            s66Var.L2 = new gy1(this, M0, (byte) 25);
        }
        showDialog(s66Var);
    }

    public final void g0(FrameLayout frameLayout, View view) {
        SpannableStringBuilder T2;
        if (!this.G0) {
            TLRPC.ChatFull chatFull = this.y0;
            if (chatFull != null && chatFull.linked_chat_id != 0) {
                T2 = hl.T2(xd6.M0(2131752238, "ChannelTopicsDiscussionForbidden"));
            } else {
                T2 = hl.T2(xd6.G(getMessagesController().l4.x1.f(), "ChannelTopicsForbidden", new Object[0]));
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

    @Override
    public final ng8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override
    public final f2a getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        l92 l92Var = this.c0;
        int i = xrb.i6;
        arrayList.add(new xsb(l92Var, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.c0, 4, new Class[]{pob.class}, new String[]{"textView"}, (Drawable[]) null, (wsb) null, xrb.u6));
        arrayList.add(new xsb(this.c0, 0, new Class[]{pob.class}, new String[]{"imageView"}, (Drawable[]) null, (wsb) null, xrb.v6));
        arrayList.add(new xsb(this.U, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.X, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.W, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        pob pobVar = this.V;
        if (pobVar != null) {
            arrayList.add(new xsb(pobVar, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        }
        arrayList.add(new xsb(this.Y, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.Z, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.J, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.O, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.I, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.k6));
        arrayList.add(new xsb(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.l6));
        LinearLayout linearLayout = this.E;
        int i2 = xrb.d6;
        arrayList.add(new xsb(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(this.G, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(this.d0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(this.S, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(this.e0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.e0, 4, new Class[]{oqb.class}, new String[]{"textView"}, (Drawable[]) null, (wsb) null, xrb.p7));
        arrayList.add(new xsb((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(this.P, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        pob pobVar2 = this.L;
        if (pobVar2 != null) {
            arrayList.add(new xsb(pobVar2, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        }
        pob pobVar3 = this.b0;
        if (pobVar3 != null) {
            arrayList.add(new xsb(pobVar3, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        }
        return arrayList;
    }

    public final void h0() {
        int i = this.currentAccount;
        TL_bots.BotVerifierSettings botVerifierSettings = this.E0.bot_info.verifier_settings;
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        Bundle j = se4.j(16, "onlySelect", "dialogsType", true);
        j.putBoolean("resetDelegate", false);
        gk3 gk3Var = new gk3(j);
        gk3Var.setCurrentAccount(i);
        gk3Var.E2 = new ff(gk3Var, i, this.C0, botVerifierSettings);
        S.presentFragment(gk3Var);
    }

    public final void i0(long j, long j2) {
        ef7.s1(this.currentAccount).Z2(j, j2, true, false, new u82(this, (byte) 1));
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        this.P0 = true;
        lq7 f = lq7.f(this.currentAccount);
        int i = ef7.s5;
        f.k(2, 2);
    }

    public final void k0() {
        this.v0 = null;
        long j = this.C0;
        if (j == 0) {
            ef7.s1(this.currentAccount).z(this.w0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
            tL_photos_updateProfilePhoto.bot = getMessagesController().o1(j);
            tL_photos_updateProfilePhoto.flags |= 2;
            tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
            getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new g92(this, (byte) 2));
        }
        r0(false, true);
        mb0 mb0Var = this.e;
        Object obj = this.D0;
        if (obj == null) {
            obj = this.x0;
        }
        mb0Var.n(null, null, this.r, obj);
        this.S0.H(0);
        this.c0.e.d();
    }

    public final void l0() {
        TLRPC.TL_messages_getExportedChatInvites tL_messages_getExportedChatInvites = new TLRPC.TL_messages_getExportedChatInvites();
        tL_messages_getExportedChatInvites.peer = getMessagesController().j1(-this.w0);
        tL_messages_getExportedChatInvites.admin_id = getMessagesController().q1(getUserConfig().f());
        tL_messages_getExportedChatInvites.limit = 0;
        getConnectionsManager().sendRequest(tL_messages_getExportedChatInvites, new g92(this, (byte) 0));
    }

    public final void m0() {
        boolean z;
        if (this.v0 != null) {
            z = true;
        } else {
            z = false;
        }
        this.s.n(z, new i92(this, (byte) 0), new o1(this, (byte) 17), 0);
        this.S0.H(0);
        this.S0.K(43);
        this.c0.e.d();
    }

    public final void n0() {
        vu3 vu3Var;
        boolean z;
        boolean z2;
        String str;
        String str2;
        if (!this.O0 && (vu3Var = this.w) != null) {
            if (vu3Var.a.length() == 0) {
                Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                hl.A3(this.w);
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
                this.b = new id(3, null, getParentActivity());
                this.b.setOnCancelListener(new gt0(this, getConnectionsManager().sendRequest(setbotinfo, new ql(this, setbotinfo, (byte) 20)), (byte) 4));
                this.b.show();
            } else if (!gd2.T(this.x0) && (!this.K0 || this.F0)) {
                getMessagesController().R(getParentActivity(), this.w0, this, new h92(this, (byte) 5), null);
            } else {
                if (this.y0 != null && gd2.T(this.x0)) {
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
                    id idVar = new id(3, null, getParentActivity());
                    this.b = idVar;
                    idVar.setOnCancelListener(new cs0(this, (byte) 5));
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
                    ef7 messagesController = getMessagesController();
                    long j = this.w0;
                    String obj = this.F.getText().toString();
                    TLRPC.ChatFull chatFull3 = this.y0;
                    messagesController.getClass();
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = messagesController.j1(-j);
                    tL_messages_editChatAbout.about = obj;
                    messagesController.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new n85(messagesController, chatFull3, obj, (byte) 20), 64);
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
                                zm5 parentLayout = getParentLayout();
                                HashSet hashSet = r3c.s1;
                                ((ActionBarLayout) parentLayout).b(i, r3c.E0(getMessagesController(), getMessagesStorage(), bundle));
                            }
                        }
                    }
                    if (z || z2) {
                        u0(z);
                    }
                }
                finishFragment();
            }
        }
    }

    public final void o0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n92.o0():void");
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.s.h(i, i2, intent);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        vu3 vu3Var = this.w;
        if (vu3Var != null && vu3Var.e) {
            if (z) {
                vu3Var.k(true);
                return false;
            }
            return false;
        }
        return b0(z);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n92.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        cq5 cq5Var = this.s;
        if (cq5Var != null) {
            cq5Var.c();
        }
        if (this.x0 != null) {
            getNotificationCenter().n(this, lq7.T);
            getNotificationCenter().n(this, lq7.u5);
            getNotificationCenter().n(this, lq7.a5);
            getNotificationCenter().n(this, lq7.N3);
        } else {
            getNotificationCenter().n(this, lq7.E0);
            if (this.D0.bot) {
                getNotificationCenter().n(this, lq7.D3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, lq7.y1);
        getNotificationCenter().n(this, lq7.b1);
        vu3 vu3Var = this.w;
        if (vu3Var != null) {
            vu3Var.o();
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
            ((wl) obj).n(null);
        }
        vu3 vu3Var = this.w;
        if (vu3Var != null) {
            vu3Var.r();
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
        vu3 vu3Var = this.w;
        if (vu3Var != null) {
            vu3Var.s();
            this.w.getEditText().requestFocus();
        }
        s0();
        hl.W2(getParentActivity(), this.classGuid);
        t0(true, true);
        this.s.k();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.F;
            if (editTextBoldCursor != null) {
                vsb.l(editTextBoldCursor, 30, xrb.G6, null);
            }
            mb0 mb0Var = this.e;
            if (mb0Var != null) {
                mb0Var.invalidate();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void p0(TLRPC.ChatFull chatFull) {
        boolean z;
        wl wlVar;
        this.y0 = chatFull;
        if (chatFull != null) {
            TLRPC.Chat chat = this.x0;
            if (chat == null) {
                chat = getMessagesController().M0(Long.valueOf(this.w0));
                this.x0 = chat;
            }
            if (gd2.T(chat) && !this.y0.hidden_prehistory) {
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
            if (chatFull2 != null && gd2.V(chat2)) {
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
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) qu6.d0(wec.t0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (tL_availableReaction != null) {
                                wlVar = wl.l(wec.t0, wl.f(), tL_availableReaction.activate_animation);
                            }
                        } else if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                            wlVar = wl.m(wec.t0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, wl.f());
                        } else {
                            wlVar = null;
                        }
                        if (wlVar != null) {
                            arrayList2.add(wlVar);
                            wlVar.a(null);
                        }
                    }
                } else if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                    ArrayList arrayList4 = qu6.d0(wec.t0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction2 != null) {
                            wl l = wl.l(wec.t0, wl.f(), tL_availableReaction2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.a0 != null && getMessagesController().l4.L2.f && gd2.V(this.x0)) {
                this.a0.setVisibility(0);
            }
        }
        c0();
    }

    public final void q0(TLRPC.UserFull userFull) {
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
            pob pobVar = this.o0;
            int i2 = 0;
            if (pobVar != null) {
                if (this.E0 == null) {
                    z = true;
                } else {
                    z = false;
                }
                pobVar.h(45, z, true);
                TLRPC.UserFull userFull2 = this.E0;
                if (userFull2 != null) {
                    pob pobVar2 = this.o0;
                    if (userFull2.starref_program == null) {
                        format = xd6.M0(2131754330, null);
                    } else {
                        format = String.format(Locale.US, "%.1f%%", Float.valueOf(starrefprogram.commission_permille / 10.0f));
                    }
                    pobVar2.w(format, false);
                }
            }
            pob pobVar3 = this.u0;
            if (pobVar3 != null) {
                TLRPC.UserFull userFull3 = this.E0;
                if (userFull3 != null && (botInfo2 = userFull3.bot_info) != null && botInfo2.verifier_settings != null) {
                    i = 0;
                } else {
                    i = 8;
                }
                pobVar3.setVisibility(i);
            }
            fpb fpbVar = this.t0;
            if (fpbVar != null) {
                TLRPC.UserFull userFull4 = this.E0;
                if (userFull4 == null || (botInfo = userFull4.bot_info) == null || botInfo.verifier_settings == null) {
                    i2 = 8;
                }
                fpbVar.setVisibility(i2);
            }
        }
    }

    public final void r0(boolean z, boolean z2) {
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
    public final void restoreSelfArgs(Bundle bundle) {
        cq5 cq5Var = this.s;
        if (cq5Var != null) {
            cq5Var.f = bundle.getString("path");
        }
    }

    public final void s0() {
        pob pobVar;
        pob pobVar2;
        boolean z;
        h78 h78Var;
        int v0;
        boolean o;
        int i;
        ArrayList<Integer> arrayList;
        int i2;
        int i3;
        q68 q68Var = this.M;
        if (q68Var != null) {
            TLRPC.Chat chat = this.x0;
            pob pobVar3 = this.O;
            if ((pobVar3 != null && pobVar3.getVisibility() == 0) || (((pobVar = this.R) != null && pobVar.getVisibility() == 0) || ((gd2.n0(this.x0) && gd2.N(this.x0)) || ((pobVar2 = this.N) != null && pobVar2.getVisibility() == 0)))) {
                z = true;
            } else {
                z = false;
            }
            Paint paint = q68Var.n;
            int i4 = q68Var.a;
            trb trbVar = q68Var.d;
            if (chat != null) {
                q68Var.w = z;
                ue7 ue7Var = null;
                q68Var.r = new mob(bw3.m(chat.title, xrb.o2.getFontMetricsInt(), false, null, 0), 13.0f, hl.o());
                h78 h78Var2 = q68Var.x;
                if (h78Var2 != null) {
                    h78Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = chat.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i5 = h78.j;
                    int i6 = tL_emojiStatusCollectible.center_color | (-16777216);
                    h78Var = new h78(i6, i6, i6, tL_emojiStatusCollectible.document_id);
                    q68Var.x = h78Var;
                } else {
                    if (gd2.I(chat) >= 0) {
                        h78 c = h78.c(i4, gd2.I(chat));
                        c.a = hl.M(11.0f);
                        c.d();
                        h78Var = c;
                    } else {
                        h78Var = null;
                    }
                    q68Var.x = h78Var;
                }
                if (h78Var != null) {
                    h78Var.e(q68Var);
                }
                TLRPC.PeerColor peerColor = chat.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    if (trbVar != null) {
                        o = trbVar.a();
                    } else {
                        o = xrb.I.o();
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
                    q68Var.r.m(i);
                    paint.setColor(xrb.p1(0.1f, i));
                    h78 h78Var3 = new h78(intValue, i2, i3, tL_peerColorCollectible.gift_emoji_id);
                    h78Var3.a = hl.M(11.0f);
                    h78Var3.d();
                    q68Var.y = h78Var3;
                    h78Var3.e(q68Var);
                    return;
                }
                int F = gd2.F(chat);
                if (F < 7) {
                    int i7 = xrb.r8[F];
                    q68Var.s = i7;
                    v0 = xrb.v0(i7, trbVar);
                } else {
                    ve7 ve7Var = ef7.s1(wec.t0).F3;
                    if (ve7Var != null) {
                        ue7Var = ve7Var.d(F);
                    }
                    if (ue7Var != null) {
                        q68Var.s = -1;
                        v0 = ue7Var.f();
                    } else {
                        int i8 = xrb.r8[0];
                        q68Var.s = i8;
                        v0 = xrb.v0(i8, trbVar);
                    }
                }
                q68Var.r.m(v0);
                paint.setColor(xrb.p1(0.1f, v0));
                h78 a = h78.a(i4, F);
                a.a = hl.M(11.0f);
                a.d();
                q68Var.y = a;
                a.e(q68Var);
            }
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        cq5 cq5Var = this.s;
        if (cq5Var != null && (str = cq5Var.f) != null) {
            bundle.putString("path", str);
        }
        vu3 vu3Var = this.w;
        if (vu3Var != null) {
            String obj = vu3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    public final void t0(boolean z, boolean z2) {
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
        pob pobVar;
        TLRPC.ChatFull chatFull;
        String str2;
        int i10;
        String M0;
        pob pobVar2;
        pob pobVar3;
        boolean z13;
        pob pobVar4;
        pob pobVar5;
        boolean z14;
        String str3;
        int i11;
        String format;
        pob pobVar6;
        pob pobVar7;
        boolean z15;
        boolean z16;
        boolean z17;
        int i12;
        int i13;
        pob pobVar8;
        pob pobVar9;
        pob pobVar10;
        TLRPC.Chat M02;
        if (z && (M02 = getMessagesController().M0(Long.valueOf(this.w0))) != null) {
            this.x0 = M02;
        }
        boolean t0 = gd2.t0(this.x0);
        fpb fpbVar = this.Q;
        if (fpbVar != null) {
            if (this.J == null && (((pobVar8 = this.K) == null || pobVar8.getVisibility() != 0) && (((pobVar9 = this.O) == null || pobVar9.getVisibility() != 0) && ((pobVar10 = this.I) == null || pobVar10.getVisibility() != 0)))) {
                i13 = 8;
            } else {
                i13 = 0;
            }
            fpbVar.setVisibility(i13);
        }
        pob pobVar11 = this.Z;
        if (pobVar11 != null) {
            if (gd2.T(this.x0)) {
                i12 = 0;
            } else {
                i12 = 8;
            }
            pobVar11.setVisibility(i12);
        }
        pob pobVar12 = this.K;
        if (pobVar12 != null) {
            TLRPC.ChatFull chatFull2 = this.y0;
            if (chatFull2 != null && (this.J0 || chatFull2.linked_chat_id != 0)) {
                pobVar12.setVisibility(0);
                if (this.y0.linked_chat_id == 0) {
                    this.K.u(xd6.M0(2131751346, "Discussion"), xd6.M0(2131751338, "DiscussionInfoShort"), false, 2131232120, true);
                } else {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(this.y0.linked_chat_id));
                    if (M03 == null) {
                        this.K.setVisibility(8);
                    } else if (this.J0) {
                        String K = gd2.K(M03, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        pob pobVar13 = this.K;
                        if (isEmpty) {
                            pobVar13.u(xd6.M0(2131751346, "Discussion"), M03.title, false, 2131232120, true);
                        } else {
                            pobVar13.u(xd6.M0(2131751346, "Discussion"), b00.i("@", K), false, 2131232120, true);
                        }
                    } else {
                        String K2 = gd2.K(M03, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        pob pobVar14 = this.K;
                        if (isEmpty2) {
                            String M04 = xd6.M0(2131748629, "LinkedChannel");
                            String str4 = M03.title;
                            pob pobVar15 = this.R;
                            if (pobVar15 != null && pobVar15.getVisibility() == 0) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            pobVar14.u(M04, str4, false, 2131232096, z17);
                        } else {
                            String M05 = xd6.M0(2131748629, "LinkedChannel");
                            String i14 = b00.i("@", K2);
                            pob pobVar16 = this.R;
                            if (pobVar16 != null && pobVar16.getVisibility() == 0) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            pobVar14.u(M05, i14, false, 2131232096, z16);
                        }
                    }
                }
            } else {
                pobVar12.setVisibility(8);
            }
        }
        pob pobVar17 = this.I;
        if (pobVar17 != null) {
            TLRPC.ChatFull chatFull3 = this.y0;
            if (chatFull3 != null && chatFull3.can_set_location) {
                pobVar17.setVisibility(0);
                TLRPC.ChannelLocation channelLocation = this.y0.location;
                boolean z18 = channelLocation instanceof TLRPC.TL_channelLocation;
                pob pobVar18 = this.I;
                if (z18) {
                    pobVar18.q(xd6.M0(2131753946, "AttachLocation"), ((TLRPC.TL_channelLocation) channelLocation).address, z2, true);
                } else {
                    pobVar18.q(xd6.M0(2131753946, "AttachLocation"), "Unknown address", z2, true);
                }
            } else {
                pobVar17.setVisibility(8);
            }
        }
        if (this.J != null) {
            TLRPC.ChatFull chatFull4 = this.y0;
            if (chatFull4 != null && (chatFull4.location instanceof TLRPC.TL_channelLocation)) {
                if (!t0) {
                    format = xd6.M0(2131743576, "TypeLocationGroupEdit");
                } else {
                    format = String.format(b00.k(new StringBuilder("https://"), getMessagesController().N2, "/%s"), gd2.K(this.x0, false));
                }
                String str5 = format;
                pob pobVar19 = this.J;
                String M06 = xd6.M0(2131743577, "TypeLocationGroup");
                pob pobVar20 = this.O;
                if ((pobVar20 != null && pobVar20.getVisibility() == 0) || (((pobVar6 = this.K) != null && pobVar6.getVisibility() == 0) || ((pobVar7 = this.R) != null && pobVar7.getVisibility() == 0))) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                pobVar19.u(M06, str5, false, 2131232096, z15);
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
                    M0 = xd6.M0(i11, str3);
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
                    M0 = xd6.M0(i10, str2);
                }
                String str6 = M0;
                boolean z20 = this.J0;
                pob pobVar21 = this.J;
                if (z20) {
                    String M07 = xd6.M0(2131752234, "ChannelType");
                    pob pobVar22 = this.O;
                    if ((pobVar22 != null && pobVar22.getVisibility() == 0) || (((pobVar4 = this.K) != null && pobVar4.getVisibility() == 0) || ((pobVar5 = this.R) != null && pobVar5.getVisibility() == 0))) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    pobVar21.u(M07, str6, false, 2131232096, z14);
                } else {
                    String M08 = xd6.M0(2131749138, "GroupType");
                    pob pobVar23 = this.O;
                    if ((pobVar23 != null && pobVar23.getVisibility() == 0) || (((pobVar2 = this.K) != null && pobVar2.getVisibility() == 0) || ((pobVar3 = this.R) != null && pobVar3.getVisibility() == 0))) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    pobVar21.u(M08, str6, false, 2131232183, z13);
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
            String M09 = xd6.M0(i8, str);
            pob pobVar24 = this.O;
            String M010 = xd6.M0(2131752186, "ChatHistoryShort");
            if (this.R != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            pobVar24.u(M010, M09, z2, 2131232120, z11);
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
                s0();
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
                        this.O.setTranslationY((-pobVar.getHeight()) / 2.0f);
                    }
                    this.O.setVisibility(0);
                    for (int i17 = 0; i17 < arrayList.size(); i17++) {
                        ((View) arrayList.get(i17)).setTranslationY((1.0f - this.O.getAlpha()) * (-this.O.getHeight()));
                    }
                    pob pobVar25 = this.O;
                    if (z2) {
                        float alpha = pobVar25.getAlpha();
                        if (z12) {
                            f3 = 1.0f;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f3);
                        this.T0 = ofFloat;
                        ofFloat.addUpdateListener(new lk(this, arrayList, (byte) 8));
                        this.T0.addListener(new qw(this, z12, arrayList, (byte) 2));
                        this.T0.setDuration(320L);
                        this.T0.setInterpolator(v43.h);
                        this.T0.start();
                    } else {
                        if (z12) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        pobVar25.setAlpha(f);
                        pob pobVar26 = this.O;
                        float f5 = (-pobVar26.getHeight()) / 2.0f;
                        if (z12) {
                            f2 = 0.0f;
                        } else {
                            f2 = 1.0f;
                        }
                        pobVar26.setTranslationY(f5 * f2);
                        pob pobVar27 = this.O;
                        if (!z12) {
                            f4 = 0.0f;
                        }
                        pobVar27.setScaleY((f4 * 0.8f) + 0.2f);
                        pob pobVar28 = this.O;
                        if (z12) {
                            i9 = 0;
                        } else {
                            i9 = 8;
                        }
                        pobVar28.setVisibility(i9);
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
                pob pobVar29 = this.V;
                if (pobVar29 != null) {
                    if (pobVar29.getParent() == null) {
                        i = 0;
                        this.S.addView(this.V, this.S.indexOfChild(this.U) + 1, rwe.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    pob pobVar30 = this.V;
                    if (this.y0.requests_pending > 0) {
                        i7 = i;
                    } else {
                        i7 = 8;
                    }
                    pobVar30.setVisibility(i7);
                } else {
                    i = 0;
                }
                if (this.J0 && !gd2.Y(this.x0)) {
                    pob pobVar31 = this.U;
                    String M011 = xd6.M0(2131752247, "ChannelSubscribers");
                    Object[] objArr = new Object[1];
                    objArr[i] = Integer.valueOf(this.y0.participants_count);
                    pobVar31.u(M011, String.format("%d", objArr), false, 2131232183, true);
                    pob pobVar32 = this.Y;
                    CharSequence M012 = xd6.M0(2131752419, null);
                    TLRPC.ChatFull chatFull5 = this.y0;
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = Integer.valueOf(Math.max(chatFull5.banned_count, chatFull5.kicked_count));
                    CharSequence format2 = String.format("%d", objArr2);
                    pob pobVar33 = this.Z;
                    if (pobVar33 != null && pobVar33.getVisibility() == 0) {
                        z10 = 1;
                    } else {
                        z10 = i;
                    }
                    pobVar32.u(M012, format2, false, 2131232423, z10);
                    z3 = z2;
                } else {
                    boolean T = gd2.T(this.x0);
                    pob pobVar34 = this.U;
                    if (T) {
                        CharSequence M013 = xd6.M0(2131752341, "ChannelMembers");
                        Object[] objArr3 = new Object[1];
                        objArr3[i] = Integer.valueOf(this.y0.participants_count);
                        pobVar34.u(M013, String.format("%d", objArr3), false, 2131232183, true);
                    } else {
                        CharSequence M014 = xd6.M0(2131752341, "ChannelMembers");
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(this.y0.participants.participants.size());
                        CharSequence format3 = String.format("%d", objArr4);
                        if (this.V.getVisibility() == 0) {
                            z7 = 1;
                        } else {
                            z7 = i;
                        }
                        pobVar34.u(M014, format3, false, 2131232183, z7);
                    }
                    TLRPC.Chat chat = this.x0;
                    if (chat.gigagroup && !gd2.Y(chat)) {
                        pob pobVar35 = this.Y;
                        CharSequence M015 = xd6.M0(2131752419, null);
                        TLRPC.ChatFull chatFull6 = this.y0;
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(Math.max(chatFull6.banned_count, chatFull6.kicked_count));
                        CharSequence format4 = String.format("%d", objArr5);
                        pob pobVar36 = this.Z;
                        if (pobVar36 != null && pobVar36.getVisibility() == 0) {
                            z9 = 1;
                        } else {
                            z9 = i;
                        }
                        pobVar35.u(M015, format4, false, 2131232423, z9);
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
                            i4 = lg2.n0(tL_chatBannedRights) + i19;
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
                        pob pobVar37 = this.Y;
                        String M016 = xd6.M0(2131752295, null);
                        Integer valueOf = Integer.valueOf(i4);
                        Integer valueOf2 = Integer.valueOf(i5);
                        Object[] objArr6 = new Object[2];
                        objArr6[i] = valueOf;
                        objArr6[1] = valueOf2;
                        pobVar37.u(M016, String.format("%d/%d", objArr6), z2, 2131232284, true);
                        z3 = z2;
                    }
                    pob pobVar38 = this.V;
                    if (pobVar38 != null) {
                        CharSequence M017 = xd6.M0(2131748381, "MemberRequests");
                        Object[] objArr7 = new Object[1];
                        objArr7[i] = Integer.valueOf(this.y0.requests_pending);
                        CharSequence format5 = String.format("%d", objArr7);
                        pob pobVar39 = this.Z;
                        if (pobVar39 != null && pobVar39.getVisibility() == 0) {
                            z8 = 1;
                        } else {
                            z8 = i;
                        }
                        pobVar38.u(M017, format5, false, 2131232348, z8);
                    }
                }
                pob pobVar40 = this.X;
                String M018 = xd6.M0(2131752484, "ChannelAdministrators");
                boolean T2 = gd2.T(this.x0);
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
                pobVar40.u(M018, String.format("%d", objArr8), false, 2131232057, true);
            } else {
                z3 = z2;
                i = 0;
                if (this.J0 && !gd2.Y(this.x0)) {
                    this.U.o(2131232183, xd6.M0(2131752247, "ChannelSubscribers"), true);
                    pob pobVar41 = this.Y;
                    String M019 = xd6.M0(2131752419, null);
                    pob pobVar42 = this.Z;
                    if (pobVar42 != null && pobVar42.getVisibility() == 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    pobVar41.o(2131232098, M019, z6);
                } else {
                    pob pobVar43 = this.U;
                    String M020 = xd6.M0(2131752341, "ChannelMembers");
                    pob pobVar44 = this.Z;
                    if (pobVar44 != null && pobVar44.getVisibility() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    pobVar43.o(2131232183, M020, z4);
                    boolean z23 = this.x0.gigagroup;
                    pob pobVar45 = this.Y;
                    if (z23) {
                        String M021 = xd6.M0(2131752419, null);
                        pob pobVar46 = this.Z;
                        if (pobVar46 != null && pobVar46.getVisibility() == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        pobVar45.o(2131232098, M021, z5);
                    } else {
                        pobVar45.o(2131232284, xd6.M0(2131752295, null), true);
                    }
                }
                this.X.o(2131232057, xd6.M0(2131752484, "ChannelAdministrators"), true);
            }
            pob pobVar47 = this.P;
            if (gd2.w(1, this.x0)) {
                i2 = i;
            } else {
                i2 = 8;
            }
            pobVar47.setVisibility(i2);
            w0(z3);
            if (this.y0 != null && gd2.y(3, this.x0) && (!t0 || !this.x0.creator)) {
                int i22 = this.y0.invitesCount;
                pob pobVar48 = this.W;
                if (i22 > 0) {
                    pobVar48.u(xd6.M0(2131748886, "InviteLinks"), Integer.toString(this.y0.invitesCount), false, 2131232212, true);
                } else {
                    pobVar48.u(xd6.M0(2131748886, "InviteLinks"), "1", false, 2131232212, true);
                }
            } else {
                this.W.setVisibility(8);
            }
        }
        if (this.L != null) {
            x0(null);
        }
    }

    public final void u0(boolean z) {
        gk3 gk3Var;
        xi3 xi3Var;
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
                            lq7.e().j(cv1Var.fa);
                        }
                        if (z && !this.H0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.w0);
                            ((ActionBarLayout) getParentLayout()).b(i, new r3c(bundle));
                            i++;
                        }
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof r3c)) {
                    r3c r3cVar = (r3c) fragmentStack.get(i);
                    if (r3cVar.e() != null && r3cVar.e().id == this.w0) {
                        ((ActionBarLayout) getParentLayout()).c0(r3cVar, false);
                        i--;
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof gk3) && (gk3Var = (gk3) fragmentStack.get(i)) != null && (xi3Var = gk3Var.H3) != null && xi3Var.c()) {
                    gk3Var.H3.a();
                }
                i++;
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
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
            this.l0.u(xd6.M0(2131752977, null), xd6.a0(null, null, 2131752976, Integer.valueOf(i), Integer.valueOf(this.D0.usernames.size())), false, 2131232212, true);
            return;
        }
        this.l0.u(xd6.M0(2131752978, null), "t.me/" + this.D0.username, false, 2131232212, true);
    }

    @Override
    public final boolean w() {
        return false;
    }

    public final void w0(boolean z) {
        String str;
        String str2;
        TLRPC.ChatFull N0 = getMessagesController().N0(this.w0);
        boolean V = gd2.V(this.x0);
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
                        str2 = xd6.M0(2131746098, null);
                    } else {
                        str2 = String.valueOf(i);
                    }
                } else {
                    int min = Math.min(getMediaDataController().n.size(), i);
                    if (min == 0) {
                        str2 = xd6.M0(2131746098, null);
                    } else {
                        str2 = xd6.a0(null, null, 2131746103, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
                    }
                }
            } else {
                str2 = xd6.M0(2131746105, null);
            }
        } else {
            String M0 = xd6.M0(2131746098, null);
            if (N0 != null && N0.paid_reactions_available) {
                str2 = "1";
            } else {
                str = M0;
                this.P.u(xd6.M0(2131746106, null), str, z, 2131232332, true);
            }
        }
        str = str2;
        this.P.u(xd6.M0(2131746106, null), str, z, 2131232332, true);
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
                this.L.u(xd6.M0(2131746815, null), h3b.a1(false, xd6.a0(null, null, 2131746789, Long.valueOf(j)), 0.66f, null), false, 2131232224, true);
                return;
            }
            this.L.u(xd6.M0(2131746815, null), xd6.M0(2131746805, null), false, 2131232224, true);
        }
    }

    @Override
    public final void S() {
    }
}
