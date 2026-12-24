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
import org.telegram.tlgen.TLMethod_chatlists_exportChatlistInvite;
import org.telegram.tlgen.TLMethod_chatlists_getExportedInvites;
import org.telegram.tlgen.TLMethod_messages_updateDialogFilter;
import org.telegram.tlgen.TLMethod_messages_updateDialogFiltersOrder;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;
public final class kj4 extends e {
    public int E;
    public int F;
    public ArrayList G;
    public ArrayList H;
    public final LongSparseIntArray I;
    public aj4 J;
    public bj4 K;
    public fj4 L;
    public final ArrayList M;
    public int N;
    public boolean O;
    public final ArrayList P;
    public final ArrayList Q;
    public float R;
    public in5 S;
    public boolean T;
    public p94 U;
    public int V;
    public int W;
    public int X;
    public cv a;
    public hj4 b;
    public gxa c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean h;
    public boolean n;
    public final vj7 r;
    public boolean s;
    public boolean w;
    public CharSequence x;
    public boolean y;

    public kj4(vj7 vj7Var, ArrayList arrayList) {
        super(null);
        vj7 vj7Var2;
        this.d = -1;
        this.y = true;
        this.M = new ArrayList();
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.R = -5.0f;
        this.r = vj7Var;
        if (vj7Var == null) {
            vj7 vj7Var3 = new vj7();
            this.r = vj7Var3;
            vj7Var3.a = 2;
            while (true) {
                Object obj = getMessagesController().L0.get(this.r.a);
                vj7Var2 = this.r;
                if (obj == null) {
                    break;
                }
                vj7Var2.a++;
            }
            vj7Var2.b = "";
            vj7Var2.m = (int) (Math.random() * 8.0d);
            this.s = true;
        }
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(bm.M(17.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r.b);
        this.x = spannableStringBuilder;
        CharSequence m = sy3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.x = m;
        this.x = fc7.M5(m, this.r.c, textPaint.getFontMetricsInt(), false);
        boolean z = !this.r.n;
        this.y = z;
        qm.r(this.currentAccount, z);
        vj7 vj7Var4 = this.r;
        this.E = vj7Var4.g;
        this.F = vj7Var4.m;
        ArrayList arrayList2 = new ArrayList(this.r.h);
        this.G = arrayList2;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        this.H = new ArrayList(this.r.i);
        this.I = this.r.j.clone();
    }

    public static void A0(final vj7 vj7Var, final int i, final String str, final ArrayList arrayList, final boolean z, final int i2, final ArrayList arrayList2, final ArrayList arrayList3, LongSparseIntArray longSparseIntArray, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final boolean z6, final e eVar, final Runnable runnable) {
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
        TLMethod_messages_updateDialogFilter tLMethod_messages_updateDialogFilter = new TLMethod_messages_updateDialogFilter();
        tLMethod_messages_updateDialogFilter.id = vj7Var.a;
        TLRPC.TL_dialogFilter tL_dialogFilter = new TLRPC.TL_dialogFilter();
        tLMethod_messages_updateDialogFilter.filter = tL_dialogFilter;
        int i5 = pk7.w5;
        tL_dialogFilter.contacts = (i & 1) != 0;
        tL_dialogFilter.non_contacts = (i & 2) != 0;
        tL_dialogFilter.groups = (i & 4) != 0;
        tL_dialogFilter.broadcasts = (i & 8) != 0;
        tL_dialogFilter.bots = (i & 16) != 0;
        tL_dialogFilter.exclude_muted = (i & 32) != 0;
        tL_dialogFilter.exclude_read = (i & 64) != 0;
        tL_dialogFilter.exclude_archived = (i & 128) != 0;
        tL_dialogFilter.id = vj7Var.a;
        tL_dialogFilter.title = new TLRPC.TL_textWithEntities();
        TLRPC.DialogFilter dialogFilter = tLMethod_messages_updateDialogFilter.filter;
        TLRPC.TL_textWithEntities tL_textWithEntities = dialogFilter.title;
        tL_textWithEntities.text = str;
        tL_textWithEntities.entities = arrayList;
        dialogFilter.title_noanimate = z;
        int i6 = dialogFilter.flags;
        if (i2 < 0) {
            dialogFilter.flags = i6 & (-134217729);
            dialogFilter.color = 0;
        } else {
            dialogFilter.flags = i6 | 134217728;
            dialogFilter.color = i2;
        }
        pk7 messagesController = eVar.getMessagesController();
        ArrayList arrayList6 = new ArrayList();
        if (longSparseIntArray.size() != 0) {
            int size = longSparseIntArray.size();
            for (int i7 = 0; i7 < size; i7++) {
                long keyAt = longSparseIntArray.keyAt(i7);
                if (!qi3.B(keyAt)) {
                    arrayList6.add(Long.valueOf(keyAt));
                }
            }
            Collections.sort(arrayList6, new ji4(longSparseIntArray, (byte) 0));
        }
        int i8 = 0;
        while (i8 < i3) {
            TLRPC.DialogFilter dialogFilter2 = tLMethod_messages_updateDialogFilter.filter;
            if (i8 == 0) {
                arrayList4 = dialogFilter2.include_peers;
                arrayList5 = arrayList2;
            } else if (i8 == 1) {
                arrayList4 = dialogFilter2.exclude_peers;
                arrayList5 = arrayList3;
            } else {
                arrayList4 = dialogFilter2.pinned_peers;
                arrayList5 = arrayList6;
            }
            int size2 = arrayList5.size();
            while (i4 < size2) {
                ArrayList arrayList7 = arrayList5;
                Long l = (Long) arrayList7.get(i4);
                de deVar3 = deVar;
                int i9 = size2;
                long longValue = l.longValue();
                if ((i8 != 0 || longSparseIntArray.indexOfKey(longValue) < 0) && !qi3.B(longValue)) {
                    if (longValue > 0) {
                        TLRPC.User Z1 = messagesController.Z1(l);
                        if (Z1 != null) {
                            TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
                            tL_inputPeerUser.user_id = longValue;
                            tL_inputPeerUser.access_hash = Z1.access_hash;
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
        eVar.getConnectionsManager().sendRequest(tLMethod_messages_updateDialogFilter, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                final boolean z7 = z6;
                final de deVar5 = deVar4;
                final vj7 vj7Var2 = vj7Var;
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
                bm.g3(new Runnable() {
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
                                    zf4.g(e, true);
                                }
                            }
                            kj4.w0(vj7Var2, i10, str2, arrayList8, z8, i11, arrayList9, arrayList10, z9, z10, z11, z12, eVar2, runnable3);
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
        w0(vj7Var, i, str, arrayList, z, i2, arrayList2, arrayList3, z2, z3, z4, z5, eVar, null);
    }

    public static CharSequence F0(int i, String str, boolean z) {
        Context context;
        if (i >= 0) {
            SharedPreferences e1 = pk7.e1();
            if (!e1.getBoolean("n_" + i, false) && (context = a.b) != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.append((CharSequence) "  ");
                SpannableString spannableString = new SpannableString("NEW");
                if (z) {
                    Drawable e = o40.e(context, 2131232283);
                    e.setBounds(0, -bm.M(8.0f), e.getIntrinsicWidth(), e.getIntrinsicHeight() - bm.M(8.0f));
                    spannableString.setSpan(new ImageSpan(e, 0), 0, spannableString.length(), 33);
                } else {
                    Drawable e2 = o40.e(context, 2131232281);
                    Drawable e3 = o40.e(context, 2131232282);
                    int v0 = p0c.v0(null, p0c.Ci, false);
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    e2.setColorFilter(new PorterDuffColorFilter(v0, mode));
                    e3.setColorFilter(new PorterDuffColorFilter(p0c.v0(null, p0c.Bi, false), mode));
                    jp2 jp2Var = new jp2(e2, e3);
                    jp2Var.setBounds(0, 0, jp2Var.getIntrinsicWidth(), jp2Var.getIntrinsicHeight());
                    spannableString.setSpan(new ImageSpan(jp2Var, 0), 0, spannableString.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) spannableString);
                return spannableStringBuilder;
            }
        }
        return str;
    }

    public static boolean j0(TLRPC.Chat chat) {
        if (!bf2.y(3, chat)) {
            if (!bf2.t0(chat) || chat.join_request) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean n0(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            bn[] bnVarArr = (bn[]) spanned.getSpans(0, spanned.length(), bn.class);
            if (bnVarArr != null && bnVarArr.length > 0) {
                return true;
            }
        }
        return false;
    }

    public static void w0(vj7 vj7Var, int i, String str, ArrayList arrayList, boolean z, int i2, ArrayList arrayList2, ArrayList arrayList3, boolean z2, boolean z3, boolean z4, boolean z5, e eVar, Runnable runnable) {
        if (vj7Var.g != i || z4) {
            vj7Var.e = -1;
            if (z5) {
                vj7Var.d = -1;
            }
        }
        vj7Var.g = i;
        vj7Var.b = str;
        vj7Var.c = arrayList;
        vj7Var.m = i2;
        vj7Var.i = arrayList3;
        vj7Var.h = arrayList2;
        vj7Var.n = z;
        if (z2) {
            pk7 messagesController = eVar.getMessagesController();
            HashSet hashSet = messagesController.q4;
            ArrayList arrayList4 = messagesController.I0;
            if (z3) {
                int size = arrayList4.size();
                int i3 = 254;
                for (int i4 = 0; i4 < size; i4++) {
                    i3 = Math.min(i3, ((vj7) messagesController.I0.get(i4)).f);
                }
                vj7Var.f = i3 - 1;
                boolean d = ((vj7) messagesController.I0.get(0)).d();
                ArrayList arrayList5 = messagesController.I0;
                if (d) {
                    arrayList5.add(1, vj7Var);
                } else {
                    arrayList5.add(0, vj7Var);
                }
            } else {
                int size2 = arrayList4.size();
                int i5 = 0;
                for (int i6 = 0; i6 < size2; i6++) {
                    i5 = Math.max(i5, ((vj7) messagesController.I0.get(i6)).f);
                }
                vj7Var.f = i5 + 1;
                messagesController.I0.add(vj7Var);
            }
            messagesController.L0.put(vj7Var.a, vj7Var);
            int i7 = vj7Var.a;
            if (i7 != 0 && hashSet.remove(Integer.valueOf(i7))) {
                messagesController.N4();
            }
            if (hashSet.contains(0)) {
                messagesController.k5(null);
            }
            if (messagesController.I0.size() == 1 && hqa.m(messagesController.currentAccount) != 5) {
                hqa.o1 = 5;
                a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", hqa.o1).apply();
            }
            messagesController.s3();
        } else {
            eVar.getMessagesController().I3(vj7Var);
        }
        en7 messagesStorage = eVar.getMessagesStorage();
        messagesStorage.a.b(new kz6(messagesStorage, vj7Var, z3, (byte) 5));
        if (z3) {
            TLMethod_messages_updateDialogFiltersOrder tLMethod_messages_updateDialogFiltersOrder = new TLMethod_messages_updateDialogFiltersOrder();
            ArrayList T0 = eVar.getMessagesController().T0();
            int size3 = T0.size();
            for (int i8 = 0; i8 < size3; i8 = ho4.g(((vj7) T0.get(i8)).a, i8, 1, tLMethod_messages_updateDialogFiltersOrder.order)) {
            }
            eVar.getConnectionsManager().sendRequest(tLMethod_messages_updateDialogFiltersOrder, null);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public static void y0(TLRPC.TL_error tL_error, e eVar, j41 j41Var) {
        if (tL_error != null && !TextUtils.isEmpty(tL_error.text)) {
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                new qb6(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("PEERS_LIST_EMPTY".equals(tL_error.text)) {
                m0c.x(null, 2131750604, j41Var, null);
            } else if ("USER_CHANNELS_TOO_MUCH".equals(tL_error.text)) {
                m0c.x(null, 2131750603, j41Var, null);
            } else if ("CHANNELS_TOO_MUCH".equals(tL_error.text)) {
                new qb6(5, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                new qb6(12, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                new qb6(13, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("INVITE_SLUG_EXPIRED".equals(tL_error.text)) {
                m0c.x(null, 2131747806, j41Var, null);
            } else if ("FILTER_INCLUDE_TOO_MUCH".equals(tL_error.text)) {
                new qb6(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("DIALOG_FILTERS_TOO_MUCH".equals(tL_error.text)) {
                new qb6(3, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else {
                m0c.x(null, 2131743356, j41Var, null);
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
        usersSelectActivity.n = new z51((byte) 6, this, z);
        presentFragment(usersSelectActivity);
    }

    public final void C0(cj4 cj4Var, CharSequence charSequence, Object obj, boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        de deVar = alertDialog$Builder.a;
        if (z) {
            deVar.S = wi6.M0(2131750663, null);
            if (obj instanceof String) {
                deVar.U = wi6.a0(null, null, 2131750664, charSequence);
            } else if (obj instanceof TLRPC.User) {
                deVar.U = wi6.a0(null, null, 2131750662, charSequence);
            } else {
                deVar.U = wi6.a0(null, null, 2131750665, charSequence);
            }
        } else {
            deVar.S = wi6.M0(2131750668, null);
            if (obj instanceof String) {
                deVar.U = wi6.a0(null, null, 2131750669, charSequence);
            } else if (obj instanceof TLRPC.User) {
                deVar.U = wi6.a0(null, null, 2131750667, charSequence);
            } else {
                deVar.U = wi6.a0(null, null, 2131750670, charSequence);
            }
        }
        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        alertDialog$Builder.j(wi6.M0(2131744336, null), new vh(this, cj4Var, z, (byte) 8));
        showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            r1c.X(textView, p0c.k7, null);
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
        String M02 = wi6.M0(2131750689, null);
        if (n0(this.x)) {
            if (this.y) {
                i2 = 2131750691;
            } else {
                i2 = 2131750690;
            }
            str = wi6.M0(i2, null);
        } else {
            str = null;
        }
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final kj4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                kj4 kj4Var = this.b;
                switch (b) {
                    case 0:
                        kj4Var.r0();
                        return;
                    case 1:
                        kj4Var.B0(true);
                        return;
                    case 2:
                        kj4Var.e = true;
                        kj4Var.D0();
                        return;
                    case 3:
                        kj4Var.B0(false);
                        return;
                    case 4:
                        kj4Var.f = true;
                        kj4Var.D0();
                        return;
                    default:
                        vj7 vj7Var = kj4Var.r;
                        if (vj7Var != null && vj7Var.c()) {
                            mr4.X0(kj4Var, vj7Var.a, new li4(kj4Var, (byte) 0));
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kj4Var.getParentActivity());
                        String M03 = wi6.M0(2131750746, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M03;
                        deVar.U = wi6.M0(2131750745, null);
                        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                        alertDialog$Builder.j(wi6.M0(2131751554, null), new ii4(kj4Var, (byte) 2));
                        kj4Var.showDialog(deVar);
                        TextView textView = (TextView) deVar.d(-1);
                        if (textView != null) {
                            r1c.X(textView, p0c.k7, null);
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
        arrayList4.add(cj4.d(null));
        String M03 = wi6.M0(2131750729, null);
        ?? naVar2 = new na(0, false);
        naVar2.d = M03;
        arrayList4.add(naVar2);
        cj4 b = cj4.b(2131232035, wi6.M0(2131750769, null), false);
        b.c = new View.OnClickListener(this) {
            public final kj4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                kj4 kj4Var = this.b;
                switch (b2) {
                    case 0:
                        kj4Var.r0();
                        return;
                    case 1:
                        kj4Var.B0(true);
                        return;
                    case 2:
                        kj4Var.e = true;
                        kj4Var.D0();
                        return;
                    case 3:
                        kj4Var.B0(false);
                        return;
                    case 4:
                        kj4Var.f = true;
                        kj4Var.D0();
                        return;
                    default:
                        vj7 vj7Var = kj4Var.r;
                        if (vj7Var != null && vj7Var.c()) {
                            mr4.X0(kj4Var, vj7Var.a, new li4(kj4Var, (byte) 0));
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kj4Var.getParentActivity());
                        String M032 = wi6.M0(2131750746, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M032;
                        deVar.U = wi6.M0(2131750745, null);
                        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                        alertDialog$Builder.j(wi6.M0(2131751554, null), new ii4(kj4Var, (byte) 2));
                        kj4Var.showDialog(deVar);
                        TextView textView = (TextView) deVar.d(-1);
                        if (textView != null) {
                            r1c.X(textView, p0c.k7, null);
                            return;
                        }
                        return;
                }
            }
        };
        arrayList4.add(b);
        int i3 = this.E;
        int i4 = pk7.w5;
        if ((i3 & 1) != 0) {
            arrayList4.add(cj4.c(1, wi6.M0(2131750747, null), "contacts", true));
        }
        if ((this.E & 2) != 0) {
            arrayList4.add(cj4.c(2, wi6.M0(2131750674, null), "non_contacts", true));
        }
        if ((this.E & 4) != 0) {
            arrayList4.add(cj4.c(4, wi6.M0(2131750730, null), "groups", true));
        }
        if ((this.E & 8) != 0) {
            arrayList4.add(cj4.c(8, wi6.M0(2131750756, null), "channels", true));
        }
        if ((this.E & 16) != 0) {
            arrayList4.add(cj4.c(16, wi6.M0(2131750757, null), "bots", true));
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
                cj4 b2 = cj4.b(2131230874, wi6.G(this.G.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                b2.c = new View.OnClickListener(this) {
                    public final kj4 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b22 = r2;
                        kj4 kj4Var = this.b;
                        switch (b22) {
                            case 0:
                                kj4Var.r0();
                                return;
                            case 1:
                                kj4Var.B0(true);
                                return;
                            case 2:
                                kj4Var.e = true;
                                kj4Var.D0();
                                return;
                            case 3:
                                kj4Var.B0(false);
                                return;
                            case 4:
                                kj4Var.f = true;
                                kj4Var.D0();
                                return;
                            default:
                                vj7 vj7Var = kj4Var.r;
                                if (vj7Var != null && vj7Var.c()) {
                                    mr4.X0(kj4Var, vj7Var.a, new li4(kj4Var, (byte) 0));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kj4Var.getParentActivity());
                                String M032 = wi6.M0(2131750746, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M032;
                                deVar.U = wi6.M0(2131750745, null);
                                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                alertDialog$Builder.j(wi6.M0(2131751554, null), new ii4(kj4Var, (byte) 2));
                                kj4Var.showDialog(deVar);
                                TextView textView = (TextView) deVar.d(-1);
                                if (textView != null) {
                                    r1c.X(textView, p0c.k7, null);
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
        arrayList4.add(cj4.d(wi6.M0(2131750728, null)));
        vj7 vj7Var = this.r;
        if (!vj7Var.c()) {
            String M04 = wi6.M0(2131750734, null);
            ?? naVar4 = new na(0, false);
            naVar4.d = M04;
            arrayList4.add(naVar4);
            cj4 b3 = cj4.b(2131232035, wi6.M0(2131750671, null), false);
            b3.c = new View.OnClickListener(this) {
                public final kj4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b22 = r2;
                    kj4 kj4Var = this.b;
                    switch (b22) {
                        case 0:
                            kj4Var.r0();
                            return;
                        case 1:
                            kj4Var.B0(true);
                            return;
                        case 2:
                            kj4Var.e = true;
                            kj4Var.D0();
                            return;
                        case 3:
                            kj4Var.B0(false);
                            return;
                        case 4:
                            kj4Var.f = true;
                            kj4Var.D0();
                            return;
                        default:
                            vj7 vj7Var2 = kj4Var.r;
                            if (vj7Var2 != null && vj7Var2.c()) {
                                mr4.X0(kj4Var, vj7Var2.a, new li4(kj4Var, (byte) 0));
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kj4Var.getParentActivity());
                            String M032 = wi6.M0(2131750746, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M032;
                            deVar.U = wi6.M0(2131750745, null);
                            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                            alertDialog$Builder.j(wi6.M0(2131751554, null), new ii4(kj4Var, (byte) 2));
                            kj4Var.showDialog(deVar);
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                r1c.X(textView, p0c.k7, null);
                                return;
                            }
                            return;
                    }
                }
            };
            arrayList4.add(b3);
            int i8 = this.E;
            int i9 = pk7.w5;
            if ((i8 & 32) != 0) {
                arrayList4.add(cj4.c(32, wi6.M0(2131750692, null), "muted", false));
            }
            if ((this.E & 64) != 0) {
                arrayList4.add(cj4.c(64, wi6.M0(2131750673, null), "read", false));
            }
            if ((this.E & 128) != 0) {
                arrayList4.add(cj4.c(128, wi6.M0(2131750760, null), "archived", false));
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
                    cj4 b4 = cj4.b(2131230874, wi6.G(this.H.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                    b4.c = new View.OnClickListener(this) {
                        public final kj4 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b22 = r2;
                            kj4 kj4Var = this.b;
                            switch (b22) {
                                case 0:
                                    kj4Var.r0();
                                    return;
                                case 1:
                                    kj4Var.B0(true);
                                    return;
                                case 2:
                                    kj4Var.e = true;
                                    kj4Var.D0();
                                    return;
                                case 3:
                                    kj4Var.B0(false);
                                    return;
                                case 4:
                                    kj4Var.f = true;
                                    kj4Var.D0();
                                    return;
                                default:
                                    vj7 vj7Var2 = kj4Var.r;
                                    if (vj7Var2 != null && vj7Var2.c()) {
                                        mr4.X0(kj4Var, vj7Var2.a, new li4(kj4Var, (byte) 0));
                                        return;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kj4Var.getParentActivity());
                                    String M032 = wi6.M0(2131750746, null);
                                    de deVar = alertDialog$Builder.a;
                                    deVar.S = M032;
                                    deVar.U = wi6.M0(2131750745, null);
                                    alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                                    alertDialog$Builder.j(wi6.M0(2131751554, null), new ii4(kj4Var, (byte) 2));
                                    kj4Var.showDialog(deVar);
                                    TextView textView = (TextView) deVar.d(-1);
                                    if (textView != null) {
                                        r1c.X(textView, p0c.k7, null);
                                        return;
                                    }
                                    return;
                            }
                        }
                    };
                    arrayList4.add(b4);
                }
            }
            arrayList4.add(cj4.d(wi6.M0(2131750733, null)));
        }
        if (getMessagesController().o4 || !getUserConfig().p()) {
            arrayList4.add(new na(9, false));
            arrayList4.add(new na(10, false));
            arrayList4.add(cj4.d(wi6.M0(2131750572, null)));
        }
        ArrayList arrayList5 = this.M;
        if (arrayList5.isEmpty()) {
            String M05 = wi6.M0(2131750659, null);
            ?? naVar6 = new na(0, false);
            naVar6.d = M05;
            naVar6.f = true;
            arrayList4.add(naVar6);
            arrayList4.add(cj4.b(2131232044, wi6.M0(2131750658, null), false));
            arrayList4.add(cj4.d(wi6.M0(2131750699, null)));
        } else {
            String M06 = wi6.M0(2131750701, null);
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
            if (vj7Var.c()) {
                M0 = wi6.M0(2131750699, null);
            } else {
                M0 = wi6.M0(2131750700, null);
            }
            arrayList4.add(cj4.d(M0));
        }
        if (!this.s) {
            cj4 b5 = cj4.b(0, wi6.M0(2131750746, null), true);
            b5.c = new View.OnClickListener(this) {
                public final kj4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b22 = r2;
                    kj4 kj4Var = this.b;
                    switch (b22) {
                        case 0:
                            kj4Var.r0();
                            return;
                        case 1:
                            kj4Var.B0(true);
                            return;
                        case 2:
                            kj4Var.e = true;
                            kj4Var.D0();
                            return;
                        case 3:
                            kj4Var.B0(false);
                            return;
                        case 4:
                            kj4Var.f = true;
                            kj4Var.D0();
                            return;
                        default:
                            vj7 vj7Var2 = kj4Var.r;
                            if (vj7Var2 != null && vj7Var2.c()) {
                                mr4.X0(kj4Var, vj7Var2.a, new li4(kj4Var, (byte) 0));
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kj4Var.getParentActivity());
                            String M032 = wi6.M0(2131750746, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M032;
                            deVar.U = wi6.M0(2131750745, null);
                            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                            alertDialog$Builder.j(wi6.M0(2131751554, null), new ii4(kj4Var, (byte) 2));
                            kj4Var.showDialog(deVar);
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                r1c.X(textView, p0c.k7, null);
                                return;
                            }
                            return;
                    }
                }
            };
            arrayList4.add(b5);
            arrayList4.add(cj4.d(null));
        }
        hj4 hj4Var = this.b;
        if (hj4Var != null) {
            hj4Var.E(arrayList3, arrayList4);
        }
    }

    public final void E0() {
        int attachedScrapChildCount;
        View R;
        try {
            if (this.a != null) {
                int v0 = p0c.v0(null, p0c.s6, false);
                int v02 = p0c.v0(null, p0c.Rl, false);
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
                                R = this.a.getChildAt(i2);
                            } else {
                                cv cvVar2 = this.a;
                                if (i == 1) {
                                    R = cvVar2.Z(i2);
                                } else if (i == 2) {
                                    R = cvVar2.S(i2);
                                } else {
                                    R = cvVar2.R(i2);
                                }
                            }
                            if (R instanceof wnc) {
                                wnc wncVar = (wnc) R;
                                wncVar.b0 = true;
                                wncVar.R = v0;
                                wncVar.S = v02;
                                if (i != 0) {
                                    ((wnc) R).i(0);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.O7));
        hashSet.add(Integer.valueOf(p0c.N7));
        hashSet.add(Integer.valueOf(p0c.M7));
        hashSet.add(Integer.valueOf(p0c.L7));
        hashSet.add(Integer.valueOf(p0c.K7));
        hashSet.add(Integer.valueOf(p0c.J7));
        hashSet.add(Integer.valueOf(p0c.I7));
        hashSet.add(Integer.valueOf(p0c.D7));
        hashSet.add(Integer.valueOf(p0c.s6));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.g6));
        hashSet.add(Integer.valueOf(p0c.di));
        hashSet.add(Integer.valueOf(p0c.v6));
        hashSet.add(Integer.valueOf(p0c.F6));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.c6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
    }

    @Override
    public final boolean canBeginSlide() {
        return k0(true);
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        boolean z = this.s;
        dxa dxaVar = this.simpleActionBar;
        vj7 vj7Var = this.r;
        if (z) {
            dxaVar.setTitle(wi6.M0(2131750684, null));
        } else {
            Paint.FontMetricsInt titleFontMetricsInt = dxaVar.getTitleFontMetricsInt();
            this.simpleActionBar.setTitle(fc7.M5(sy3.m(vj7Var.b, titleFontMetricsInt, false, null, 0), vj7Var.c, titleFontMetricsInt, false));
            dxa dxaVar2 = this.simpleActionBar;
            if (dxaVar2 != null) {
                int i3 = 26;
                if (dxaVar2.getTitleTextView() != null) {
                    xxa titleTextView = this.simpleActionBar.getTitleTextView();
                    if (this.y) {
                        i = 0;
                    } else {
                        i = 26;
                    }
                    titleTextView.setEmojiCacheType(i);
                }
                if (this.simpleActionBar.getTitleTextView2() != null) {
                    xxa titleTextView2 = this.simpleActionBar.getTitleTextView2();
                    if (this.y) {
                        i3 = 0;
                    }
                    titleTextView2.setEmojiCacheType(i3);
                }
            }
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 17));
        dxa dxaVar3 = this.simpleActionBar;
        if (this.s) {
            i2 = 2131751709;
        } else {
            i2 = 2131745536;
        }
        this.c = dxaVar3.C(1, wi6.M0(i2, null), null, null);
        ha1 ha1Var = new ha1((byte) 2, context, this);
        this.fragmentView = ha1Var;
        cv cvVar = new cv((byte) 17, context, this);
        this.a = cvVar;
        cvVar.z1();
        this.a.setLayoutManager(new cc6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        ha1Var.addView(this.a, o6f.c(-1.0f, -1));
        cv cvVar2 = this.a;
        hj4 hj4Var = new hj4(this, context);
        this.b = hj4Var;
        cvVar2.setAdapter(hj4Var);
        this.a.setOnItemClickListener(new u(this, (byte) 27));
        this.a.setOnItemLongClickListener(new ii4(this, (byte) 1));
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(a73.h);
        qe3Var.n(350L);
        this.a.setItemAnimator(qe3Var);
        this.a.setOnScrollListener(new zq2(this, (byte) 11));
        l0(false);
        if (!this.O && vj7Var != null && vj7Var.c()) {
            this.O = true;
            TLMethod_chatlists_getExportedInvites tLMethod_chatlists_getExportedInvites = new TLMethod_chatlists_getExportedInvites();
            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
            tLMethod_chatlists_getExportedInvites.chatlist = tL_inputChatlistDialogFilter;
            tL_inputChatlistDialogFilter.filter_id = vj7Var.a;
            this.N = getConnectionsManager().sendRequest(tLMethod_chatlists_getExportedInvites, new ni4(this, (byte) 0));
        }
        return this.fragmentView;
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ec2 ec2Var = new ec2(this, (byte) 4);
        arrayList.add(new t1c(this.a, 16, new Class[]{jm5.class, gxb.class, wnc.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.X5));
        arrayList.add(new t1c(this.a, 262144, new Class[]{gxb.class}, new String[]{"textView"}, (Drawable[]) null, (s1c) null, p0c.j7));
        arrayList.add(new t1c(this.a, 262144, new Class[]{gxb.class}, new String[]{"textView"}, (Drawable[]) null, (s1c) null, p0c.k6));
        arrayList.add(new t1c(this.a, 262144, new Class[]{gxb.class}, new String[]{"ImageView"}, (Drawable[]) null, (s1c) null, p0c.H6));
        arrayList.add(new t1c(this.a, 0, new Class[]{wnc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ec2Var, p0c.h6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean k0(boolean z) {
        if (this.c.x.f) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                boolean z2 = this.s;
                de deVar = alertDialog$Builder.a;
                if (z2) {
                    deVar.S = wi6.M0(2131750739, null);
                    deVar.U = wi6.M0(2131750741, null);
                    alertDialog$Builder.j(wi6.M0(2131750740, null), new ii4(this, (byte) 0));
                } else {
                    deVar.S = wi6.M0(2131750738, null);
                    deVar.U = wi6.M0(2131750742, null);
                    alertDialog$Builder.j(wi6.M0(2131754201, null), new ii4(this, (byte) 3));
                }
                alertDialog$Builder.g(wi6.M0(2131747173, null), new ii4(this, (byte) 4));
                showDialog(deVar);
            }
            return false;
        }
        return true;
    }

    public final void l0(boolean z) {
        boolean z2;
        boolean z3 = true;
        if (!TextUtils.isEmpty(this.x) && this.x.length() <= 12) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if ((this.E & pk7.x5) == 0 && this.G.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2 && !this.s) {
                this.h = false;
                vj7 vj7Var = this.r;
                if (vj7Var.h.size() != this.G.size()) {
                    this.h = true;
                }
                if (vj7Var.i.size() != this.H.size()) {
                    this.h = true;
                }
                if (vj7Var.m != this.F) {
                    this.h = true;
                }
                if (!this.h) {
                    Collections.sort(vj7Var.h);
                    Collections.sort(this.G);
                    if (!vj7Var.h.equals(this.G)) {
                        this.h = true;
                    }
                    Collections.sort(vj7Var.i);
                    Collections.sort(this.H);
                    if (!vj7Var.i.equals(this.H)) {
                        this.h = true;
                    }
                }
                if (vj7Var.n == (!this.y) && TextUtils.equals(vj7Var.b, this.x) && vj7Var.g == this.E) {
                    z3 = this.h;
                }
                z2 = z3;
            }
        }
        this.c.a(z2, z);
    }

    public final void m0() {
        String M0;
        if (this.s) {
            if (TextUtils.isEmpty(this.x) || !this.n) {
                int i = this.E;
                int i2 = pk7.x5;
                int i3 = i & i2;
                String str = "";
                if ((i3 & i2) == i2) {
                    if ((i & 64) != 0) {
                        M0 = wi6.M0(2131750686, null);
                    } else {
                        if ((i & 32) != 0) {
                            M0 = wi6.M0(2131750687, null);
                        }
                        M0 = "";
                    }
                } else if ((i3 & 1) != 0) {
                    if ((i3 & (-2)) == 0) {
                        M0 = wi6.M0(2131750747, null);
                    }
                    M0 = "";
                } else if ((i3 & 2) != 0) {
                    if ((i3 & (-3)) == 0) {
                        M0 = wi6.M0(2131750674, null);
                    }
                    M0 = "";
                } else if ((i3 & 4) != 0) {
                    if ((i3 & (-5)) == 0) {
                        M0 = wi6.M0(2131750730, null);
                    }
                    M0 = "";
                } else if ((i3 & 16) != 0) {
                    if ((i3 & (-17)) == 0) {
                        M0 = wi6.M0(2131750757, null);
                    }
                    M0 = "";
                } else {
                    if ((i3 & 8) != 0 && (i3 & (-9)) == 0) {
                        M0 = wi6.M0(2131750756, null);
                    }
                    M0 = "";
                }
                if (M0.length() <= 12) {
                    str = M0;
                }
                this.x = str;
                aj4 aj4Var = this.J;
                if (aj4Var != null) {
                    aj4Var.e(bn.cloneSpans(str, -1, aj4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                }
                cj9 N = this.a.N(this.d);
                if (N != null) {
                    this.b.y(N);
                }
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        nw3 nw3Var;
        fj4 fj4Var = this.L;
        if (fj4Var != null && (nw3Var = fj4Var.b) != null && nw3Var.e) {
            if (z) {
                nw3Var.m(true);
                return false;
            }
            return false;
        }
        return k0(z);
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
        fj4 fj4Var;
        View view = this.fragmentView;
        if (view != null && (fj4Var = this.L) != null && fj4Var.b.e) {
            view.requestLayout();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        D0();
        p94 p94Var = this.U;
        if (p94Var != null) {
            p94Var.run();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        nw3 nw3Var;
        int themedColor;
        try {
            super.onThemeColorsChanged();
            E0();
            try {
                fj4 fj4Var = this.L;
                if (fj4Var != null && (nw3Var = fj4Var.b) != null && nw3Var.getEditText() != null && (themedColor = getThemedColor(p0c.xi)) != this.V) {
                    this.V = themedColor;
                    this.L.b.getEditText().setEmojiColor(Integer.valueOf(themedColor));
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
    }

    public final void p0() {
        qu2 qu2Var;
        pk7 messagesController = getMessagesController();
        vj7 vj7Var = this.r;
        messagesController.B5(vj7Var);
        ArrayList<TLRPC.InputPeer> arrayList = new ArrayList<>();
        for (int i = 0; i < vj7Var.h.size(); i++) {
            long longValue = ((Long) vj7Var.h.get(i)).longValue();
            if (longValue < 0 && j0(getMessagesController().M0(Long.valueOf(-longValue)))) {
                arrayList.add(getMessagesController().l1(longValue));
            }
        }
        if (getUserConfig().p()) {
            qu2Var = getMessagesController().n4.r1;
        } else {
            qu2Var = getMessagesController().n4.q1;
        }
        if (arrayList.size() > qu2Var.f()) {
            showDialog(new qb6(4, this.currentAccount, null, getParentActivity(), this));
        } else if (!arrayList.isEmpty()) {
            TLMethod_chatlists_exportChatlistInvite tLMethod_chatlists_exportChatlistInvite = new TLMethod_chatlists_exportChatlistInvite();
            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
            tLMethod_chatlists_exportChatlistInvite.chatlist = tL_inputChatlistDialogFilter;
            tL_inputChatlistDialogFilter.filter_id = vj7Var.a;
            tLMethod_chatlists_exportChatlistInvite.peers = arrayList;
            tLMethod_chatlists_exportChatlistInvite.title = "";
            getConnectionsManager().sendRequest(tLMethod_chatlists_exportChatlistInvite, new ni4(this, (byte) 1));
        } else {
            hi4 hi4Var = new hi4(vj7Var, null);
            hi4Var.y = new li4(this, (byte) 3);
            hi4Var.x = new li4(this, (byte) 4);
            presentFragment(hi4Var);
        }
    }

    public final void q0() {
        if (this.w) {
            this.w = false;
            Paint.FontMetricsInt titleFontMetricsInt = this.simpleActionBar.getTitleFontMetricsInt();
            vj7 vj7Var = this.r;
            Spannable M5 = fc7.M5(sy3.m(vj7Var.b, titleFontMetricsInt, false, null, 0), vj7Var.c, titleFontMetricsInt, false);
            dxa dxaVar = this.simpleActionBar;
            dxaVar.getClass();
            a73 a73Var = a73.h;
            if (!dxaVar.M()) {
                dxaVar.setTitle(M5);
                return;
            } else {
                dxaVar.c.f(M5, true, 220L, a73Var);
                return;
            }
        }
        finishFragment();
    }

    public final void r0() {
        int i;
        int i2;
        this.y = !this.y;
        bj4 bj4Var = this.K;
        if (bj4Var != null) {
            mj mjVar = bj4Var.r;
            String str = null;
            if (n0(this.x)) {
                if (this.y) {
                    i2 = 2131750691;
                } else {
                    i2 = 2131750690;
                }
                str = wi6.M0(i2, null);
            }
            mjVar.setText(str);
        }
        qm.r(this.currentAccount, this.y);
        l0(true);
        dxa dxaVar = this.simpleActionBar;
        if (dxaVar != null) {
            int i3 = 26;
            if (dxaVar.getTitleTextView() != null) {
                xxa titleTextView = this.simpleActionBar.getTitleTextView();
                if (this.y) {
                    i = 0;
                } else {
                    i = 26;
                }
                titleTextView.setEmojiCacheType(i);
            }
            if (this.simpleActionBar.getTitleTextView2() != null) {
                xxa titleTextView2 = this.simpleActionBar.getTitleTextView2();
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
                    vj7 vj7Var = this.r;
                    int i2 = vj7Var.g;
                    int i3 = pk7.w5;
                    vj7Var.g = i2 & (-513);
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
        vj7 vj7Var;
        if (!this.T && (vj7Var = this.r) != null && vj7Var.c() && vj7Var.e()) {
            this.T = true;
            this.U = new p94(this, z, i, (byte) 1);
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
        in5 in5Var = this.S;
        if (in5Var != null) {
            in5Var.f(true);
            this.S = null;
        }
        z0(new mi4(this, (byte) 0), true);
    }

    public final void z0(Runnable runnable, boolean z) {
        CharSequence[] charSequenceArr = {this.x};
        A0(this.r, this.E, charSequenceArr[0].toString(), getMediaDataController().Z(charSequenceArr, false, true), true ^ this.y, this.F, this.G, this.H, this.I, this.s, false, this.h, true, z, this, new z24(this, runnable, (byte) 27));
    }
}
