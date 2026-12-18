package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;
public final class bn4 extends e {
    public int H;
    public int I;
    public ArrayList J;
    public ArrayList K;
    public final LongSparseIntArray L;
    public rm4 M;
    public sm4 N;
    public wm4 O;
    public final ArrayList P;
    public int Q;
    public boolean R;
    public final ArrayList S;
    public final ArrayList T;
    public float U;
    public pr5 V;
    public boolean W;
    public wc4 X;
    public int Y;
    public int Z;
    public ev a;
    public int a0;
    public ym4 b;
    public c3b c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean h;
    public boolean n;
    public final ko7 r;
    public boolean s;
    public boolean w;
    public CharSequence x;
    public boolean y;

    public bn4(ko7 ko7Var, ArrayList arrayList) {
        super(null);
        ko7 ko7Var2;
        this.d = -1;
        this.y = true;
        this.P = new ArrayList();
        this.S = new ArrayList();
        this.T = new ArrayList();
        this.U = -5.0f;
        this.r = ko7Var;
        if (ko7Var == null) {
            ko7 ko7Var3 = new ko7();
            this.r = ko7Var3;
            ko7Var3.a = 2;
            while (true) {
                Object obj = getMessagesController().O0.get(this.r.a);
                ko7Var2 = this.r;
                if (obj == null) {
                    break;
                }
                ko7Var2.a++;
            }
            ko7Var2.b = "";
            ko7Var2.m = (int) (Math.random() * 8.0d);
            this.s = true;
        }
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(cm.M(17.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r.b);
        this.x = spannableStringBuilder;
        CharSequence m = m14.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.x = m;
        this.x = ug7.H5(m, this.r.c, textPaint.getFontMetricsInt(), false);
        boolean z = !this.r.n;
        this.y = z;
        rm.r(this.currentAccount, z);
        ko7 ko7Var4 = this.r;
        this.H = ko7Var4.g;
        this.I = ko7Var4.m;
        ArrayList arrayList2 = new ArrayList(this.r.h);
        this.J = arrayList2;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        this.K = new ArrayList(this.r.i);
        this.L = this.r.j.clone();
    }

    public static void D0(ko7 ko7Var, int i, String str, ArrayList arrayList, boolean z, int i2, ArrayList arrayList2, ArrayList arrayList3, boolean z2, boolean z3, boolean z4, boolean z5, e eVar, Runnable runnable) {
        if (ko7Var.g != i || z4) {
            ko7Var.e = -1;
            if (z5) {
                ko7Var.d = -1;
            }
        }
        ko7Var.g = i;
        ko7Var.b = str;
        ko7Var.c = arrayList;
        ko7Var.m = i2;
        ko7Var.i = arrayList3;
        ko7Var.h = arrayList2;
        ko7Var.n = z;
        if (z2) {
            ep7 messagesController = eVar.getMessagesController();
            HashSet hashSet = messagesController.t4;
            ArrayList arrayList4 = messagesController.L0;
            if (z3) {
                int size = arrayList4.size();
                int i3 = 254;
                for (int i4 = 0; i4 < size; i4++) {
                    i3 = Math.min(i3, ((ko7) messagesController.L0.get(i4)).f);
                }
                ko7Var.f = i3 - 1;
                boolean d = ((ko7) messagesController.L0.get(0)).d();
                ArrayList arrayList5 = messagesController.L0;
                if (d) {
                    arrayList5.add(1, ko7Var);
                } else {
                    arrayList5.add(0, ko7Var);
                }
            } else {
                int size2 = arrayList4.size();
                int i5 = 0;
                for (int i6 = 0; i6 < size2; i6++) {
                    i5 = Math.max(i5, ((ko7) messagesController.L0.get(i6)).f);
                }
                ko7Var.f = i5 + 1;
                messagesController.L0.add(ko7Var);
            }
            messagesController.O0.put(ko7Var.a, ko7Var);
            int i7 = ko7Var.a;
            if (i7 != 0 && hashSet.remove(Integer.valueOf(i7))) {
                messagesController.L4();
            }
            if (hashSet.contains(0)) {
                messagesController.i5(null);
            }
            if (messagesController.L0.size() == 1 && hwa.m(messagesController.currentAccount) != 5) {
                hwa.n1 = 5;
                a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", hwa.n1).apply();
            }
            messagesController.q3();
        } else {
            eVar.getMessagesController().G3(ko7Var);
        }
        sr7 messagesStorage = eVar.getMessagesStorage();
        messagesStorage.a.b(new w37(messagesStorage, ko7Var, z3, (byte) 6));
        if (z3) {
            TLRPC.TL_messages_updateDialogFiltersOrder tL_messages_updateDialogFiltersOrder = new TLRPC.TL_messages_updateDialogFiltersOrder();
            ArrayList T0 = eVar.getMessagesController().T0();
            int size3 = T0.size();
            for (int i8 = 0; i8 < size3; i8 = ny6.e(((ko7) T0.get(i8)).a, i8, 1, tL_messages_updateDialogFiltersOrder.order)) {
            }
            eVar.getConnectionsManager().sendRequest(tL_messages_updateDialogFiltersOrder, null);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public static void F0(TLRPC.TL_error tL_error, e eVar, d51 d51Var) {
        if (tL_error != null && !TextUtils.isEmpty(tL_error.text)) {
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                new ig6(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("PEERS_LIST_EMPTY".equals(tL_error.text)) {
                cyb.v(null, 2131750607, d51Var, null);
            } else if ("USER_CHANNELS_TOO_MUCH".equals(tL_error.text)) {
                cyb.v(null, 2131750606, d51Var, null);
            } else if ("CHANNELS_TOO_MUCH".equals(tL_error.text)) {
                new ig6(5, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                new ig6(12, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                new ig6(13, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("INVITE_SLUG_EXPIRED".equals(tL_error.text)) {
                cyb.v(null, 2131747819, d51Var, null);
            } else if ("FILTER_INCLUDE_TOO_MUCH".equals(tL_error.text)) {
                new ig6(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("DIALOG_FILTERS_TOO_MUCH".equals(tL_error.text)) {
                new ig6(3, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else {
                cyb.v(null, 2131743401, d51Var, null);
            }
        }
    }

    public static void H0(final ko7 ko7Var, final int i, final String str, final ArrayList arrayList, final boolean z, final int i2, final ArrayList arrayList2, final ArrayList arrayList3, LongSparseIntArray longSparseIntArray, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final boolean z6, final e eVar, final Runnable runnable) {
        ArrayList<TLRPC.InputPeer> arrayList4;
        ArrayList arrayList5;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        ee eeVar = null;
        int i3 = 3;
        int i4 = 0;
        if (z6) {
            ee eeVar2 = new ee(3, null, eVar.getParentActivity());
            eeVar2.m0 = false;
            eeVar2.show();
            eeVar = eeVar2;
        }
        TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
        tL_messages_updateDialogFilter.id = ko7Var.a;
        tL_messages_updateDialogFilter.flags |= 1;
        TLRPC.TL_dialogFilter tL_dialogFilter = new TLRPC.TL_dialogFilter();
        tL_messages_updateDialogFilter.filter = tL_dialogFilter;
        int i5 = ep7.z5;
        tL_dialogFilter.contacts = (i & 1) != 0;
        tL_dialogFilter.non_contacts = (i & 2) != 0;
        tL_dialogFilter.groups = (i & 4) != 0;
        tL_dialogFilter.broadcasts = (i & 8) != 0;
        tL_dialogFilter.bots = (i & 16) != 0;
        tL_dialogFilter.exclude_muted = (i & 32) != 0;
        tL_dialogFilter.exclude_read = (i & 64) != 0;
        tL_dialogFilter.exclude_archived = (i & 128) != 0;
        tL_dialogFilter.id = ko7Var.a;
        tL_dialogFilter.title = new TLRPC.TL_textWithEntities();
        TLRPC.TL_dialogFilter tL_dialogFilter2 = tL_messages_updateDialogFilter.filter;
        TLRPC.TL_textWithEntities tL_textWithEntities = tL_dialogFilter2.title;
        tL_textWithEntities.text = str;
        tL_textWithEntities.entities = arrayList;
        tL_dialogFilter2.title_noanimate = z;
        int i6 = tL_dialogFilter2.flags;
        if (i2 < 0) {
            tL_dialogFilter2.flags = i6 & (-134217729);
            tL_dialogFilter2.color = 0;
        } else {
            tL_dialogFilter2.flags = i6 | 134217728;
            tL_dialogFilter2.color = i2;
        }
        ep7 messagesController = eVar.getMessagesController();
        ArrayList arrayList6 = new ArrayList();
        if (longSparseIntArray.size() != 0) {
            int size = longSparseIntArray.size();
            for (int i7 = 0; i7 < size; i7++) {
                long keyAt = longSparseIntArray.keyAt(i7);
                if (!gl3.B(keyAt)) {
                    arrayList6.add(Long.valueOf(keyAt));
                }
            }
            Collections.sort(arrayList6, new bm4(longSparseIntArray, (byte) 0));
        }
        int i8 = 0;
        while (i8 < i3) {
            TLRPC.TL_dialogFilter tL_dialogFilter3 = tL_messages_updateDialogFilter.filter;
            if (i8 == 0) {
                arrayList4 = tL_dialogFilter3.include_peers;
                arrayList5 = arrayList2;
            } else if (i8 == 1) {
                arrayList4 = tL_dialogFilter3.exclude_peers;
                arrayList5 = arrayList3;
            } else {
                arrayList4 = tL_dialogFilter3.pinned_peers;
                arrayList5 = arrayList6;
            }
            int size2 = arrayList5.size();
            while (i4 < size2) {
                ArrayList arrayList7 = arrayList5;
                Long l = (Long) arrayList7.get(i4);
                ee eeVar3 = eeVar;
                int i9 = size2;
                long longValue = l.longValue();
                if ((i8 != 0 || longSparseIntArray.indexOfKey(longValue) < 0) && !gl3.B(longValue)) {
                    if (longValue > 0) {
                        TLRPC.User X1 = messagesController.X1(l);
                        if (X1 != null) {
                            TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
                            tL_inputPeerUser.user_id = longValue;
                            tL_inputPeerUser.access_hash = X1.access_hash;
                            arrayList4.add(tL_inputPeerUser);
                        }
                    } else {
                        long j = -longValue;
                        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
                        if (M0 != null) {
                            if (dg2.T(M0)) {
                                TLRPC.TL_inputPeerChannel tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
                                tL_inputPeerChannel.channel_id = j;
                                tL_inputPeerChannel.access_hash = M0.access_hash;
                                arrayList4.add(tL_inputPeerChannel);
                            } else {
                                TLRPC.TL_inputPeerChat tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
                                tL_inputPeerChat.chat_id = j;
                                arrayList4.add(tL_inputPeerChat);
                            }
                        }
                    }
                }
                i4++;
                eeVar = eeVar3;
                size2 = i9;
                arrayList5 = arrayList7;
            }
            i8++;
            i3 = 3;
            i4 = 0;
        }
        final ee eeVar4 = eeVar;
        eVar.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                final boolean z7 = z6;
                final ee eeVar5 = eeVar4;
                final ko7 ko7Var2 = ko7Var;
                final int i10 = i;
                final String str2 = str;
                final ArrayList arrayList8 = arrayList;
                final boolean z8 = z;
                final int i11 = i2;
                final ArrayList arrayList9 = arrayList2;
                final ArrayList arrayList10 = arrayList3;
                final boolean z9 = z2;
                final boolean z10 = z3;
                final boolean z11 = z4;
                final boolean z12 = z5;
                final e eVar2 = eVar;
                final Runnable runnable2 = runnable;
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z13 = z7;
                        Runnable runnable3 = runnable2;
                        if (z13) {
                            ee eeVar6 = eeVar5;
                            if (eeVar6 != null) {
                                try {
                                    eeVar6.dismiss();
                                } catch (Exception e) {
                                    pj4.g(e, true);
                                }
                            }
                            bn4.D0(ko7Var2, i10, str2, arrayList8, z8, i11, arrayList9, arrayList10, z9, z10, z11, z12, eVar2, runnable3);
                        } else if (runnable3 != null) {
                            runnable3.run();
                        }
                    }
                });
            }
        });
        if (z6) {
            return;
        }
        D0(ko7Var, i, str, arrayList, z, i2, arrayList2, arrayList3, z2, z3, z4, z5, eVar, null);
    }

    public static CharSequence M0(int i, String str, boolean z) {
        Context context;
        if (i >= 0) {
            SharedPreferences e1 = ep7.e1();
            if (!e1.getBoolean("n_" + i, false) && (context = a.b) != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.append((CharSequence) "  ");
                SpannableString spannableString = new SpannableString("NEW");
                if (z) {
                    Drawable e = y40.e(context, 2131232283);
                    e.setBounds(0, -cm.M(8.0f), e.getIntrinsicWidth(), e.getIntrinsicHeight() - cm.M(8.0f));
                    spannableString.setSpan(new ImageSpan(e, 0), 0, spannableString.length(), 33);
                } else {
                    Drawable e2 = y40.e(context, 2131232281);
                    Drawable e3 = y40.e(context, 2131232282);
                    int v0 = j6c.v0(null, j6c.Ci, false);
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    e2.setColorFilter(new PorterDuffColorFilter(v0, mode));
                    e3.setColorFilter(new PorterDuffColorFilter(j6c.v0(null, j6c.Bi, false), mode));
                    pq2 pq2Var = new pq2(e2, e3);
                    pq2Var.setBounds(0, 0, pq2Var.getIntrinsicWidth(), pq2Var.getIntrinsicHeight());
                    spannableString.setSpan(new ImageSpan(pq2Var, 0), 0, spannableString.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) spannableString);
                return spannableStringBuilder;
            }
        }
        return str;
    }

    public static boolean q0(TLRPC.Chat chat) {
        if (!dg2.y(3, chat)) {
            if (!dg2.t0(chat) || chat.join_request) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean u0(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            cn[] cnVarArr = (cn[]) spanned.getSpans(0, spanned.length(), cn.class);
            if (cnVarArr != null && cnVarArr.length > 0) {
                return true;
            }
        }
        return false;
    }

    public final void A0(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        ArrayList arrayList;
        if (tL_exportedChatlistInvite == null) {
            return;
        }
        int i = 0;
        while (true) {
            arrayList = this.P;
            if (i < arrayList.size()) {
                if (TextUtils.equals(((TL_chatlists.TL_exportedChatlistInvite) arrayList.get(i)).url, tL_exportedChatlistInvite.url)) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i < 0) {
            arrayList.add(tL_exportedChatlistInvite);
        } else {
            arrayList.set(i, tL_exportedChatlistInvite);
        }
        K0();
    }

    public final void B0(int i, boolean z) {
        ko7 ko7Var;
        if (!this.W && (ko7Var = this.r) != null && ko7Var.c() && ko7Var.e()) {
            this.W = true;
            this.X = new wc4(this, z, i, (byte) 1);
            if (getLayoutContainer() != null) {
                this.X.run();
                this.X = null;
            }
        }
    }

    public final void C0(ArrayList arrayList, ArrayList arrayList2, boolean z) {
        int size;
        int i;
        if (arrayList != null) {
            i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (!arrayList2.contains(arrayList.get(i2))) {
                    i++;
                }
            }
            size = 0;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                if (!arrayList.contains(arrayList2.get(i3))) {
                    size++;
                }
            }
        } else {
            size = arrayList2.size();
            i = 0;
        }
        if (z) {
            if (size > 0 && size > i) {
                B0(size, true);
            } else if (i > 0) {
                B0(i, false);
            }
        } else if (size > 0) {
            B0(size, false);
        }
    }

    public final void E0() {
        pr5 pr5Var = this.V;
        if (pr5Var != null) {
            pr5Var.f(true);
            this.V = null;
        }
        G0(new em4(this, (byte) 0), true);
    }

    public final void G0(Runnable runnable, boolean z) {
        CharSequence[] charSequenceArr = {this.x};
        H0(this.r, this.H, charSequenceArr[0].toString(), getMediaDataController().Y(charSequenceArr, false, true), true ^ this.y, this.I, this.J, this.K, this.L, this.s, false, this.h, true, z, this, new hm4(this, runnable, (byte) 0));
    }

    public final void I0(boolean z) {
        ArrayList arrayList;
        if (z) {
            arrayList = this.J;
        } else {
            arrayList = this.K;
        }
        UsersSelectActivity usersSelectActivity = new UsersSelectActivity(this.H, arrayList, z);
        usersSelectActivity.J = this.r.c();
        usersSelectActivity.n = new t61((byte) 6, this, z);
        presentFragment(usersSelectActivity);
    }

    public final void J0(tm4 tm4Var, CharSequence charSequence, Object obj, boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        ee eeVar = alertDialog$Builder.a;
        if (z) {
            eeVar.V = on6.M0(2131750666, null);
            if (obj instanceof String) {
                eeVar.X = on6.a0(null, null, 2131750667, charSequence);
            } else if (obj instanceof TLRPC.User) {
                eeVar.X = on6.a0(null, null, 2131750665, charSequence);
            } else {
                eeVar.X = on6.a0(null, null, 2131750668, charSequence);
            }
        } else {
            eeVar.V = on6.M0(2131750671, null);
            if (obj instanceof String) {
                eeVar.X = on6.a0(null, null, 2131750672, charSequence);
            } else if (obj instanceof TLRPC.User) {
                eeVar.X = on6.a0(null, null, 2131750670, charSequence);
            } else {
                eeVar.X = on6.a0(null, null, 2131750673, charSequence);
            }
        }
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        alertDialog$Builder.j(on6.M0(2131744379, null), new wh(this, tm4Var, z, (byte) 8));
        showDialog(eeVar);
        TextView textView = (TextView) eeVar.d(-1);
        if (textView != null) {
            m7c.X(textView, j6c.k7, null);
        }
    }

    public final void K0() {
        String str;
        int i;
        String M0;
        int size;
        ArrayList arrayList;
        int size2;
        ArrayList arrayList2;
        int i2;
        ArrayList arrayList3 = this.S;
        arrayList3.clear();
        ArrayList arrayList4 = this.T;
        arrayList3.addAll(arrayList4);
        arrayList4.clear();
        String M02 = on6.M0(2131750692, null);
        if (u0(this.x)) {
            if (this.y) {
                i2 = 2131750694;
            } else {
                i2 = 2131750693;
            }
            str = on6.M0(i2, null);
        } else {
            str = null;
        }
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final bn4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                bn4 bn4Var = this.b;
                switch (b) {
                    case 0:
                        bn4Var.x0();
                        return;
                    case 1:
                        bn4Var.I0(true);
                        return;
                    case 2:
                        bn4Var.e = true;
                        bn4Var.K0();
                        return;
                    case 3:
                        bn4Var.I0(false);
                        return;
                    case 4:
                        bn4Var.f = true;
                        bn4Var.K0();
                        return;
                    default:
                        ko7 ko7Var = bn4Var.r;
                        if (ko7Var != null && ko7Var.c()) {
                            jv4.W0(bn4Var, ko7Var.a, new dm4(bn4Var, (byte) 0));
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bn4Var.getParentActivity());
                        String M03 = on6.M0(2131750749, null);
                        ee eeVar = alertDialog$Builder.a;
                        eeVar.V = M03;
                        eeVar.X = on6.M0(2131750748, null);
                        alertDialog$Builder.g(on6.M0(2131752564, null), null);
                        alertDialog$Builder.j(on6.M0(2131751557, null), new am4(bn4Var, (byte) 2));
                        bn4Var.showDialog(eeVar);
                        TextView textView = (TextView) eeVar.d(-1);
                        if (textView != null) {
                            m7c.X(textView, j6c.k7, null);
                            return;
                        }
                        return;
                }
            }
        };
        ?? naVar = new na(11, false);
        naVar.d = M02;
        naVar.e = str;
        naVar.c = onClickListener;
        arrayList4.add(naVar);
        this.d = arrayList4.size();
        arrayList4.add(new na(2, false));
        arrayList4.add(tm4.d(null));
        String M03 = on6.M0(2131750732, null);
        ?? naVar2 = new na(0, false);
        naVar2.d = M03;
        arrayList4.add(naVar2);
        tm4 b = tm4.b(2131232035, on6.M0(2131750772, null), false);
        b.c = new View.OnClickListener(this) {
            public final bn4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                bn4 bn4Var = this.b;
                switch (b2) {
                    case 0:
                        bn4Var.x0();
                        return;
                    case 1:
                        bn4Var.I0(true);
                        return;
                    case 2:
                        bn4Var.e = true;
                        bn4Var.K0();
                        return;
                    case 3:
                        bn4Var.I0(false);
                        return;
                    case 4:
                        bn4Var.f = true;
                        bn4Var.K0();
                        return;
                    default:
                        ko7 ko7Var = bn4Var.r;
                        if (ko7Var != null && ko7Var.c()) {
                            jv4.W0(bn4Var, ko7Var.a, new dm4(bn4Var, (byte) 0));
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bn4Var.getParentActivity());
                        String M032 = on6.M0(2131750749, null);
                        ee eeVar = alertDialog$Builder.a;
                        eeVar.V = M032;
                        eeVar.X = on6.M0(2131750748, null);
                        alertDialog$Builder.g(on6.M0(2131752564, null), null);
                        alertDialog$Builder.j(on6.M0(2131751557, null), new am4(bn4Var, (byte) 2));
                        bn4Var.showDialog(eeVar);
                        TextView textView = (TextView) eeVar.d(-1);
                        if (textView != null) {
                            m7c.X(textView, j6c.k7, null);
                            return;
                        }
                        return;
                }
            }
        };
        arrayList4.add(b);
        int i3 = this.H;
        int i4 = ep7.z5;
        if ((i3 & 1) != 0) {
            arrayList4.add(tm4.c(1, on6.M0(2131750750, null), "contacts", true));
        }
        if ((this.H & 2) != 0) {
            arrayList4.add(tm4.c(2, on6.M0(2131750677, null), "non_contacts", true));
        }
        if ((this.H & 4) != 0) {
            arrayList4.add(tm4.c(4, on6.M0(2131750733, null), "groups", true));
        }
        if ((this.H & 8) != 0) {
            arrayList4.add(tm4.c(8, on6.M0(2131750759, null), "channels", true));
        }
        if ((this.H & 16) != 0) {
            arrayList4.add(tm4.c(16, on6.M0(2131750760, null), "bots", true));
        }
        int i5 = 5;
        if (!this.J.isEmpty()) {
            if (!this.e && this.J.size() >= 8) {
                size2 = Math.min(5, this.J.size());
            } else {
                size2 = this.J.size();
            }
            int i6 = 0;
            while (true) {
                arrayList2 = this.J;
                if (i6 >= size2) {
                    break;
                }
                int i7 = i5;
                long longValue = ((Long) arrayList2.get(i6)).longValue();
                ?? naVar3 = new na(1, false);
                naVar3.g = true;
                naVar3.h = longValue;
                arrayList4.add(naVar3);
                i6++;
                i5 = i7;
            }
            i = i5;
            if (size2 != arrayList2.size()) {
                tm4 b2 = tm4.b(2131230874, on6.G(this.J.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                b2.c = new View.OnClickListener(this) {
                    public final bn4 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b22 = r2;
                        bn4 bn4Var = this.b;
                        switch (b22) {
                            case 0:
                                bn4Var.x0();
                                return;
                            case 1:
                                bn4Var.I0(true);
                                return;
                            case 2:
                                bn4Var.e = true;
                                bn4Var.K0();
                                return;
                            case 3:
                                bn4Var.I0(false);
                                return;
                            case 4:
                                bn4Var.f = true;
                                bn4Var.K0();
                                return;
                            default:
                                ko7 ko7Var = bn4Var.r;
                                if (ko7Var != null && ko7Var.c()) {
                                    jv4.W0(bn4Var, ko7Var.a, new dm4(bn4Var, (byte) 0));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bn4Var.getParentActivity());
                                String M032 = on6.M0(2131750749, null);
                                ee eeVar = alertDialog$Builder.a;
                                eeVar.V = M032;
                                eeVar.X = on6.M0(2131750748, null);
                                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                alertDialog$Builder.j(on6.M0(2131751557, null), new am4(bn4Var, (byte) 2));
                                bn4Var.showDialog(eeVar);
                                TextView textView = (TextView) eeVar.d(-1);
                                if (textView != null) {
                                    m7c.X(textView, j6c.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                };
                arrayList4.add(b2);
            }
        } else {
            i = 5;
        }
        arrayList4.add(tm4.d(on6.M0(2131750731, null)));
        ko7 ko7Var = this.r;
        if (!ko7Var.c()) {
            String M04 = on6.M0(2131750737, null);
            ?? naVar4 = new na(0, false);
            naVar4.d = M04;
            arrayList4.add(naVar4);
            tm4 b3 = tm4.b(2131232035, on6.M0(2131750674, null), false);
            b3.c = new View.OnClickListener(this) {
                public final bn4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b22 = r2;
                    bn4 bn4Var = this.b;
                    switch (b22) {
                        case 0:
                            bn4Var.x0();
                            return;
                        case 1:
                            bn4Var.I0(true);
                            return;
                        case 2:
                            bn4Var.e = true;
                            bn4Var.K0();
                            return;
                        case 3:
                            bn4Var.I0(false);
                            return;
                        case 4:
                            bn4Var.f = true;
                            bn4Var.K0();
                            return;
                        default:
                            ko7 ko7Var2 = bn4Var.r;
                            if (ko7Var2 != null && ko7Var2.c()) {
                                jv4.W0(bn4Var, ko7Var2.a, new dm4(bn4Var, (byte) 0));
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bn4Var.getParentActivity());
                            String M032 = on6.M0(2131750749, null);
                            ee eeVar = alertDialog$Builder.a;
                            eeVar.V = M032;
                            eeVar.X = on6.M0(2131750748, null);
                            alertDialog$Builder.g(on6.M0(2131752564, null), null);
                            alertDialog$Builder.j(on6.M0(2131751557, null), new am4(bn4Var, (byte) 2));
                            bn4Var.showDialog(eeVar);
                            TextView textView = (TextView) eeVar.d(-1);
                            if (textView != null) {
                                m7c.X(textView, j6c.k7, null);
                                return;
                            }
                            return;
                    }
                }
            };
            arrayList4.add(b3);
            int i8 = this.H;
            int i9 = ep7.z5;
            if ((i8 & 32) != 0) {
                arrayList4.add(tm4.c(32, on6.M0(2131750695, null), "muted", false));
            }
            if ((this.H & 64) != 0) {
                arrayList4.add(tm4.c(64, on6.M0(2131750676, null), "read", false));
            }
            if ((this.H & 128) != 0) {
                arrayList4.add(tm4.c(128, on6.M0(2131750763, null), "archived", false));
            }
            if (!this.K.isEmpty()) {
                if (!this.f && this.K.size() >= 8) {
                    size = Math.min(i, this.K.size());
                } else {
                    size = this.K.size();
                }
                int i10 = 0;
                while (true) {
                    arrayList = this.K;
                    if (i10 >= size) {
                        break;
                    }
                    long longValue2 = ((Long) arrayList.get(i10)).longValue();
                    ?? naVar5 = new na(1, false);
                    naVar5.g = false;
                    naVar5.h = longValue2;
                    arrayList4.add(naVar5);
                    i10++;
                }
                if (size != arrayList.size()) {
                    tm4 b4 = tm4.b(2131230874, on6.G(this.K.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                    b4.c = new View.OnClickListener(this) {
                        public final bn4 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b22 = r2;
                            bn4 bn4Var = this.b;
                            switch (b22) {
                                case 0:
                                    bn4Var.x0();
                                    return;
                                case 1:
                                    bn4Var.I0(true);
                                    return;
                                case 2:
                                    bn4Var.e = true;
                                    bn4Var.K0();
                                    return;
                                case 3:
                                    bn4Var.I0(false);
                                    return;
                                case 4:
                                    bn4Var.f = true;
                                    bn4Var.K0();
                                    return;
                                default:
                                    ko7 ko7Var2 = bn4Var.r;
                                    if (ko7Var2 != null && ko7Var2.c()) {
                                        jv4.W0(bn4Var, ko7Var2.a, new dm4(bn4Var, (byte) 0));
                                        return;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bn4Var.getParentActivity());
                                    String M032 = on6.M0(2131750749, null);
                                    ee eeVar = alertDialog$Builder.a;
                                    eeVar.V = M032;
                                    eeVar.X = on6.M0(2131750748, null);
                                    alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                    alertDialog$Builder.j(on6.M0(2131751557, null), new am4(bn4Var, (byte) 2));
                                    bn4Var.showDialog(eeVar);
                                    TextView textView = (TextView) eeVar.d(-1);
                                    if (textView != null) {
                                        m7c.X(textView, j6c.k7, null);
                                        return;
                                    }
                                    return;
                            }
                        }
                    };
                    arrayList4.add(b4);
                }
            }
            arrayList4.add(tm4.d(on6.M0(2131750736, null)));
        }
        if (getMessagesController().r4 || !getUserConfig().p()) {
            arrayList4.add(new na(9, false));
            arrayList4.add(new na(10, false));
            arrayList4.add(tm4.d(on6.M0(2131750575, null)));
        }
        ArrayList arrayList5 = this.P;
        if (arrayList5.isEmpty()) {
            String M05 = on6.M0(2131750662, null);
            ?? naVar6 = new na(0, false);
            naVar6.d = M05;
            naVar6.f = true;
            arrayList4.add(naVar6);
            arrayList4.add(tm4.b(2131232044, on6.M0(2131750661, null), false));
            arrayList4.add(tm4.d(on6.M0(2131750702, null)));
        } else {
            String M06 = on6.M0(2131750704, null);
            ?? naVar7 = new na(0, false);
            naVar7.d = M06;
            naVar7.f = true;
            arrayList4.add(naVar7);
            arrayList4.add(new na(8, false));
            for (int i11 = 0; i11 < arrayList5.size(); i11++) {
                ?? naVar8 = new na(7, false);
                naVar8.m = (TL_chatlists.TL_exportedChatlistInvite) arrayList5.get(i11);
                arrayList4.add(naVar8);
            }
            if (ko7Var.c()) {
                M0 = on6.M0(2131750702, null);
            } else {
                M0 = on6.M0(2131750703, null);
            }
            arrayList4.add(tm4.d(M0));
        }
        if (!this.s) {
            tm4 b5 = tm4.b(0, on6.M0(2131750749, null), true);
            b5.c = new View.OnClickListener(this) {
                public final bn4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b22 = r2;
                    bn4 bn4Var = this.b;
                    switch (b22) {
                        case 0:
                            bn4Var.x0();
                            return;
                        case 1:
                            bn4Var.I0(true);
                            return;
                        case 2:
                            bn4Var.e = true;
                            bn4Var.K0();
                            return;
                        case 3:
                            bn4Var.I0(false);
                            return;
                        case 4:
                            bn4Var.f = true;
                            bn4Var.K0();
                            return;
                        default:
                            ko7 ko7Var2 = bn4Var.r;
                            if (ko7Var2 != null && ko7Var2.c()) {
                                jv4.W0(bn4Var, ko7Var2.a, new dm4(bn4Var, (byte) 0));
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bn4Var.getParentActivity());
                            String M032 = on6.M0(2131750749, null);
                            ee eeVar = alertDialog$Builder.a;
                            eeVar.V = M032;
                            eeVar.X = on6.M0(2131750748, null);
                            alertDialog$Builder.g(on6.M0(2131752564, null), null);
                            alertDialog$Builder.j(on6.M0(2131751557, null), new am4(bn4Var, (byte) 2));
                            bn4Var.showDialog(eeVar);
                            TextView textView = (TextView) eeVar.d(-1);
                            if (textView != null) {
                                m7c.X(textView, j6c.k7, null);
                                return;
                            }
                            return;
                    }
                }
            };
            arrayList4.add(b5);
            arrayList4.add(tm4.d(null));
        }
        ym4 ym4Var = this.b;
        if (ym4Var != null) {
            ym4Var.E(arrayList3, arrayList4);
        }
    }

    public final void L0() {
        int attachedScrapChildCount;
        View R;
        try {
            if (this.a != null) {
                int v0 = j6c.v0(null, j6c.s6, false);
                int v02 = j6c.v0(null, j6c.Rl, false);
                if (v0 != this.Z || v02 != this.a0) {
                    this.Z = v0;
                    this.a0 = v02;
                    for (int i = 0; i < 4; i++) {
                        if (i == 0) {
                            attachedScrapChildCount = this.a.getChildCount();
                        } else {
                            ev evVar = this.a;
                            if (i == 1) {
                                attachedScrapChildCount = evVar.getHiddenChildCount();
                            } else if (i == 2) {
                                attachedScrapChildCount = evVar.getCachedChildCount();
                            } else {
                                attachedScrapChildCount = evVar.getAttachedScrapChildCount();
                            }
                        }
                        for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                            if (i == 0) {
                                R = this.a.getChildAt(i2);
                            } else {
                                ev evVar2 = this.a;
                                if (i == 1) {
                                    R = evVar2.Z(i2);
                                } else if (i == 2) {
                                    R = evVar2.S(i2);
                                } else {
                                    R = evVar2.R(i2);
                                }
                            }
                            if (R instanceof wtc) {
                                wtc wtcVar = (wtc) R;
                                wtcVar.e0 = true;
                                wtcVar.U = v0;
                                wtcVar.V = v02;
                                if (i != 0) {
                                    ((wtc) R).i(0);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.O7));
        hashSet.add(Integer.valueOf(j6c.N7));
        hashSet.add(Integer.valueOf(j6c.M7));
        hashSet.add(Integer.valueOf(j6c.L7));
        hashSet.add(Integer.valueOf(j6c.K7));
        hashSet.add(Integer.valueOf(j6c.J7));
        hashSet.add(Integer.valueOf(j6c.I7));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.s6));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.g6));
        hashSet.add(Integer.valueOf(j6c.di));
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.F6));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
    }

    @Override
    public final boolean canBeginSlide() {
        return r0(true);
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        boolean z = this.s;
        z2b z2bVar = this.simpleActionBar;
        ko7 ko7Var = this.r;
        if (z) {
            z2bVar.setTitle(on6.M0(2131750687, null));
        } else {
            Paint.FontMetricsInt titleFontMetricsInt = z2bVar.getTitleFontMetricsInt();
            this.simpleActionBar.setTitle(ug7.H5(m14.m(ko7Var.b, titleFontMetricsInt, false, null, 0), ko7Var.c, titleFontMetricsInt, false));
            z2b z2bVar2 = this.simpleActionBar;
            if (z2bVar2 != null) {
                int i3 = 26;
                if (z2bVar2.getTitleTextView() != null) {
                    t3b titleTextView = this.simpleActionBar.getTitleTextView();
                    if (this.y) {
                        i = 0;
                    } else {
                        i = 26;
                    }
                    titleTextView.setEmojiCacheType(i);
                }
                if (this.simpleActionBar.getTitleTextView2() != null) {
                    t3b titleTextView2 = this.simpleActionBar.getTitleTextView2();
                    if (this.y) {
                        i3 = 0;
                    }
                    titleTextView2.setEmojiCacheType(i3);
                }
            }
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new xj2(this, (byte) 17));
        z2b z2bVar3 = this.simpleActionBar;
        if (this.s) {
            i2 = 2131751712;
        } else {
            i2 = 2131745550;
        }
        this.c = z2bVar3.B(1, on6.M0(i2, null), null, null);
        bb1 bb1Var = new bb1((byte) 2, context, this);
        this.fragmentView = bb1Var;
        ev evVar = new ev((byte) 17, context, this);
        this.a = evVar;
        evVar.y1();
        this.a.setLayoutManager(new ug6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        bb1Var.addView(this.a, zdf.c(-1.0f, -1));
        ev evVar2 = this.a;
        ym4 ym4Var = new ym4(this, context);
        this.b = ym4Var;
        evVar2.setAdapter(ym4Var);
        this.a.setOnItemClickListener(new t(this, (byte) 27));
        this.a.setOnItemLongClickListener(new am4(this, (byte) 1));
        pg3 pg3Var = new pg3();
        pg3Var.m = false;
        pg3Var.C = false;
        pg3Var.o(i83.h);
        pg3Var.n(350L);
        this.a.setItemAnimator(pg3Var);
        this.a.setOnScrollListener(new gs2(this, (byte) 11));
        s0(false);
        if (!this.R && ko7Var != null && ko7Var.c()) {
            this.R = true;
            TL_chatlists.TL_chatlists_getExportedInvites tL_chatlists_getExportedInvites = new TL_chatlists.TL_chatlists_getExportedInvites();
            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
            tL_chatlists_getExportedInvites.chatlist = tL_inputChatlistDialogFilter;
            tL_inputChatlistDialogFilter.filter_id = ko7Var.a;
            this.Q = getConnectionsManager().sendRequest(tL_chatlists_getExportedInvites, new fm4(this, (byte) 0));
        }
        return this.fragmentView;
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        id2 id2Var = new id2(this, (byte) 4);
        arrayList.add(new o7c(this.a, 16, new Class[]{qq5.class, b3c.class, wtc.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
        arrayList.add(new o7c(this.a, 262144, new Class[]{b3c.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, j6c.j7));
        arrayList.add(new o7c(this.a, 262144, new Class[]{b3c.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, j6c.k6));
        arrayList.add(new o7c(this.a, 262144, new Class[]{b3c.class}, new String[]{"ImageView"}, (Drawable[]) null, (n7c) null, j6c.H6));
        arrayList.add(new o7c(this.a, 0, new Class[]{wtc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, id2Var, j6c.h6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        zy3 zy3Var;
        wm4 wm4Var = this.O;
        if (wm4Var != null && (zy3Var = wm4Var.b) != null && zy3Var.e) {
            if (z) {
                zy3Var.m(true);
                return false;
            }
            return false;
        }
        return r0(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        K0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.Q != 0) {
            getConnectionsManager().cancelRequest(this.Q, true);
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        wm4 wm4Var;
        View view = this.fragmentView;
        if (view != null && (wm4Var = this.O) != null && wm4Var.b.e) {
            view.requestLayout();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        K0();
        wc4 wc4Var = this.X;
        if (wc4Var != null) {
            wc4Var.run();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        zy3 zy3Var;
        int themedColor;
        try {
            super.onThemeColorsChanged();
            L0();
            try {
                wm4 wm4Var = this.O;
                if (wm4Var != null && (zy3Var = wm4Var.b) != null && zy3Var.getEditText() != null && (themedColor = getThemedColor(j6c.xi)) != this.Y) {
                    this.Y = themedColor;
                    this.O.b.getEditText().setEmojiColor(Integer.valueOf(themedColor));
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
    }

    public final boolean r0(boolean z) {
        if (this.c.x.f) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                boolean z2 = this.s;
                ee eeVar = alertDialog$Builder.a;
                if (z2) {
                    eeVar.V = on6.M0(2131750742, null);
                    eeVar.X = on6.M0(2131750744, null);
                    alertDialog$Builder.j(on6.M0(2131750743, null), new am4(this, (byte) 0));
                } else {
                    eeVar.V = on6.M0(2131750741, null);
                    eeVar.X = on6.M0(2131750745, null);
                    alertDialog$Builder.j(on6.M0(2131754201, null), new am4(this, (byte) 3));
                }
                alertDialog$Builder.g(on6.M0(2131747186, null), new am4(this, (byte) 4));
                showDialog(eeVar);
            }
            return false;
        }
        return true;
    }

    public final void s0(boolean z) {
        boolean z2;
        boolean z3 = true;
        if (!TextUtils.isEmpty(this.x) && this.x.length() <= 12) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if ((this.H & ep7.A5) == 0 && this.J.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2 && !this.s) {
                this.h = false;
                ko7 ko7Var = this.r;
                if (ko7Var.h.size() != this.J.size()) {
                    this.h = true;
                }
                if (ko7Var.i.size() != this.K.size()) {
                    this.h = true;
                }
                if (ko7Var.m != this.I) {
                    this.h = true;
                }
                if (!this.h) {
                    Collections.sort(ko7Var.h);
                    Collections.sort(this.J);
                    if (!ko7Var.h.equals(this.J)) {
                        this.h = true;
                    }
                    Collections.sort(ko7Var.i);
                    Collections.sort(this.K);
                    if (!ko7Var.i.equals(this.K)) {
                        this.h = true;
                    }
                }
                if (ko7Var.n == (!this.y) && TextUtils.equals(ko7Var.b, this.x) && ko7Var.g == this.H) {
                    z3 = this.h;
                }
                z2 = z3;
            }
        }
        this.c.a(z2, z);
    }

    public final void t0() {
        String M0;
        if (this.s) {
            if (TextUtils.isEmpty(this.x) || !this.n) {
                int i = this.H;
                int i2 = ep7.A5;
                int i3 = i & i2;
                String str = "";
                if ((i3 & i2) == i2) {
                    if ((i & 64) != 0) {
                        M0 = on6.M0(2131750689, null);
                    } else {
                        if ((i & 32) != 0) {
                            M0 = on6.M0(2131750690, null);
                        }
                        M0 = "";
                    }
                } else if ((i3 & 1) != 0) {
                    if ((i3 & (-2)) == 0) {
                        M0 = on6.M0(2131750750, null);
                    }
                    M0 = "";
                } else if ((i3 & 2) != 0) {
                    if ((i3 & (-3)) == 0) {
                        M0 = on6.M0(2131750677, null);
                    }
                    M0 = "";
                } else if ((i3 & 4) != 0) {
                    if ((i3 & (-5)) == 0) {
                        M0 = on6.M0(2131750733, null);
                    }
                    M0 = "";
                } else if ((i3 & 16) != 0) {
                    if ((i3 & (-17)) == 0) {
                        M0 = on6.M0(2131750760, null);
                    }
                    M0 = "";
                } else {
                    if ((i3 & 8) != 0 && (i3 & (-9)) == 0) {
                        M0 = on6.M0(2131750759, null);
                    }
                    M0 = "";
                }
                if (M0.length() <= 12) {
                    str = M0;
                }
                this.x = str;
                rm4 rm4Var = this.M;
                if (rm4Var != null) {
                    rm4Var.e(cn.cloneSpans(str, -1, rm4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                }
                co9 N = this.a.N(this.d);
                if (N != null) {
                    this.b.y(N);
                }
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        zv2 zv2Var;
        ep7 messagesController = getMessagesController();
        ko7 ko7Var = this.r;
        messagesController.z5(ko7Var);
        ArrayList<TLRPC.InputPeer> arrayList = new ArrayList<>();
        for (int i = 0; i < ko7Var.h.size(); i++) {
            long longValue = ((Long) ko7Var.h.get(i)).longValue();
            if (longValue < 0 && q0(getMessagesController().M0(Long.valueOf(-longValue)))) {
                arrayList.add(getMessagesController().j1(longValue));
            }
        }
        if (getUserConfig().p()) {
            zv2Var = getMessagesController().q4.m1;
        } else {
            zv2Var = getMessagesController().q4.l1;
        }
        if (arrayList.size() > zv2Var.f()) {
            showDialog(new ig6(4, this.currentAccount, null, getParentActivity(), this));
        } else if (!arrayList.isEmpty()) {
            TL_chatlists.TL_chatlists_exportChatlistInvite tL_chatlists_exportChatlistInvite = new TL_chatlists.TL_chatlists_exportChatlistInvite();
            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
            tL_chatlists_exportChatlistInvite.chatlist = tL_inputChatlistDialogFilter;
            tL_inputChatlistDialogFilter.filter_id = ko7Var.a;
            tL_chatlists_exportChatlistInvite.peers = arrayList;
            tL_chatlists_exportChatlistInvite.title = "";
            getConnectionsManager().sendRequest(tL_chatlists_exportChatlistInvite, new fm4(this, (byte) 1));
        } else {
            zl4 zl4Var = new zl4(ko7Var, null);
            zl4Var.y = new dm4(this, (byte) 3);
            zl4Var.x = new dm4(this, (byte) 4);
            presentFragment(zl4Var);
        }
    }

    public final void w0() {
        if (this.w) {
            this.w = false;
            Paint.FontMetricsInt titleFontMetricsInt = this.simpleActionBar.getTitleFontMetricsInt();
            ko7 ko7Var = this.r;
            Spannable H5 = ug7.H5(m14.m(ko7Var.b, titleFontMetricsInt, false, null, 0), ko7Var.c, titleFontMetricsInt, false);
            z2b z2bVar = this.simpleActionBar;
            z2bVar.getClass();
            i83 i83Var = i83.h;
            if (!z2bVar.M()) {
                z2bVar.setTitle(H5);
                return;
            } else {
                z2bVar.c.f(H5, true, 220L, i83Var);
                return;
            }
        }
        finishFragment();
    }

    public final void x0() {
        int i;
        int i2;
        this.y = !this.y;
        sm4 sm4Var = this.N;
        if (sm4Var != null) {
            nj njVar = sm4Var.r;
            String str = null;
            if (u0(this.x)) {
                if (this.y) {
                    i2 = 2131750694;
                } else {
                    i2 = 2131750693;
                }
                str = on6.M0(i2, null);
            }
            njVar.setText(str);
        }
        rm.r(this.currentAccount, this.y);
        s0(true);
        z2b z2bVar = this.simpleActionBar;
        if (z2bVar != null) {
            int i3 = 26;
            if (z2bVar.getTitleTextView() != null) {
                t3b titleTextView = this.simpleActionBar.getTitleTextView();
                if (this.y) {
                    i = 0;
                } else {
                    i = 26;
                }
                titleTextView.setEmojiCacheType(i);
            }
            if (this.simpleActionBar.getTitleTextView2() != null) {
                t3b titleTextView2 = this.simpleActionBar.getTitleTextView2();
                if (this.y) {
                    i3 = 0;
                }
                titleTextView2.setEmojiCacheType(i3);
            }
        }
    }

    public final void y0(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        ArrayList arrayList;
        if (tL_exportedChatlistInvite != null) {
            int i = 0;
            while (true) {
                arrayList = this.P;
                if (i < arrayList.size()) {
                    if (TextUtils.equals(((TL_chatlists.TL_exportedChatlistInvite) arrayList.get(i)).url, tL_exportedChatlistInvite.url)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                arrayList.remove(i);
                if (arrayList.isEmpty()) {
                    ko7 ko7Var = this.r;
                    int i2 = ko7Var.g;
                    int i3 = ep7.z5;
                    ko7Var.g = i2 & (-513);
                }
                K0();
            }
        }
    }
}
