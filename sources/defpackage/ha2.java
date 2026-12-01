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
public class ha2 extends e implements xq5, kr7 {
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
    public pha H;
    public boolean H0;
    public xpb I;
    public boolean I0;
    public xpb J;
    public boolean J0;
    public xpb K;
    public boolean K0;
    public xpb L;
    public TLRPC.ChatReactions L0;
    public u78 M;
    public TL_stories.TL_premium_boostsStatus M0;
    public xpb N;
    public boolean N0;
    public xpb O;
    public boolean O0;
    public xpb P;
    public boolean P0;
    public nqb Q;
    public final ArrayList Q0;
    public xpb R;
    public final ea2 R0;
    public LinearLayout S;
    public t69 S0;
    public LinearLayout T;
    public ValueAnimator T0;
    public xpb U;
    public xpb V;
    public xpb W;
    public xpb X;
    public xpb Y;
    public xpb Z;
    public oqa a;
    public xpb a0;
    public hd b;
    public xpb b0;
    public UndoView c;
    public fa2 c0;
    public LinearLayout d;
    public FrameLayout d0;
    public wb0 e;
    public vrb e0;
    public m81 f;
    public xpb f0;
    public xpb g0;
    public AnimatorSet h;
    public cp2 h0;
    public nqb i0;
    public xpb j0;
    public nqb k0;
    public xpb l0;
    public xpb m0;
    public RadialProgressView n;
    public xpb n0;
    public xpb o0;
    public xpb p0;
    public xpb q0;
    public final bc0 r;
    public xpb r0;
    public final yq5 s;
    public nqb s0;
    public nqb t0;
    public xpb u0;
    public TLRPC.FileLocation v0;
    public tv3 w;
    public long w0;
    public u1 x;
    public TLRPC.Chat x0;
    public i3a y;
    public TLRPC.ChatFull y0;
    public TLRPC.TL_chatAdminRights z0;

    public ha2(Bundle bundle) {
        super(bundle);
        int i;
        this.Q0 = new ArrayList();
        this.R0 = new ea2(this);
        this.r = new bc0((atb) null);
        this.w0 = bundle.getLong("chat_id", 0L);
        this.C0 = bundle.getLong("user_id", 0L);
        if (this.w0 != 0) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.w0));
            if (M0 != null && ae2.V(M0)) {
                i = 1;
            } else {
                i = 2;
            }
            this.s = new yq5(i, true, true);
            return;
        }
        this.s = new yq5(0, false, false);
    }

    public static lqa Z(ha2 ha2Var) {
        return ha2Var.simpleActionBar;
    }

    public static lqa a0(ha2 ha2Var) {
        return ha2Var.simpleActionBar;
    }

    public static SpannableStringBuilder b0(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        jh4 jh4Var = new jh4(10);
        jh4Var.a.setTypeface(gl.o1("fonts/num.otf"));
        jh4Var.f = etb.w0(null, etb.Ck, false);
        jh4Var.n = false;
        spannableStringBuilder.setSpan(jh4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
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
        gl.d3(new mi1(this, photoSize2, inputFile, inputFile2, videoSize, photoSize, d, str));
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.m6));
        hashSet.add(Integer.valueOf(etb.yj));
        hashSet.add(Integer.valueOf(etb.xj));
        hashSet.add(Integer.valueOf(etb.wj));
        hashSet.add(Integer.valueOf(etb.U7));
        hashSet.add(Integer.valueOf(etb.T7));
        hashSet.add(Integer.valueOf(etb.S7));
        hashSet.add(Integer.valueOf(etb.R7));
        hashSet.add(Integer.valueOf(etb.Q7));
        hashSet.add(Integer.valueOf(etb.P7));
        hashSet.add(Integer.valueOf(etb.O7));
        hashSet.add(Integer.valueOf(etb.J7));
        hashSet.add(Integer.valueOf(etb.B6));
        hashSet.add(Integer.valueOf(etb.b7));
        hashSet.add(Integer.valueOf(etb.z6));
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.v8));
    }

    public final boolean c0(boolean z) {
        tv3 tv3Var;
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
            tv3 tv3Var2 = this.w;
            if ((tv3Var2 != null && !this.D0.first_name.equals(tv3Var2.getText().toString())) || ((editTextBoldCursor2 = this.F) != null && !str3.equals(editTextBoldCursor2.getText().toString()))) {
                if (z) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = ue6.M0(2131743371, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    hdVar.U = ue6.M0(2131752956, null);
                    alertDialog$Builder.j(ue6.M0(2131754201, null), new ba2(this, (byte) 0));
                    alertDialog$Builder.g(ue6.M0(2131747297, null), new ba2(this, (byte) 1));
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
        if ((chatFull != null && ae2.T(this.x0) && this.y0.hidden_prehistory != this.K0) || (((tv3Var = this.w) != null && !this.x0.title.equals(tv3Var.getText().toString())) || (((editTextBoldCursor = this.F) != null && !str3.equals(editTextBoldCursor.getText().toString())) || this.F0 != this.x0.forum))) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = ue6.M0(2131743371, "UserRestrictionsApplyChanges");
                hd hdVar2 = alertDialog$Builder2.a;
                hdVar2.S = M02;
                if (this.J0) {
                    hdVar2.U = ue6.M0(2131752263, "ChannelSettingsChangedAlert");
                } else {
                    hdVar2.U = ue6.M0(2131749147, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder2.j(ue6.M0(2131754201, "ApplyTheme"), new ba2(this, (byte) 2));
                alertDialog$Builder2.g(ue6.M0(2131747297, "PassportDiscard"), new ba2(this, (byte) 3));
                showDialog(hdVar2);
            }
            return false;
        }
        return true;
    }

    @Override
    public final android.view.View createView(android.content.Context r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ha2.createView(android.content.Context):android.view.View");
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
            z77 z77Var = (z77) m00.g(1, arrayList);
            if (!TextUtils.isEmpty(z77Var.z)) {
                str = z77Var.z.toString();
            } else if (!TextUtils.isEmpty(z77Var.v)) {
                str = z77Var.v.toString();
            } else {
                str = "";
            }
        } else {
            str = null;
        }
        TLRPC.ChatFull chatFull = this.y0;
        if (chatFull != null && !chatFull.has_welcome_messages && str == null) {
            str = ue6.M0(2131742440, null);
        }
        this.f0.u(ue6.M0(2131742446, null), str, false, 2131231933, true);
    }

    @Override
    public final void didReceivedNotification(int r13, int r14, java.lang.Object... r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ha2.didReceivedNotification(int, int, java.lang.Object[]):void");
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
        ki1 ki1Var = new ki1(-this.x0.id);
        ki1Var.m0 = this;
        presentFragment(ki1Var);
        fg7.s1(this.currentAccount).Y3.edit().putInt("boostingappearance", fg7.s1(this.currentAccount).Y3.getInt("boostingappearance", 0) + 1).apply();
    }

    public final void g0(hd hdVar, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, long j, kh1 kh1Var) {
        hdVar.dismiss();
        if (getParentActivity() == null) {
            return;
        }
        o76 o76Var = new o76(35, this.currentAccount, getResourceProvider(), getParentActivity(), this);
        o76Var.m1(kh1Var);
        o76Var.l1(tL_premium_boostsStatus, true);
        o76Var.n1(j);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            o76Var.H2 = new sy1(this, M0, (byte) 24);
        }
        showDialog(o76Var);
    }

    @Override
    public final sh8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.w.getText().toString();
    }

    @Override
    public final i3a getScrollViewForSimpleGlass() {
        return this.y;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fa2 fa2Var = this.c0;
        int i = etb.i6;
        arrayList.add(new eub(fa2Var, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(this.c0, 4, new Class[]{xpb.class}, new String[]{"textView"}, (Drawable[]) null, (dub) null, etb.u6));
        arrayList.add(new eub(this.c0, 0, new Class[]{xpb.class}, new String[]{"imageView"}, (Drawable[]) null, (dub) null, etb.v6));
        arrayList.add(new eub(this.U, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(this.X, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(this.W, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        xpb xpbVar = this.V;
        if (xpbVar != null) {
            arrayList.add(new eub(xpbVar, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        }
        arrayList.add(new eub(this.Y, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(this.Z, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(this.J, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(this.O, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(this.I, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(this.w, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.k6));
        arrayList.add(new eub(this.w, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.l6));
        LinearLayout linearLayout = this.E;
        int i2 = etb.d6;
        arrayList.add(new eub(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i2));
        arrayList.add(new eub(this.G, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i2));
        arrayList.add(new eub(this.d0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i2));
        arrayList.add(new eub((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i2));
        arrayList.add(new eub(this.S, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i2));
        arrayList.add(new eub(this.e0, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(this.e0, 4, new Class[]{vrb.class}, new String[]{"textView"}, (Drawable[]) null, (dub) null, etb.p7));
        arrayList.add(new eub((View) null, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(this.P, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        xpb xpbVar2 = this.L;
        if (xpbVar2 != null) {
            arrayList.add(new eub(xpbVar2, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        }
        xpb xpbVar3 = this.b0;
        if (xpbVar3 != null) {
            arrayList.add(new eub(xpbVar3, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        }
        return arrayList;
    }

    public final void h0(FrameLayout frameLayout, View view) {
        SpannableStringBuilder T2;
        if (!this.G0) {
            TLRPC.ChatFull chatFull = this.y0;
            if (chatFull != null && chatFull.linked_chat_id != 0) {
                T2 = gl.T2(ue6.M0(2131752238, "ChannelTopicsDiscussionForbidden"));
            } else {
                T2 = gl.T2(ue6.G(getMessagesController().l4.x1.f(), "ChannelTopicsForbidden", new Object[0]));
            }
            p31.b0(this).Q(2131624292, 36, T2).j();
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
        bp0 bp0Var = new bp0(this, view, (byte) 1);
        eVar.c = z;
        eVar.d = z2;
        eVar.e = z3;
        eVar.h = bp0Var;
        presentFragment((e) eVar);
    }

    public final void i0() {
        int i = this.currentAccount;
        TL_bots.BotVerifierSettings botVerifierSettings = this.E0.bot_info.verifier_settings;
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        Bundle j = nf4.j(16, "onlySelect", "dialogsType", true);
        j.putBoolean("resetDelegate", false);
        yk3 yk3Var = new yk3(j);
        yk3Var.setCurrentAccount(i);
        yk3Var.E2 = new ef(yk3Var, i, this.C0, botVerifierSettings);
        S.presentFragment(yk3Var);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(long j, long j2) {
        fg7.s1(this.currentAccount).Z2(j, j2, true, false, new o92(this, (byte) 1));
    }

    public final void k0() {
        this.P0 = true;
        or7 f = or7.f(this.currentAccount);
        int i = fg7.s5;
        f.k(2, 2);
    }

    public final void l0() {
        this.v0 = null;
        long j = this.C0;
        if (j == 0) {
            fg7.s1(this.currentAccount).z(this.w0, null, null, null, null, 0.0d, null, null, null, null);
        } else {
            TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
            tL_photos_updateProfilePhoto.bot = getMessagesController().o1(j);
            tL_photos_updateProfilePhoto.flags |= 2;
            tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
            getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new aa2(this, (byte) 2));
        }
        s0(false, true);
        wb0 wb0Var = this.e;
        Object obj = this.D0;
        if (obj == null) {
            obj = this.x0;
        }
        wb0Var.n(null, null, this.r, obj);
        this.S0.H(0);
        this.c0.e.d();
    }

    public final void m0() {
        TLRPC.TL_messages_getExportedChatInvites tL_messages_getExportedChatInvites = new TLRPC.TL_messages_getExportedChatInvites();
        tL_messages_getExportedChatInvites.peer = getMessagesController().j1(-this.w0);
        tL_messages_getExportedChatInvites.admin_id = getMessagesController().q1(getUserConfig().f());
        tL_messages_getExportedChatInvites.limit = 0;
        getConnectionsManager().sendRequest(tL_messages_getExportedChatInvites, new aa2(this, (byte) 0));
    }

    public final void n0() {
        boolean z;
        if (this.v0 != null) {
            z = true;
        } else {
            z = false;
        }
        this.s.n(z, new ca2(this, (byte) 0), new o1(this, (byte) 18), 0);
        this.S0.H(0);
        this.S0.K(43);
        this.c0.e.d();
    }

    public final void o0() {
        tv3 tv3Var;
        boolean z;
        boolean z2;
        String str;
        String str2;
        if (!this.O0 && (tv3Var = this.w) != null) {
            if (tv3Var.a.length() == 0) {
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
                this.b.setOnCancelListener(new st0(this, getConnectionsManager().sendRequest(setbotinfo, new pl(this, setbotinfo, (byte) 20)), (byte) 4));
                this.b.show();
            } else if (!ae2.T(this.x0) && (!this.K0 || this.F0)) {
                getMessagesController().R(getParentActivity(), this.w0, this, new ba2(this, (byte) 5), null);
            } else {
                if (this.y0 != null && ae2.T(this.x0)) {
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
                    hdVar.setOnCancelListener(new os0(this, (byte) 6));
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
                    fg7 messagesController = getMessagesController();
                    long j = this.w0;
                    String obj = this.F.getText().toString();
                    TLRPC.ChatFull chatFull3 = this.y0;
                    messagesController.getClass();
                    TLRPC.TL_messages_editChatAbout tL_messages_editChatAbout = new TLRPC.TL_messages_editChatAbout();
                    tL_messages_editChatAbout.peer = messagesController.j1(-j);
                    tL_messages_editChatAbout.about = obj;
                    messagesController.getConnectionsManager().sendRequest(tL_messages_editChatAbout, new k95(messagesController, chatFull3, obj, (byte) 20), 64);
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
                            if ((fragmentStack.get(i) instanceof ov1) && ((ov1) fragmentStack.get(i)).getArguments().getLong("chat_id") == this.w0) {
                                ((ActionBarLayout) getParentLayout()).a0(i);
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", this.w0);
                                wn5 parentLayout = getParentLayout();
                                HashSet hashSet = y4c.s1;
                                ((ActionBarLayout) parentLayout).b(i, y4c.F0(getMessagesController(), getMessagesStorage(), bundle));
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
        tv3 tv3Var = this.w;
        if (tv3Var != null && tv3Var.e) {
            if (z) {
                tv3Var.m(true);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ha2.onFragmentCreate():boolean");
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yq5 yq5Var = this.s;
        if (yq5Var != null) {
            yq5Var.c();
        }
        if (this.x0 != null) {
            getNotificationCenter().n(this, or7.T);
            getNotificationCenter().n(this, or7.u5);
            getNotificationCenter().n(this, or7.a5);
            getNotificationCenter().n(this, or7.N3);
        } else {
            getNotificationCenter().n(this, or7.E0);
            if (this.D0.bot) {
                getNotificationCenter().n(this, or7.D3);
            }
        }
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, or7.y1);
        getNotificationCenter().n(this, or7.b1);
        tv3 tv3Var = this.w;
        if (tv3Var != null) {
            tv3Var.q();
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
        tv3 tv3Var = this.w;
        if (tv3Var != null) {
            tv3Var.u();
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
        tv3 tv3Var = this.w;
        if (tv3Var != null) {
            tv3Var.v();
            this.w.getEditText().requestFocus();
        }
        t0();
        gl.W2(getParentActivity(), this.classGuid);
        u0(true, true);
        this.s.k();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.F;
            if (editTextBoldCursor != null) {
                cub.l(editTextBoldCursor, 30, etb.G6, null);
            }
            wb0 wb0Var = this.e;
            if (wb0Var != null) {
                wb0Var.invalidate();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final void p0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ha2.p0():void");
    }

    public final void q0(TLRPC.ChatFull chatFull) {
        boolean z;
        vl vlVar;
        this.y0 = chatFull;
        if (chatFull != null) {
            TLRPC.Chat chat = this.x0;
            if (chat == null) {
                chat = getMessagesController().M0(Long.valueOf(this.w0));
                this.x0 = chat;
            }
            if (ae2.T(chat) && !this.y0.hidden_prehistory) {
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
            if (chatFull2 != null && ae2.V(chat2)) {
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
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) nv6.d0(dgc.t0).r.get(((TLRPC.TL_reactionEmoji) reaction2).emoticon);
                            if (tL_availableReaction != null) {
                                vlVar = vl.l(dgc.t0, vl.f(), tL_availableReaction.activate_animation);
                            }
                        } else if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                            vlVar = vl.m(dgc.t0, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id, null, vl.f());
                        } else {
                            vlVar = null;
                        }
                        if (vlVar != null) {
                            arrayList2.add(vlVar);
                            vlVar.a(null);
                        }
                    }
                } else if (chatReactions instanceof TLRPC.TL_chatReactionsAll) {
                    ArrayList arrayList4 = nv6.d0(dgc.t0).n;
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj = arrayList4.get(i2);
                        i2++;
                        TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction2 != null) {
                            vl l = vl.l(dgc.t0, vl.f(), tL_availableReaction2.activate_animation);
                            arrayList2.add(l);
                            l.a(null);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList2);
            if (this.a0 != null && getMessagesController().l4.L2.f && ae2.V(this.x0)) {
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
            xpb xpbVar = this.o0;
            int i2 = 0;
            if (xpbVar != null) {
                if (this.E0 == null) {
                    z = true;
                } else {
                    z = false;
                }
                xpbVar.h(45, z, true);
                TLRPC.UserFull userFull2 = this.E0;
                if (userFull2 != null) {
                    xpb xpbVar2 = this.o0;
                    if (userFull2.starref_program == null) {
                        format = ue6.M0(2131754330, null);
                    } else {
                        format = String.format(Locale.US, "%.1f%%", Float.valueOf(starrefprogram.commission_permille / 10.0f));
                    }
                    xpbVar2.w(format, false);
                }
            }
            xpb xpbVar3 = this.u0;
            if (xpbVar3 != null) {
                TLRPC.UserFull userFull3 = this.E0;
                if (userFull3 != null && (botInfo2 = userFull3.bot_info) != null && botInfo2.verifier_settings != null) {
                    i = 0;
                } else {
                    i = 8;
                }
                xpbVar3.setVisibility(i);
            }
            nqb nqbVar = this.t0;
            if (nqbVar != null) {
                TLRPC.UserFull userFull4 = this.E0;
                if (userFull4 == null || (botInfo = userFull4.bot_info) == null || botInfo.verifier_settings == null) {
                    i2 = 8;
                }
                nqbVar.setVisibility(i2);
            }
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        yq5 yq5Var = this.s;
        if (yq5Var != null) {
            yq5Var.f = bundle.getString("path");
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
        yq5 yq5Var = this.s;
        if (yq5Var != null && (str = yq5Var.f) != null) {
            bundle.putString("path", str);
        }
        tv3 tv3Var = this.w;
        if (tv3Var != null) {
            String obj = tv3Var.getText().toString();
            if (obj.length() != 0) {
                bundle.putString("nameTextView", obj);
            }
        }
    }

    public final void t0() {
        xpb xpbVar;
        xpb xpbVar2;
        boolean z;
        l88 l88Var;
        int v0;
        boolean o;
        int i;
        ArrayList<Integer> arrayList;
        int i2;
        int i3;
        u78 u78Var = this.M;
        if (u78Var != null) {
            TLRPC.Chat chat = this.x0;
            xpb xpbVar3 = this.O;
            if ((xpbVar3 != null && xpbVar3.getVisibility() == 0) || (((xpbVar = this.R) != null && xpbVar.getVisibility() == 0) || ((ae2.n0(this.x0) && ae2.N(this.x0)) || ((xpbVar2 = this.N) != null && xpbVar2.getVisibility() == 0)))) {
                z = true;
            } else {
                z = false;
            }
            Paint paint = u78Var.n;
            int i4 = u78Var.a;
            atb atbVar = u78Var.d;
            if (chat != null) {
                u78Var.w = z;
                vf7 vf7Var = null;
                u78Var.r = new upb(yw3.m(chat.title, etb.o2.getFontMetricsInt(), false, null, 0), 13.0f, gl.o());
                l88 l88Var2 = u78Var.x;
                if (l88Var2 != null) {
                    l88Var2.e(null);
                }
                TLRPC.EmojiStatus emojiStatus = chat.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = (TLRPC.TL_emojiStatusCollectible) emojiStatus;
                    int i5 = l88.j;
                    int i6 = tL_emojiStatusCollectible.center_color | (-16777216);
                    l88Var = new l88(i6, i6, i6, tL_emojiStatusCollectible.document_id);
                    u78Var.x = l88Var;
                } else {
                    if (ae2.I(chat) >= 0) {
                        l88 c = l88.c(i4, ae2.I(chat));
                        c.a = gl.M(11.0f);
                        c.d();
                        l88Var = c;
                    } else {
                        l88Var = null;
                    }
                    u78Var.x = l88Var;
                }
                if (l88Var != null) {
                    l88Var.e(u78Var);
                }
                TLRPC.PeerColor peerColor = chat.color;
                if (peerColor instanceof TLRPC.TL_peerColorCollectible) {
                    TLRPC.TL_peerColorCollectible tL_peerColorCollectible = (TLRPC.TL_peerColorCollectible) peerColor;
                    if (atbVar != null) {
                        o = atbVar.b();
                    } else {
                        o = etb.I.o();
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
                    u78Var.r.m(i);
                    paint.setColor(etb.p1(0.1f, i));
                    l88 l88Var3 = new l88(intValue, i2, i3, tL_peerColorCollectible.gift_emoji_id);
                    l88Var3.a = gl.M(11.0f);
                    l88Var3.d();
                    u78Var.y = l88Var3;
                    l88Var3.e(u78Var);
                    return;
                }
                int F = ae2.F(chat);
                if (F < 7) {
                    int i7 = etb.r8[F];
                    u78Var.s = i7;
                    v0 = etb.v0(i7, atbVar);
                } else {
                    wf7 wf7Var = fg7.s1(dgc.t0).F3;
                    if (wf7Var != null) {
                        vf7Var = wf7Var.d(F);
                    }
                    if (vf7Var != null) {
                        u78Var.s = -1;
                        v0 = vf7Var.f();
                    } else {
                        int i8 = etb.r8[0];
                        u78Var.s = i8;
                        v0 = etb.v0(i8, atbVar);
                    }
                }
                u78Var.r.m(v0);
                paint.setColor(etb.p1(0.1f, v0));
                l88 a = l88.a(i4, F);
                a.a = gl.M(11.0f);
                a.d();
                u78Var.y = a;
                a.e(u78Var);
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
        xpb xpbVar;
        TLRPC.ChatFull chatFull;
        String str2;
        int i10;
        String M0;
        xpb xpbVar2;
        xpb xpbVar3;
        boolean z13;
        xpb xpbVar4;
        xpb xpbVar5;
        boolean z14;
        String str3;
        int i11;
        String format;
        xpb xpbVar6;
        xpb xpbVar7;
        boolean z15;
        boolean z16;
        boolean z17;
        int i12;
        int i13;
        xpb xpbVar8;
        xpb xpbVar9;
        xpb xpbVar10;
        TLRPC.Chat M02;
        if (z && (M02 = getMessagesController().M0(Long.valueOf(this.w0))) != null) {
            this.x0 = M02;
        }
        boolean t0 = ae2.t0(this.x0);
        nqb nqbVar = this.Q;
        if (nqbVar != null) {
            if (this.J == null && (((xpbVar8 = this.K) == null || xpbVar8.getVisibility() != 0) && (((xpbVar9 = this.O) == null || xpbVar9.getVisibility() != 0) && ((xpbVar10 = this.I) == null || xpbVar10.getVisibility() != 0)))) {
                i13 = 8;
            } else {
                i13 = 0;
            }
            nqbVar.setVisibility(i13);
        }
        xpb xpbVar11 = this.Z;
        if (xpbVar11 != null) {
            if (ae2.T(this.x0)) {
                i12 = 0;
            } else {
                i12 = 8;
            }
            xpbVar11.setVisibility(i12);
        }
        xpb xpbVar12 = this.K;
        if (xpbVar12 != null) {
            TLRPC.ChatFull chatFull2 = this.y0;
            if (chatFull2 != null && (this.J0 || chatFull2.linked_chat_id != 0)) {
                xpbVar12.setVisibility(0);
                if (this.y0.linked_chat_id == 0) {
                    this.K.u(ue6.M0(2131751346, "Discussion"), ue6.M0(2131751338, "DiscussionInfoShort"), false, 2131232120, true);
                } else {
                    TLRPC.Chat M03 = getMessagesController().M0(Long.valueOf(this.y0.linked_chat_id));
                    if (M03 == null) {
                        this.K.setVisibility(8);
                    } else if (this.J0) {
                        String K = ae2.K(M03, false);
                        boolean isEmpty = TextUtils.isEmpty(K);
                        xpb xpbVar13 = this.K;
                        if (isEmpty) {
                            xpbVar13.u(ue6.M0(2131751346, "Discussion"), M03.title, false, 2131232120, true);
                        } else {
                            xpbVar13.u(ue6.M0(2131751346, "Discussion"), m00.i("@", K), false, 2131232120, true);
                        }
                    } else {
                        String K2 = ae2.K(M03, false);
                        boolean isEmpty2 = TextUtils.isEmpty(K2);
                        xpb xpbVar14 = this.K;
                        if (isEmpty2) {
                            String M04 = ue6.M0(2131748629, "LinkedChannel");
                            String str4 = M03.title;
                            xpb xpbVar15 = this.R;
                            if (xpbVar15 != null && xpbVar15.getVisibility() == 0) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            xpbVar14.u(M04, str4, false, 2131232096, z17);
                        } else {
                            String M05 = ue6.M0(2131748629, "LinkedChannel");
                            String i14 = m00.i("@", K2);
                            xpb xpbVar16 = this.R;
                            if (xpbVar16 != null && xpbVar16.getVisibility() == 0) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            xpbVar14.u(M05, i14, false, 2131232096, z16);
                        }
                    }
                }
            } else {
                xpbVar12.setVisibility(8);
            }
        }
        xpb xpbVar17 = this.I;
        if (xpbVar17 != null) {
            TLRPC.ChatFull chatFull3 = this.y0;
            if (chatFull3 != null && chatFull3.can_set_location) {
                xpbVar17.setVisibility(0);
                TLRPC.ChannelLocation channelLocation = this.y0.location;
                boolean z18 = channelLocation instanceof TLRPC.TL_channelLocation;
                xpb xpbVar18 = this.I;
                if (z18) {
                    xpbVar18.q(ue6.M0(2131753946, "AttachLocation"), ((TLRPC.TL_channelLocation) channelLocation).address, z2, true);
                } else {
                    xpbVar18.q(ue6.M0(2131753946, "AttachLocation"), "Unknown address", z2, true);
                }
            } else {
                xpbVar17.setVisibility(8);
            }
        }
        if (this.J != null) {
            TLRPC.ChatFull chatFull4 = this.y0;
            if (chatFull4 != null && (chatFull4.location instanceof TLRPC.TL_channelLocation)) {
                if (!t0) {
                    format = ue6.M0(2131743574, "TypeLocationGroupEdit");
                } else {
                    format = String.format(m00.k(new StringBuilder("https://"), getMessagesController().N2, "/%s"), ae2.K(this.x0, false));
                }
                String str5 = format;
                xpb xpbVar19 = this.J;
                String M06 = ue6.M0(2131743575, "TypeLocationGroup");
                xpb xpbVar20 = this.O;
                if ((xpbVar20 != null && xpbVar20.getVisibility() == 0) || (((xpbVar6 = this.K) != null && xpbVar6.getVisibility() == 0) || ((xpbVar7 = this.R) != null && xpbVar7.getVisibility() == 0))) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                xpbVar19.u(M06, str5, false, 2131232096, z15);
            } else {
                boolean z19 = this.x0.noforwards;
                if (this.J0) {
                    if (!t0) {
                        if (z19) {
                            str3 = "TypePrivateRestrictedForwards";
                            i11 = 2131743566;
                        } else {
                            str3 = "TypePrivate";
                            i11 = 2131743569;
                        }
                    } else {
                        str3 = "TypePublic";
                        i11 = 2131743565;
                    }
                    M0 = ue6.M0(i11, str3);
                } else {
                    if (!t0) {
                        if (z19) {
                            str2 = "TypePrivateGroupRestrictedForwards";
                            i10 = 2131743567;
                        } else {
                            str2 = "TypePrivateGroup";
                            i10 = 2131743568;
                        }
                    } else {
                        str2 = "TypePublicGroup";
                        i10 = 2131743564;
                    }
                    M0 = ue6.M0(i10, str2);
                }
                String str6 = M0;
                boolean z20 = this.J0;
                xpb xpbVar21 = this.J;
                if (z20) {
                    String M07 = ue6.M0(2131752234, "ChannelType");
                    xpb xpbVar22 = this.O;
                    if ((xpbVar22 != null && xpbVar22.getVisibility() == 0) || (((xpbVar4 = this.K) != null && xpbVar4.getVisibility() == 0) || ((xpbVar5 = this.R) != null && xpbVar5.getVisibility() == 0))) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    xpbVar21.u(M07, str6, false, 2131232096, z14);
                } else {
                    String M08 = ue6.M0(2131749138, "GroupType");
                    xpb xpbVar23 = this.O;
                    if ((xpbVar23 != null && xpbVar23.getVisibility() == 0) || (((xpbVar2 = this.K) != null && xpbVar2.getVisibility() == 0) || ((xpbVar3 = this.R) != null && xpbVar3.getVisibility() == 0))) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    xpbVar21.u(M08, str6, false, 2131232183, z13);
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
            String M09 = ue6.M0(i8, str);
            xpb xpbVar24 = this.O;
            String M010 = ue6.M0(2131752186, "ChatHistoryShort");
            if (this.R != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            xpbVar24.u(M010, M09, z2, 2131232120, z11);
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
                        this.O.setTranslationY((-xpbVar.getHeight()) / 2.0f);
                    }
                    this.O.setVisibility(0);
                    for (int i17 = 0; i17 < arrayList.size(); i17++) {
                        ((View) arrayList.get(i17)).setTranslationY((1.0f - this.O.getAlpha()) * (-this.O.getHeight()));
                    }
                    xpb xpbVar25 = this.O;
                    if (z2) {
                        float alpha = xpbVar25.getAlpha();
                        if (z12) {
                            f3 = 1.0f;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f3);
                        this.T0 = ofFloat;
                        ofFloat.addUpdateListener(new kk(this, arrayList, (byte) 9));
                        this.T0.addListener(new pw(this, z12, arrayList, (byte) 2));
                        this.T0.setDuration(320L);
                        this.T0.setInterpolator(q53.h);
                        this.T0.start();
                    } else {
                        if (z12) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        xpbVar25.setAlpha(f);
                        xpb xpbVar26 = this.O;
                        float f5 = (-xpbVar26.getHeight()) / 2.0f;
                        if (z12) {
                            f2 = 0.0f;
                        } else {
                            f2 = 1.0f;
                        }
                        xpbVar26.setTranslationY(f5 * f2);
                        xpb xpbVar27 = this.O;
                        if (!z12) {
                            f4 = 0.0f;
                        }
                        xpbVar27.setScaleY((f4 * 0.8f) + 0.2f);
                        xpb xpbVar28 = this.O;
                        if (z12) {
                            i9 = 0;
                        } else {
                            i9 = 8;
                        }
                        xpbVar28.setVisibility(i9);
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
                xpb xpbVar29 = this.V;
                if (xpbVar29 != null) {
                    if (xpbVar29.getParent() == null) {
                        i = 0;
                        this.S.addView(this.V, this.S.indexOfChild(this.U) + 1, vxe.o(-1, -2));
                    } else {
                        i = 0;
                    }
                    xpb xpbVar30 = this.V;
                    if (this.y0.requests_pending > 0) {
                        i7 = i;
                    } else {
                        i7 = 8;
                    }
                    xpbVar30.setVisibility(i7);
                } else {
                    i = 0;
                }
                if (this.J0 && !ae2.Y(this.x0)) {
                    xpb xpbVar31 = this.U;
                    String M011 = ue6.M0(2131752247, "ChannelSubscribers");
                    Object[] objArr = new Object[1];
                    objArr[i] = Integer.valueOf(this.y0.participants_count);
                    xpbVar31.u(M011, String.format("%d", objArr), false, 2131232183, true);
                    xpb xpbVar32 = this.Y;
                    CharSequence M012 = ue6.M0(2131752419, null);
                    TLRPC.ChatFull chatFull5 = this.y0;
                    Object[] objArr2 = new Object[1];
                    objArr2[i] = Integer.valueOf(Math.max(chatFull5.banned_count, chatFull5.kicked_count));
                    CharSequence format2 = String.format("%d", objArr2);
                    xpb xpbVar33 = this.Z;
                    if (xpbVar33 != null && xpbVar33.getVisibility() == 0) {
                        z10 = 1;
                    } else {
                        z10 = i;
                    }
                    xpbVar32.u(M012, format2, false, 2131232423, z10);
                    z3 = z2;
                } else {
                    boolean T = ae2.T(this.x0);
                    xpb xpbVar34 = this.U;
                    if (T) {
                        CharSequence M013 = ue6.M0(2131752341, "ChannelMembers");
                        Object[] objArr3 = new Object[1];
                        objArr3[i] = Integer.valueOf(this.y0.participants_count);
                        xpbVar34.u(M013, String.format("%d", objArr3), false, 2131232183, true);
                    } else {
                        CharSequence M014 = ue6.M0(2131752341, "ChannelMembers");
                        Object[] objArr4 = new Object[1];
                        objArr4[i] = Integer.valueOf(this.y0.participants.participants.size());
                        CharSequence format3 = String.format("%d", objArr4);
                        if (this.V.getVisibility() == 0) {
                            z7 = 1;
                        } else {
                            z7 = i;
                        }
                        xpbVar34.u(M014, format3, false, 2131232183, z7);
                    }
                    TLRPC.Chat chat = this.x0;
                    if (chat.gigagroup && !ae2.Y(chat)) {
                        xpb xpbVar35 = this.Y;
                        CharSequence M015 = ue6.M0(2131752419, null);
                        TLRPC.ChatFull chatFull6 = this.y0;
                        Object[] objArr5 = new Object[1];
                        objArr5[i] = Integer.valueOf(Math.max(chatFull6.banned_count, chatFull6.kicked_count));
                        CharSequence format4 = String.format("%d", objArr5);
                        xpb xpbVar36 = this.Z;
                        if (xpbVar36 != null && xpbVar36.getVisibility() == 0) {
                            z9 = 1;
                        } else {
                            z9 = i;
                        }
                        xpbVar35.u(M015, format4, false, 2131232423, z9);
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
                            i4 = eh2.o0(tL_chatBannedRights) + i19;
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
                        xpb xpbVar37 = this.Y;
                        String M016 = ue6.M0(2131752295, null);
                        Integer valueOf = Integer.valueOf(i4);
                        Integer valueOf2 = Integer.valueOf(i5);
                        Object[] objArr6 = new Object[2];
                        objArr6[i] = valueOf;
                        objArr6[1] = valueOf2;
                        xpbVar37.u(M016, String.format("%d/%d", objArr6), z2, 2131232284, true);
                        z3 = z2;
                    }
                    xpb xpbVar38 = this.V;
                    if (xpbVar38 != null) {
                        CharSequence M017 = ue6.M0(2131748381, "MemberRequests");
                        Object[] objArr7 = new Object[1];
                        objArr7[i] = Integer.valueOf(this.y0.requests_pending);
                        CharSequence format5 = String.format("%d", objArr7);
                        xpb xpbVar39 = this.Z;
                        if (xpbVar39 != null && xpbVar39.getVisibility() == 0) {
                            z8 = 1;
                        } else {
                            z8 = i;
                        }
                        xpbVar38.u(M017, format5, false, 2131232348, z8);
                    }
                }
                xpb xpbVar40 = this.X;
                String M018 = ue6.M0(2131752484, "ChannelAdministrators");
                boolean T2 = ae2.T(this.x0);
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
                xpbVar40.u(M018, String.format("%d", objArr8), false, 2131232057, true);
            } else {
                z3 = z2;
                i = 0;
                if (this.J0 && !ae2.Y(this.x0)) {
                    this.U.o(2131232183, ue6.M0(2131752247, "ChannelSubscribers"), true);
                    xpb xpbVar41 = this.Y;
                    String M019 = ue6.M0(2131752419, null);
                    xpb xpbVar42 = this.Z;
                    if (xpbVar42 != null && xpbVar42.getVisibility() == 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    xpbVar41.o(2131232098, M019, z6);
                } else {
                    xpb xpbVar43 = this.U;
                    String M020 = ue6.M0(2131752341, "ChannelMembers");
                    xpb xpbVar44 = this.Z;
                    if (xpbVar44 != null && xpbVar44.getVisibility() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    xpbVar43.o(2131232183, M020, z4);
                    boolean z23 = this.x0.gigagroup;
                    xpb xpbVar45 = this.Y;
                    if (z23) {
                        String M021 = ue6.M0(2131752419, null);
                        xpb xpbVar46 = this.Z;
                        if (xpbVar46 != null && xpbVar46.getVisibility() == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        xpbVar45.o(2131232098, M021, z5);
                    } else {
                        xpbVar45.o(2131232284, ue6.M0(2131752295, null), true);
                    }
                }
                this.X.o(2131232057, ue6.M0(2131752484, "ChannelAdministrators"), true);
            }
            xpb xpbVar47 = this.P;
            if (ae2.w(1, this.x0)) {
                i2 = i;
            } else {
                i2 = 8;
            }
            xpbVar47.setVisibility(i2);
            x0(z3);
            if (this.y0 != null && ae2.y(3, this.x0) && (!t0 || !this.x0.creator)) {
                int i22 = this.y0.invitesCount;
                xpb xpbVar48 = this.W;
                if (i22 > 0) {
                    xpbVar48.u(ue6.M0(2131748886, "InviteLinks"), Integer.toString(this.y0.invitesCount), false, 2131232212, true);
                } else {
                    xpbVar48.u(ue6.M0(2131748886, "InviteLinks"), "1", false, 2131232212, true);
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
        yk3 yk3Var;
        qj3 qj3Var;
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int i = 0;
            while (i < fragmentStack.size()) {
                if (fragmentStack.get(i) instanceof ov1) {
                    ov1 ov1Var = (ov1) fragmentStack.get(i);
                    if (ov1Var.getArguments().getLong("chat_id") == this.w0) {
                        ((ActionBarLayout) getParentLayout()).c0(ov1Var, false);
                        ov1Var.clearViews();
                        if (((ActionBarLayout) getParentLayout()).b(i, ov1Var)) {
                            or7.e().j(ov1Var.fa);
                        }
                        if (z && !this.H0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", this.w0);
                            ((ActionBarLayout) getParentLayout()).b(i, new y4c(bundle));
                            i++;
                        }
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof y4c)) {
                    y4c y4cVar = (y4c) fragmentStack.get(i);
                    if (y4cVar.f() != null && y4cVar.f().id == this.w0) {
                        ((ActionBarLayout) getParentLayout()).c0(y4cVar, false);
                        i--;
                    }
                } else if (z && this.H0 && (fragmentStack.get(i) instanceof yk3) && (yk3Var = (yk3) fragmentStack.get(i)) != null && (qj3Var = yk3Var.H3) != null && qj3Var.c()) {
                    yk3Var.H3.a();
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
            this.l0.u(ue6.M0(2131752977, null), ue6.a0(null, null, 2131752976, Integer.valueOf(i), Integer.valueOf(this.D0.usernames.size())), false, 2131232212, true);
            return;
        }
        this.l0.u(ue6.M0(2131752978, null), "t.me/" + this.D0.username, false, 2131232212, true);
    }

    @Override
    public final boolean x() {
        return false;
    }

    public final void x0(boolean z) {
        String str;
        String str2;
        TLRPC.ChatFull N0 = getMessagesController().N0(this.w0);
        boolean V = ae2.V(this.x0);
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
                        str2 = ue6.M0(2131746096, null);
                    } else {
                        str2 = String.valueOf(i);
                    }
                } else {
                    int min = Math.min(getMediaDataController().n.size(), i);
                    if (min == 0) {
                        str2 = ue6.M0(2131746096, null);
                    } else {
                        str2 = ue6.a0(null, null, 2131746101, Integer.valueOf(min), Integer.valueOf(getMediaDataController().n.size()));
                    }
                }
            } else {
                str2 = ue6.M0(2131746103, null);
            }
        } else {
            String M0 = ue6.M0(2131746096, null);
            if (N0 != null && N0.paid_reactions_available) {
                str2 = "1";
            } else {
                str = M0;
                this.P.u(ue6.M0(2131746104, null), str, z, 2131232332, true);
            }
        }
        str = str2;
        this.P.u(ue6.M0(2131746104, null), str, z, 2131232332, true);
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
                this.L.u(ue6.M0(2131746813, null), m4b.b1(false, ue6.a0(null, null, 2131746787, Long.valueOf(j)), 0.66f, null), false, 2131232224, true);
                return;
            }
            this.L.u(ue6.M0(2131746813, null), ue6.M0(2131746803, null), false, 2131232224, true);
        }
    }

    @Override
    public final void U() {
    }
}
