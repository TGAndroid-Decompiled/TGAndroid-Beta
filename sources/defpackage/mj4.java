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
public final class mj4 extends e {
    public int E;
    public int F;
    public ArrayList G;
    public ArrayList H;
    public final LongSparseIntArray I;
    public bj4 J;
    public cj4 K;
    public hj4 L;
    public final ArrayList M;
    public int N;
    public boolean O;
    public final ArrayList P;
    public final ArrayList Q;
    public float R;
    public um5 S;
    public boolean T;
    public r94 U;
    public int V;
    public int W;
    public int X;
    public cv a;
    public jj4 b;
    public eva c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean h;
    public boolean n;
    public final qi7 r;
    public boolean s;
    public boolean w;
    public CharSequence x;
    public boolean y;

    public mj4(qi7 qi7Var, ArrayList arrayList) {
        super(null);
        qi7 qi7Var2;
        this.d = -1;
        this.y = true;
        this.M = new ArrayList();
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.R = -5.0f;
        this.r = qi7Var;
        if (qi7Var == null) {
            qi7 qi7Var3 = new qi7();
            this.r = qi7Var3;
            qi7Var3.a = 2;
            while (true) {
                Object obj = getMessagesController().L0.get(this.r.a);
                qi7Var2 = this.r;
                if (obj == null) {
                    break;
                }
                qi7Var2.a++;
            }
            qi7Var2.b = "";
            qi7Var2.m = (int) (Math.random() * 8.0d);
            this.s = true;
        }
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(bm.M(17.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r.b);
        this.x = spannableStringBuilder;
        CharSequence m = qy3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.x = m;
        this.x = ab7.E5(m, this.r.c, textPaint.getFontMetricsInt(), false);
        boolean z = !this.r.n;
        this.y = z;
        qm.r(this.currentAccount, z);
        qi7 qi7Var4 = this.r;
        this.E = qi7Var4.g;
        this.F = qi7Var4.m;
        ArrayList arrayList2 = new ArrayList(this.r.h);
        this.G = arrayList2;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        this.H = new ArrayList(this.r.i);
        this.I = this.r.j.clone();
    }

    public static void A0(final qi7 qi7Var, final int i, final String str, final ArrayList arrayList, final boolean z, final int i2, final ArrayList arrayList2, final ArrayList arrayList3, LongSparseIntArray longSparseIntArray, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final boolean z6, final e eVar, final Runnable runnable) {
        ArrayList<TLRPC.InputPeer> arrayList4;
        ArrayList arrayList5;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        de deVar = null;
        int i3 = 3;
        int i4 = 0;
        if (z6) {
            de deVar2 = new de(3, null, eVar.getParentActivity());
            deVar2.j0 = false;
            deVar2.show();
            deVar = deVar2;
        }
        TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
        tL_messages_updateDialogFilter.id = qi7Var.a;
        tL_messages_updateDialogFilter.flags |= 1;
        TLRPC.TL_dialogFilter tL_dialogFilter = new TLRPC.TL_dialogFilter();
        tL_messages_updateDialogFilter.filter = tL_dialogFilter;
        int i5 = lj7.w5;
        tL_dialogFilter.contacts = (i & 1) != 0;
        tL_dialogFilter.non_contacts = (i & 2) != 0;
        tL_dialogFilter.groups = (i & 4) != 0;
        tL_dialogFilter.broadcasts = (i & 8) != 0;
        tL_dialogFilter.bots = (i & 16) != 0;
        tL_dialogFilter.exclude_muted = (i & 32) != 0;
        tL_dialogFilter.exclude_read = (i & 64) != 0;
        tL_dialogFilter.exclude_archived = (i & 128) != 0;
        tL_dialogFilter.id = qi7Var.a;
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
        lj7 messagesController = eVar.getMessagesController();
        ArrayList arrayList6 = new ArrayList();
        if (longSparseIntArray.size() != 0) {
            int size = longSparseIntArray.size();
            for (int i7 = 0; i7 < size; i7++) {
                long keyAt = longSparseIntArray.keyAt(i7);
                if (!si3.B(keyAt)) {
                    arrayList6.add(Long.valueOf(keyAt));
                }
            }
            Collections.sort(arrayList6, new li4(longSparseIntArray, (byte) 0));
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
                de deVar3 = deVar;
                int i9 = size2;
                long longValue = l.longValue();
                if ((i8 != 0 || longSparseIntArray.indexOfKey(longValue) < 0) && !si3.B(longValue)) {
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
                            if (bf2.T(M0)) {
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
                deVar = deVar3;
                size2 = i9;
                arrayList5 = arrayList7;
            }
            i8++;
            i3 = 3;
            i4 = 0;
        }
        final de deVar4 = deVar;
        eVar.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                final boolean z7 = z6;
                final de deVar5 = deVar4;
                final qi7 qi7Var2 = qi7Var;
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
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z13 = z7;
                        Runnable runnable3 = runnable2;
                        if (z13) {
                            de deVar6 = deVar5;
                            if (deVar6 != null) {
                                try {
                                    deVar6.dismiss();
                                } catch (Exception e) {
                                    bg4.g(e, true);
                                }
                            }
                            mj4.w0(qi7Var2, i10, str2, arrayList8, z8, i11, arrayList9, arrayList10, z9, z10, z11, z12, eVar2, runnable3);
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
        w0(qi7Var, i, str, arrayList, z, i2, arrayList2, arrayList3, z2, z3, z4, z5, eVar, null);
    }

    public static CharSequence F0(int i, String str, boolean z) {
        Context context;
        if (i >= 0) {
            SharedPreferences e1 = lj7.e1();
            if (!e1.getBoolean("n_" + i, false) && (context = a.b) != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.append((CharSequence) "  ");
                SpannableString spannableString = new SpannableString("NEW");
                if (z) {
                    Drawable e = o40.e(context, 2131232279);
                    e.setBounds(0, -bm.M(8.0f), e.getIntrinsicWidth(), e.getIntrinsicHeight() - bm.M(8.0f));
                    spannableString.setSpan(new ImageSpan(e, 0), 0, spannableString.length(), 33);
                } else {
                    Drawable e2 = o40.e(context, 2131232277);
                    Drawable e3 = o40.e(context, 2131232278);
                    int v0 = cyb.v0(null, cyb.Ci, false);
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    e2.setColorFilter(new PorterDuffColorFilter(v0, mode));
                    e3.setColorFilter(new PorterDuffColorFilter(cyb.v0(null, cyb.Bi, false), mode));
                    lp2 lp2Var = new lp2(e2, e3);
                    lp2Var.setBounds(0, 0, lp2Var.getIntrinsicWidth(), lp2Var.getIntrinsicHeight());
                    spannableString.setSpan(new ImageSpan(lp2Var, 0), 0, spannableString.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) spannableString);
                return spannableStringBuilder;
            }
        }
        return str;
    }

    public static yxb c0(mj4 mj4Var) {
        return mj4Var.resourceProvider;
    }

    public static boolean k0(TLRPC.Chat chat) {
        if (!bf2.y(3, chat)) {
            if (!bf2.t0(chat) || chat.join_request) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean o0(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            bn[] bnVarArr = (bn[]) spanned.getSpans(0, spanned.length(), bn.class);
            if (bnVarArr != null && bnVarArr.length > 0) {
                return true;
            }
        }
        return false;
    }

    public static void w0(qi7 qi7Var, int i, String str, ArrayList arrayList, boolean z, int i2, ArrayList arrayList2, ArrayList arrayList3, boolean z2, boolean z3, boolean z4, boolean z5, e eVar, Runnable runnable) {
        if (qi7Var.g != i || z4) {
            qi7Var.e = -1;
            if (z5) {
                qi7Var.d = -1;
            }
        }
        qi7Var.g = i;
        qi7Var.b = str;
        qi7Var.c = arrayList;
        qi7Var.m = i2;
        qi7Var.i = arrayList3;
        qi7Var.h = arrayList2;
        qi7Var.n = z;
        if (z2) {
            lj7 messagesController = eVar.getMessagesController();
            HashSet hashSet = messagesController.q4;
            ArrayList arrayList4 = messagesController.I0;
            if (z3) {
                int size = arrayList4.size();
                int i3 = 254;
                for (int i4 = 0; i4 < size; i4++) {
                    i3 = Math.min(i3, ((qi7) messagesController.I0.get(i4)).f);
                }
                qi7Var.f = i3 - 1;
                boolean d = ((qi7) messagesController.I0.get(0)).d();
                ArrayList arrayList5 = messagesController.I0;
                if (d) {
                    arrayList5.add(1, qi7Var);
                } else {
                    arrayList5.add(0, qi7Var);
                }
            } else {
                int size2 = arrayList4.size();
                int i5 = 0;
                for (int i6 = 0; i6 < size2; i6++) {
                    i5 = Math.max(i5, ((qi7) messagesController.I0.get(i6)).f);
                }
                qi7Var.f = i5 + 1;
                messagesController.I0.add(qi7Var);
            }
            messagesController.L0.put(qi7Var.a, qi7Var);
            int i7 = qi7Var.a;
            if (i7 != 0 && hashSet.remove(Integer.valueOf(i7))) {
                messagesController.L4();
            }
            if (hashSet.contains(0)) {
                messagesController.i5(null);
            }
            if (messagesController.I0.size() == 1 && goa.m(messagesController.currentAccount) != 5) {
                goa.n1 = 5;
                a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", goa.n1).apply();
            }
            messagesController.q3();
        } else {
            eVar.getMessagesController().G3(qi7Var);
        }
        zl7 messagesStorage = eVar.getMessagesStorage();
        messagesStorage.a.b(new hy6(messagesStorage, qi7Var, z3, (byte) 5));
        if (z3) {
            TLRPC.TL_messages_updateDialogFiltersOrder tL_messages_updateDialogFiltersOrder = new TLRPC.TL_messages_updateDialogFiltersOrder();
            ArrayList T0 = eVar.getMessagesController().T0();
            int size3 = T0.size();
            for (int i8 = 0; i8 < size3; i8 = io4.g(((qi7) T0.get(i8)).a, i8, 1, tL_messages_updateDialogFiltersOrder.order)) {
            }
            eVar.getConnectionsManager().sendRequest(tL_messages_updateDialogFiltersOrder, null);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public static void y0(TLRPC.TL_error tL_error, e eVar, m41 m41Var) {
        if (tL_error != null && !TextUtils.isEmpty(tL_error.text)) {
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                new bb6(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("PEERS_LIST_EMPTY".equals(tL_error.text)) {
                j4c.x(null, 2131750607, m41Var, null);
            } else if ("USER_CHANNELS_TOO_MUCH".equals(tL_error.text)) {
                j4c.x(null, 2131750606, m41Var, null);
            } else if ("CHANNELS_TOO_MUCH".equals(tL_error.text)) {
                new bb6(5, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                new bb6(12, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                new bb6(13, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("INVITE_SLUG_EXPIRED".equals(tL_error.text)) {
                j4c.x(null, 2131747855, m41Var, null);
            } else if ("FILTER_INCLUDE_TOO_MUCH".equals(tL_error.text)) {
                new bb6(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("DIALOG_FILTERS_TOO_MUCH".equals(tL_error.text)) {
                new bb6(3, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else {
                j4c.x(null, 2131743437, m41Var, null);
            }
        }
    }

    public final void B0(boolean z) {
        ArrayList arrayList;
        if (z) {
            arrayList = this.G;
        } else {
            arrayList = this.H;
        }
        UsersSelectActivity usersSelectActivity = new UsersSelectActivity(this.E, arrayList, z);
        usersSelectActivity.G = this.r.c();
        usersSelectActivity.n = new c61((byte) 6, this, z);
        presentFragment(usersSelectActivity);
    }

    public final void C0(dj4 dj4Var, CharSequence charSequence, Object obj, boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        de deVar = alertDialog$Builder.a;
        if (z) {
            deVar.S = hi6.M0(2131750666, null);
            if (obj instanceof String) {
                deVar.U = hi6.a0(null, null, 2131750667, charSequence);
            } else if (obj instanceof TLRPC.User) {
                deVar.U = hi6.a0(null, null, 2131750665, charSequence);
            } else {
                deVar.U = hi6.a0(null, null, 2131750668, charSequence);
            }
        } else {
            deVar.S = hi6.M0(2131750671, null);
            if (obj instanceof String) {
                deVar.U = hi6.a0(null, null, 2131750672, charSequence);
            } else if (obj instanceof TLRPC.User) {
                deVar.U = hi6.a0(null, null, 2131750670, charSequence);
            } else {
                deVar.U = hi6.a0(null, null, 2131750673, charSequence);
            }
        }
        alertDialog$Builder.g(hi6.M0(2131752564, null), null);
        alertDialog$Builder.j(hi6.M0(2131744415, null), new vh(this, dj4Var, z, (byte) 8));
        showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            ezb.X(textView, cyb.k7, null);
        }
    }

    public final void D0() {
        String str;
        int i;
        String M0;
        int size;
        ArrayList arrayList;
        int size2;
        ArrayList arrayList2;
        int i2;
        ArrayList arrayList3 = this.P;
        arrayList3.clear();
        ArrayList arrayList4 = this.Q;
        arrayList3.addAll(arrayList4);
        arrayList4.clear();
        String M02 = hi6.M0(2131750692, null);
        if (o0(this.x)) {
            if (this.y) {
                i2 = 2131750694;
            } else {
                i2 = 2131750693;
            }
            str = hi6.M0(i2, null);
        } else {
            str = null;
        }
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final mj4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                mj4 mj4Var = this.b;
                switch (b) {
                    case 0:
                        mj4Var.r0();
                        return;
                    case 1:
                        mj4Var.B0(true);
                        return;
                    case 2:
                        mj4Var.e = true;
                        mj4Var.D0();
                        return;
                    case 3:
                        mj4Var.B0(false);
                        return;
                    case 4:
                        mj4Var.f = true;
                        mj4Var.D0();
                        return;
                    default:
                        qi7 qi7Var = mj4Var.r;
                        if (qi7Var != null && qi7Var.c()) {
                            mr4.W0(mj4Var, qi7Var.a, new ni4(mj4Var, (byte) 0));
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mj4Var.getParentActivity());
                        String M03 = hi6.M0(2131750749, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M03;
                        deVar.U = hi6.M0(2131750748, null);
                        alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                        alertDialog$Builder.j(hi6.M0(2131751557, null), new ki4(mj4Var, (byte) 2));
                        mj4Var.showDialog(deVar);
                        TextView textView = (TextView) deVar.d(-1);
                        if (textView != null) {
                            ezb.X(textView, cyb.k7, null);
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
        arrayList4.add(dj4.d(null));
        String M03 = hi6.M0(2131750732, null);
        ?? naVar2 = new na(0, false);
        naVar2.d = M03;
        arrayList4.add(naVar2);
        dj4 b = dj4.b(2131232031, hi6.M0(2131750772, null), false);
        b.c = new View.OnClickListener(this) {
            public final mj4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                mj4 mj4Var = this.b;
                switch (b2) {
                    case 0:
                        mj4Var.r0();
                        return;
                    case 1:
                        mj4Var.B0(true);
                        return;
                    case 2:
                        mj4Var.e = true;
                        mj4Var.D0();
                        return;
                    case 3:
                        mj4Var.B0(false);
                        return;
                    case 4:
                        mj4Var.f = true;
                        mj4Var.D0();
                        return;
                    default:
                        qi7 qi7Var = mj4Var.r;
                        if (qi7Var != null && qi7Var.c()) {
                            mr4.W0(mj4Var, qi7Var.a, new ni4(mj4Var, (byte) 0));
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mj4Var.getParentActivity());
                        String M032 = hi6.M0(2131750749, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M032;
                        deVar.U = hi6.M0(2131750748, null);
                        alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                        alertDialog$Builder.j(hi6.M0(2131751557, null), new ki4(mj4Var, (byte) 2));
                        mj4Var.showDialog(deVar);
                        TextView textView = (TextView) deVar.d(-1);
                        if (textView != null) {
                            ezb.X(textView, cyb.k7, null);
                            return;
                        }
                        return;
                }
            }
        };
        arrayList4.add(b);
        int i3 = this.E;
        int i4 = lj7.w5;
        if ((i3 & 1) != 0) {
            arrayList4.add(dj4.c(1, hi6.M0(2131750750, null), "contacts", true));
        }
        if ((this.E & 2) != 0) {
            arrayList4.add(dj4.c(2, hi6.M0(2131750677, null), "non_contacts", true));
        }
        if ((this.E & 4) != 0) {
            arrayList4.add(dj4.c(4, hi6.M0(2131750733, null), "groups", true));
        }
        if ((this.E & 8) != 0) {
            arrayList4.add(dj4.c(8, hi6.M0(2131750759, null), "channels", true));
        }
        if ((this.E & 16) != 0) {
            arrayList4.add(dj4.c(16, hi6.M0(2131750760, null), "bots", true));
        }
        int i5 = 5;
        if (!this.G.isEmpty()) {
            if (!this.e && this.G.size() >= 8) {
                size2 = Math.min(5, this.G.size());
            } else {
                size2 = this.G.size();
            }
            int i6 = 0;
            while (true) {
                arrayList2 = this.G;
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
                dj4 b2 = dj4.b(2131230874, hi6.G(this.G.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                b2.c = new View.OnClickListener(this) {
                    public final mj4 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b22 = r2;
                        mj4 mj4Var = this.b;
                        switch (b22) {
                            case 0:
                                mj4Var.r0();
                                return;
                            case 1:
                                mj4Var.B0(true);
                                return;
                            case 2:
                                mj4Var.e = true;
                                mj4Var.D0();
                                return;
                            case 3:
                                mj4Var.B0(false);
                                return;
                            case 4:
                                mj4Var.f = true;
                                mj4Var.D0();
                                return;
                            default:
                                qi7 qi7Var = mj4Var.r;
                                if (qi7Var != null && qi7Var.c()) {
                                    mr4.W0(mj4Var, qi7Var.a, new ni4(mj4Var, (byte) 0));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mj4Var.getParentActivity());
                                String M032 = hi6.M0(2131750749, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M032;
                                deVar.U = hi6.M0(2131750748, null);
                                alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                                alertDialog$Builder.j(hi6.M0(2131751557, null), new ki4(mj4Var, (byte) 2));
                                mj4Var.showDialog(deVar);
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    ezb.X(textView, cyb.k7, null);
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
        arrayList4.add(dj4.d(hi6.M0(2131750731, null)));
        qi7 qi7Var = this.r;
        if (!qi7Var.c()) {
            String M04 = hi6.M0(2131750737, null);
            ?? naVar4 = new na(0, false);
            naVar4.d = M04;
            arrayList4.add(naVar4);
            dj4 b3 = dj4.b(2131232031, hi6.M0(2131750674, null), false);
            b3.c = new View.OnClickListener(this) {
                public final mj4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b22 = r2;
                    mj4 mj4Var = this.b;
                    switch (b22) {
                        case 0:
                            mj4Var.r0();
                            return;
                        case 1:
                            mj4Var.B0(true);
                            return;
                        case 2:
                            mj4Var.e = true;
                            mj4Var.D0();
                            return;
                        case 3:
                            mj4Var.B0(false);
                            return;
                        case 4:
                            mj4Var.f = true;
                            mj4Var.D0();
                            return;
                        default:
                            qi7 qi7Var2 = mj4Var.r;
                            if (qi7Var2 != null && qi7Var2.c()) {
                                mr4.W0(mj4Var, qi7Var2.a, new ni4(mj4Var, (byte) 0));
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mj4Var.getParentActivity());
                            String M032 = hi6.M0(2131750749, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M032;
                            deVar.U = hi6.M0(2131750748, null);
                            alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                            alertDialog$Builder.j(hi6.M0(2131751557, null), new ki4(mj4Var, (byte) 2));
                            mj4Var.showDialog(deVar);
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                ezb.X(textView, cyb.k7, null);
                                return;
                            }
                            return;
                    }
                }
            };
            arrayList4.add(b3);
            int i8 = this.E;
            int i9 = lj7.w5;
            if ((i8 & 32) != 0) {
                arrayList4.add(dj4.c(32, hi6.M0(2131750695, null), "muted", false));
            }
            if ((this.E & 64) != 0) {
                arrayList4.add(dj4.c(64, hi6.M0(2131750676, null), "read", false));
            }
            if ((this.E & 128) != 0) {
                arrayList4.add(dj4.c(128, hi6.M0(2131750763, null), "archived", false));
            }
            if (!this.H.isEmpty()) {
                if (!this.f && this.H.size() >= 8) {
                    size = Math.min(i, this.H.size());
                } else {
                    size = this.H.size();
                }
                int i10 = 0;
                while (true) {
                    arrayList = this.H;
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
                    dj4 b4 = dj4.b(2131230874, hi6.G(this.H.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                    b4.c = new View.OnClickListener(this) {
                        public final mj4 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b22 = r2;
                            mj4 mj4Var = this.b;
                            switch (b22) {
                                case 0:
                                    mj4Var.r0();
                                    return;
                                case 1:
                                    mj4Var.B0(true);
                                    return;
                                case 2:
                                    mj4Var.e = true;
                                    mj4Var.D0();
                                    return;
                                case 3:
                                    mj4Var.B0(false);
                                    return;
                                case 4:
                                    mj4Var.f = true;
                                    mj4Var.D0();
                                    return;
                                default:
                                    qi7 qi7Var2 = mj4Var.r;
                                    if (qi7Var2 != null && qi7Var2.c()) {
                                        mr4.W0(mj4Var, qi7Var2.a, new ni4(mj4Var, (byte) 0));
                                        return;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mj4Var.getParentActivity());
                                    String M032 = hi6.M0(2131750749, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M032;
                                    deVar.U = hi6.M0(2131750748, null);
                                    alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                                    alertDialog$Builder.j(hi6.M0(2131751557, null), new ki4(mj4Var, (byte) 2));
                                    mj4Var.showDialog(deVar);
                                    TextView textView = (TextView) deVar.d(-1);
                                    if (textView != null) {
                                        ezb.X(textView, cyb.k7, null);
                                        return;
                                    }
                                    return;
                            }
                        }
                    };
                    arrayList4.add(b4);
                }
            }
            arrayList4.add(dj4.d(hi6.M0(2131750736, null)));
        }
        if (getMessagesController().o4 || !getUserConfig().p()) {
            arrayList4.add(new na(9, false));
            arrayList4.add(new na(10, false));
            arrayList4.add(dj4.d(hi6.M0(2131750575, null)));
        }
        ArrayList arrayList5 = this.M;
        if (arrayList5.isEmpty()) {
            String M05 = hi6.M0(2131750662, null);
            ?? naVar6 = new na(0, false);
            naVar6.d = M05;
            naVar6.f = true;
            arrayList4.add(naVar6);
            arrayList4.add(dj4.b(2131232040, hi6.M0(2131750661, null), false));
            arrayList4.add(dj4.d(hi6.M0(2131750702, null)));
        } else {
            String M06 = hi6.M0(2131750704, null);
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
            if (qi7Var.c()) {
                M0 = hi6.M0(2131750702, null);
            } else {
                M0 = hi6.M0(2131750703, null);
            }
            arrayList4.add(dj4.d(M0));
        }
        if (!this.s) {
            dj4 b5 = dj4.b(0, hi6.M0(2131750749, null), true);
            b5.c = new View.OnClickListener(this) {
                public final mj4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b22 = r2;
                    mj4 mj4Var = this.b;
                    switch (b22) {
                        case 0:
                            mj4Var.r0();
                            return;
                        case 1:
                            mj4Var.B0(true);
                            return;
                        case 2:
                            mj4Var.e = true;
                            mj4Var.D0();
                            return;
                        case 3:
                            mj4Var.B0(false);
                            return;
                        case 4:
                            mj4Var.f = true;
                            mj4Var.D0();
                            return;
                        default:
                            qi7 qi7Var2 = mj4Var.r;
                            if (qi7Var2 != null && qi7Var2.c()) {
                                mr4.W0(mj4Var, qi7Var2.a, new ni4(mj4Var, (byte) 0));
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mj4Var.getParentActivity());
                            String M032 = hi6.M0(2131750749, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M032;
                            deVar.U = hi6.M0(2131750748, null);
                            alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                            alertDialog$Builder.j(hi6.M0(2131751557, null), new ki4(mj4Var, (byte) 2));
                            mj4Var.showDialog(deVar);
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                ezb.X(textView, cyb.k7, null);
                                return;
                            }
                            return;
                    }
                }
            };
            arrayList4.add(b5);
            arrayList4.add(dj4.d(null));
        }
        jj4 jj4Var = this.b;
        if (jj4Var != null) {
            jj4Var.E(arrayList3, arrayList4);
        }
    }

    public final void E0() {
        int attachedScrapChildCount;
        View Q;
        try {
            if (this.a != null) {
                int v0 = cyb.v0(null, cyb.s6, false);
                int v02 = cyb.v0(null, cyb.Rl, false);
                if (v0 != this.W || v02 != this.X) {
                    this.W = v0;
                    this.X = v02;
                    for (int i = 0; i < 4; i++) {
                        if (i == 0) {
                            attachedScrapChildCount = this.a.getChildCount();
                        } else {
                            cv cvVar = this.a;
                            if (i == 1) {
                                attachedScrapChildCount = cvVar.getHiddenChildCount();
                            } else if (i == 2) {
                                attachedScrapChildCount = cvVar.getCachedChildCount();
                            } else {
                                attachedScrapChildCount = cvVar.getAttachedScrapChildCount();
                            }
                        }
                        for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                            if (i == 0) {
                                Q = this.a.getChildAt(i2);
                            } else {
                                cv cvVar2 = this.a;
                                if (i == 1) {
                                    Q = cvVar2.Y(i2);
                                } else if (i == 2) {
                                    Q = cvVar2.R(i2);
                                } else {
                                    Q = cvVar2.Q(i2);
                                }
                            }
                            if (Q instanceof alc) {
                                alc alcVar = (alc) Q;
                                alcVar.b0 = true;
                                alcVar.R = v0;
                                alcVar.S = v02;
                                if (i != 0) {
                                    ((alc) Q).i(0);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(cyb.O7));
        hashSet.add(Integer.valueOf(cyb.N7));
        hashSet.add(Integer.valueOf(cyb.M7));
        hashSet.add(Integer.valueOf(cyb.L7));
        hashSet.add(Integer.valueOf(cyb.K7));
        hashSet.add(Integer.valueOf(cyb.J7));
        hashSet.add(Integer.valueOf(cyb.I7));
        hashSet.add(Integer.valueOf(cyb.D7));
        hashSet.add(Integer.valueOf(cyb.s6));
        hashSet.add(Integer.valueOf(cyb.A6));
        hashSet.add(Integer.valueOf(cyb.g6));
        hashSet.add(Integer.valueOf(cyb.di));
        hashSet.add(Integer.valueOf(cyb.v6));
        hashSet.add(Integer.valueOf(cyb.F6));
        hashSet.add(Integer.valueOf(cyb.X6));
        hashSet.add(Integer.valueOf(cyb.c6));
        hashSet.add(Integer.valueOf(cyb.n8));
        hashSet.add(Integer.valueOf(cyb.u8));
        hashSet.add(Integer.valueOf(cyb.p8));
        hashSet.add(Integer.valueOf(cyb.m8));
    }

    @Override
    public final boolean canBeginSlide() {
        return l0(true);
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        boolean z = this.s;
        bva bvaVar = this.simpleActionBar;
        qi7 qi7Var = this.r;
        if (z) {
            bvaVar.setTitle(hi6.M0(2131750687, null));
        } else {
            Paint.FontMetricsInt titleFontMetricsInt = bvaVar.getTitleFontMetricsInt();
            this.simpleActionBar.setTitle(ab7.E5(qy3.m(qi7Var.b, titleFontMetricsInt, false, null, 0), qi7Var.c, titleFontMetricsInt, false));
            bva bvaVar2 = this.simpleActionBar;
            if (bvaVar2 != null) {
                int i3 = 26;
                if (bvaVar2.getTitleTextView() != null) {
                    vva titleTextView = this.simpleActionBar.getTitleTextView();
                    if (this.y) {
                        i = 0;
                    } else {
                        i = 26;
                    }
                    titleTextView.setEmojiCacheType(i);
                }
                if (this.simpleActionBar.getTitleTextView2() != null) {
                    vva titleTextView2 = this.simpleActionBar.getTitleTextView2();
                    if (this.y) {
                        i3 = 0;
                    }
                    titleTextView2.setEmojiCacheType(i3);
                }
            }
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 17));
        bva bvaVar3 = this.simpleActionBar;
        if (this.s) {
            i2 = 2131751712;
        } else {
            i2 = 2131745586;
        }
        this.c = bvaVar3.C(1, hi6.M0(i2, null), null, null);
        ka1 ka1Var = new ka1((byte) 2, context, this);
        this.fragmentView = ka1Var;
        cv cvVar = new cv((byte) 18, context, this);
        this.a = cvVar;
        cvVar.y1();
        this.a.setLayoutManager(new nb6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        ka1Var.addView(this.a, h3f.c(-1.0f, -1));
        cv cvVar2 = this.a;
        jj4 jj4Var = new jj4(this, context);
        this.b = jj4Var;
        cvVar2.setAdapter(jj4Var);
        this.a.setOnItemClickListener(new u(this, (byte) 27));
        this.a.setOnItemLongClickListener(new ki4(this, (byte) 1));
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73.h);
        ve3Var.n(350L);
        this.a.setItemAnimator(ve3Var);
        this.a.setOnScrollListener(new br2(this, (byte) 11));
        m0(false);
        if (!this.O && qi7Var != null && qi7Var.c()) {
            this.O = true;
            TL_chatlists.TL_chatlists_getExportedInvites tL_chatlists_getExportedInvites = new TL_chatlists.TL_chatlists_getExportedInvites();
            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
            tL_chatlists_getExportedInvites.chatlist = tL_inputChatlistDialogFilter;
            tL_inputChatlistDialogFilter.filter_id = qi7Var.a;
            this.N = getConnectionsManager().sendRequest(tL_chatlists_getExportedInvites, new pi4(this, (byte) 0));
        }
        return this.fragmentView;
    }

    @Override
    public final dg9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fc2 fc2Var = new fc2(this, (byte) 4);
        arrayList.add(new gzb(this.a, 16, new Class[]{vl5.class, wub.class, alc.class}, (Paint) null, (Drawable[]) null, (fzb) null, cyb.X5));
        arrayList.add(new gzb(this.a, 262144, new Class[]{wub.class}, new String[]{"textView"}, (Drawable[]) null, (fzb) null, cyb.j7));
        arrayList.add(new gzb(this.a, 262144, new Class[]{wub.class}, new String[]{"textView"}, (Drawable[]) null, (fzb) null, cyb.k6));
        arrayList.add(new gzb(this.a, 262144, new Class[]{wub.class}, new String[]{"ImageView"}, (Drawable[]) null, (fzb) null, cyb.H6));
        arrayList.add(new gzb(this.a, 0, new Class[]{alc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, fc2Var, cyb.h6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean l0(boolean z) {
        if (this.c.x.f) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                boolean z2 = this.s;
                de deVar = alertDialog$Builder.a;
                if (z2) {
                    deVar.S = hi6.M0(2131750742, null);
                    deVar.U = hi6.M0(2131750744, null);
                    alertDialog$Builder.j(hi6.M0(2131750743, null), new ki4(this, (byte) 0));
                } else {
                    deVar.S = hi6.M0(2131750741, null);
                    deVar.U = hi6.M0(2131750745, null);
                    alertDialog$Builder.j(hi6.M0(2131754201, null), new ki4(this, (byte) 3));
                }
                alertDialog$Builder.g(hi6.M0(2131747222, null), new ki4(this, (byte) 4));
                showDialog(deVar);
            }
            return false;
        }
        return true;
    }

    public final void m0(boolean z) {
        boolean z2;
        boolean z3 = true;
        if (!TextUtils.isEmpty(this.x) && this.x.length() <= 12) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if ((this.E & lj7.x5) == 0 && this.G.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2 && !this.s) {
                this.h = false;
                qi7 qi7Var = this.r;
                if (qi7Var.h.size() != this.G.size()) {
                    this.h = true;
                }
                if (qi7Var.i.size() != this.H.size()) {
                    this.h = true;
                }
                if (qi7Var.m != this.F) {
                    this.h = true;
                }
                if (!this.h) {
                    Collections.sort(qi7Var.h);
                    Collections.sort(this.G);
                    if (!qi7Var.h.equals(this.G)) {
                        this.h = true;
                    }
                    Collections.sort(qi7Var.i);
                    Collections.sort(this.H);
                    if (!qi7Var.i.equals(this.H)) {
                        this.h = true;
                    }
                }
                if (qi7Var.n == (!this.y) && TextUtils.equals(qi7Var.b, this.x) && qi7Var.g == this.E) {
                    z3 = this.h;
                }
                z2 = z3;
            }
        }
        this.c.a(z2, z);
    }

    public final void n0() {
        String M0;
        if (this.s) {
            if (TextUtils.isEmpty(this.x) || !this.n) {
                int i = this.E;
                int i2 = lj7.x5;
                int i3 = i & i2;
                String str = "";
                if ((i3 & i2) == i2) {
                    if ((i & 64) != 0) {
                        M0 = hi6.M0(2131750689, null);
                    } else {
                        if ((i & 32) != 0) {
                            M0 = hi6.M0(2131750690, null);
                        }
                        M0 = "";
                    }
                } else if ((i3 & 1) != 0) {
                    if ((i3 & (-2)) == 0) {
                        M0 = hi6.M0(2131750750, null);
                    }
                    M0 = "";
                } else if ((i3 & 2) != 0) {
                    if ((i3 & (-3)) == 0) {
                        M0 = hi6.M0(2131750677, null);
                    }
                    M0 = "";
                } else if ((i3 & 4) != 0) {
                    if ((i3 & (-5)) == 0) {
                        M0 = hi6.M0(2131750733, null);
                    }
                    M0 = "";
                } else if ((i3 & 16) != 0) {
                    if ((i3 & (-17)) == 0) {
                        M0 = hi6.M0(2131750760, null);
                    }
                    M0 = "";
                } else {
                    if ((i3 & 8) != 0 && (i3 & (-9)) == 0) {
                        M0 = hi6.M0(2131750759, null);
                    }
                    M0 = "";
                }
                if (M0.length() <= 12) {
                    str = M0;
                }
                this.x = str;
                bj4 bj4Var = this.J;
                if (bj4Var != null) {
                    bj4Var.e(bn.cloneSpans(str, -1, bj4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                }
                eh9 M = this.a.M(this.d);
                if (M != null) {
                    this.b.y(M);
                }
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        lw3 lw3Var;
        hj4 hj4Var = this.L;
        if (hj4Var != null && (lw3Var = hj4Var.b) != null && lw3Var.e) {
            if (z) {
                lw3Var.m(true);
                return false;
            }
            return false;
        }
        return l0(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        D0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.N != 0) {
            getConnectionsManager().cancelRequest(this.N, true);
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        hj4 hj4Var;
        View view = this.fragmentView;
        if (view != null && (hj4Var = this.L) != null && hj4Var.b.e) {
            view.requestLayout();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        D0();
        r94 r94Var = this.U;
        if (r94Var != null) {
            r94Var.run();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        lw3 lw3Var;
        int themedColor;
        try {
            super.onThemeColorsChanged();
            E0();
            try {
                hj4 hj4Var = this.L;
                if (hj4Var != null && (lw3Var = hj4Var.b) != null && lw3Var.getEditText() != null && (themedColor = getThemedColor(cyb.xi)) != this.V) {
                    this.V = themedColor;
                    this.L.b.getEditText().setEmojiColor(Integer.valueOf(themedColor));
                }
            } catch (Exception e) {
                bg4.g(e, true);
            }
        } catch (Exception e2) {
            bg4.g(e2, true);
        }
    }

    public final void p0() {
        su2 su2Var;
        lj7 messagesController = getMessagesController();
        qi7 qi7Var = this.r;
        messagesController.z5(qi7Var);
        ArrayList<TLRPC.InputPeer> arrayList = new ArrayList<>();
        for (int i = 0; i < qi7Var.h.size(); i++) {
            long longValue = ((Long) qi7Var.h.get(i)).longValue();
            if (longValue < 0 && k0(getMessagesController().M0(Long.valueOf(-longValue)))) {
                arrayList.add(getMessagesController().j1(longValue));
            }
        }
        if (getUserConfig().p()) {
            su2Var = getMessagesController().n4.l1;
        } else {
            su2Var = getMessagesController().n4.k1;
        }
        if (arrayList.size() > su2Var.f()) {
            showDialog(new bb6(4, this.currentAccount, null, getParentActivity(), this));
        } else if (!arrayList.isEmpty()) {
            TL_chatlists.TL_chatlists_exportChatlistInvite tL_chatlists_exportChatlistInvite = new TL_chatlists.TL_chatlists_exportChatlistInvite();
            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
            tL_chatlists_exportChatlistInvite.chatlist = tL_inputChatlistDialogFilter;
            tL_inputChatlistDialogFilter.filter_id = qi7Var.a;
            tL_chatlists_exportChatlistInvite.peers = arrayList;
            tL_chatlists_exportChatlistInvite.title = "";
            getConnectionsManager().sendRequest(tL_chatlists_exportChatlistInvite, new pi4(this, (byte) 1));
        } else {
            ji4 ji4Var = new ji4(qi7Var, null);
            ji4Var.y = new ni4(this, (byte) 3);
            ji4Var.x = new ni4(this, (byte) 4);
            presentFragment(ji4Var);
        }
    }

    public final void q0() {
        if (this.w) {
            this.w = false;
            Paint.FontMetricsInt titleFontMetricsInt = this.simpleActionBar.getTitleFontMetricsInt();
            qi7 qi7Var = this.r;
            Spannable E5 = ab7.E5(qy3.m(qi7Var.b, titleFontMetricsInt, false, null, 0), qi7Var.c, titleFontMetricsInt, false);
            bva bvaVar = this.simpleActionBar;
            bvaVar.getClass();
            f73 f73Var = f73.h;
            if (!bvaVar.N()) {
                bvaVar.setTitle(E5);
                return;
            } else {
                bvaVar.c.f(E5, true, 220L, f73Var);
                return;
            }
        }
        finishFragment();
    }

    public final void r0() {
        int i;
        int i2;
        this.y = !this.y;
        cj4 cj4Var = this.K;
        if (cj4Var != null) {
            mj mjVar = cj4Var.r;
            String str = null;
            if (o0(this.x)) {
                if (this.y) {
                    i2 = 2131750694;
                } else {
                    i2 = 2131750693;
                }
                str = hi6.M0(i2, null);
            }
            mjVar.setText(str);
        }
        qm.r(this.currentAccount, this.y);
        m0(true);
        bva bvaVar = this.simpleActionBar;
        if (bvaVar != null) {
            int i3 = 26;
            if (bvaVar.getTitleTextView() != null) {
                vva titleTextView = this.simpleActionBar.getTitleTextView();
                if (this.y) {
                    i = 0;
                } else {
                    i = 26;
                }
                titleTextView.setEmojiCacheType(i);
            }
            if (this.simpleActionBar.getTitleTextView2() != null) {
                vva titleTextView2 = this.simpleActionBar.getTitleTextView2();
                if (this.y) {
                    i3 = 0;
                }
                titleTextView2.setEmojiCacheType(i3);
            }
        }
    }

    public final void s0(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        ArrayList arrayList;
        if (tL_exportedChatlistInvite != null) {
            int i = 0;
            while (true) {
                arrayList = this.M;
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
                    qi7 qi7Var = this.r;
                    int i2 = qi7Var.g;
                    int i3 = lj7.w5;
                    qi7Var.g = i2 & (-513);
                }
                D0();
            }
        }
    }

    public final void t0(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        ArrayList arrayList;
        if (tL_exportedChatlistInvite == null) {
            return;
        }
        int i = 0;
        while (true) {
            arrayList = this.M;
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
        D0();
    }

    public final void u0(int i, boolean z) {
        qi7 qi7Var;
        if (!this.T && (qi7Var = this.r) != null && qi7Var.c() && qi7Var.e()) {
            this.T = true;
            this.U = new r94(this, z, i, (byte) 1);
            if (getLayoutContainer() != null) {
                this.U.run();
                this.U = null;
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(ArrayList arrayList, ArrayList arrayList2, boolean z) {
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
                u0(size, true);
            } else if (i > 0) {
                u0(i, false);
            }
        } else if (size > 0) {
            u0(size, false);
        }
    }

    public final void x0() {
        um5 um5Var = this.S;
        if (um5Var != null) {
            um5Var.f(true);
            this.S = null;
        }
        z0(new oi4(this, (byte) 0), true);
    }

    public final void z0(Runnable runnable, boolean z) {
        CharSequence[] charSequenceArr = {this.x};
        A0(this.r, this.E, charSequenceArr[0].toString(), getMediaDataController().Y(charSequenceArr, false, true), true ^ this.y, this.F, this.G, this.H, this.I, this.s, false, this.h, true, z, this, new z24(this, runnable, (byte) 27));
    }
}
