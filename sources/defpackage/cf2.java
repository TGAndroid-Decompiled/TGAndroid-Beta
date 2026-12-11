package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class cf2 extends e implements nu7 {
    public ga9 E;
    public final ArrayList F;
    public TLRPC.Chat a;
    public TLRPC.ChatFull b;
    public final long c;
    public ArrayList d;
    public FrameLayout e;
    public ye9 f;
    public bf2 h;
    public final ArrayList n;
    public LinearLayout r;
    public int s;
    public byte w;
    public ga9 x;
    public ga9 y;

    public cf2(Bundle bundle) {
        super(bundle);
        this.d = new ArrayList();
        this.n = new ArrayList();
        this.s = -1;
        this.F = new ArrayList();
        this.c = bundle.getLong("chat_id", 0L);
    }

    public final void b0(int i, boolean z) {
        if (this.s != i) {
            this.s = i;
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.F;
                boolean z2 = true;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ga9 ga9Var = (ga9) arrayList.get(i2);
                if (i != i2) {
                    z2 = false;
                }
                ga9Var.a(z2, z);
                i2++;
            }
            ArrayList arrayList2 = this.n;
            if (i == 1) {
                if (z) {
                    this.d.clear();
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList2.get(i3);
                        i3++;
                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction.reaction.equals("👍") || tL_availableReaction.reaction.equals("👎")) {
                            this.d.add(tL_availableReaction.reaction);
                        }
                    }
                    if (this.d.isEmpty() && arrayList2.size() >= 2) {
                        this.d.add(((TLRPC.TL_availableReaction) arrayList2.get(0)).reaction);
                        this.d.add(((TLRPC.TL_availableReaction) arrayList2.get(1)).reaction);
                    }
                }
                bf2 bf2Var = this.h;
                if (bf2Var != null && z) {
                    bf2Var.p(2, arrayList2.size() + 1);
                }
            } else if (!this.d.isEmpty()) {
                this.d.clear();
                bf2 bf2Var2 = this.h;
                if (bf2Var2 != null && z) {
                    bf2Var2.q(2, arrayList2.size() + 1);
                }
            }
            bf2 bf2Var3 = this.h;
            if (bf2Var3 != null && z) {
                bf2Var3.g(1);
            }
            bf2 bf2Var4 = this.h;
            if (bf2Var4 != null && !z) {
                bf2Var4.f();
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(jh6.M0(2131746045, null));
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 27));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n.addAll(getMediaDataController().n);
        yk5 yk5Var = new yk5(context);
        yk5Var.setText(jh6.M0(2131753745, null));
        LinearLayout linearLayout = new LinearLayout(context);
        this.r = linearLayout;
        linearLayout.setOrientation(1);
        this.r.setClickable(true);
        ga9 ga9Var = new ga9(context, null);
        this.x = ga9Var;
        ga9Var.c(jh6.M0(2131754276, null), false, true);
        ga9 ga9Var2 = new ga9(context, null);
        this.y = ga9Var2;
        ga9Var2.c(jh6.M0(2131744942, null), false, true);
        ga9 ga9Var3 = new ga9(context, null);
        this.E = ga9Var3;
        ga9Var3.c(jh6.M0(2131747837, null), false, false);
        this.r.addView(yk5Var, b1f.o(-1, -2));
        this.r.addView(this.x, b1f.o(-1, -2));
        this.r.addView(this.y, b1f.o(-1, -2));
        this.r.addView(this.E, b1f.o(-1, -2));
        ArrayList arrayList = this.F;
        arrayList.clear();
        arrayList.add(this.x);
        arrayList.add(this.y);
        arrayList.add(this.E);
        this.x.setOnClickListener(new View.OnClickListener(this) {
            public final cf2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final cf2 cf2Var = this.b;
                switch (b) {
                    case 0:
                        am.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                cf2 cf2Var2 = cf2Var;
                                switch (b2) {
                                    case 0:
                                        cf2Var2.b0(2, true);
                                        return;
                                    case 1:
                                        cf2Var2.b0(1, true);
                                        return;
                                    default:
                                        cf2Var2.b0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        am.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                cf2 cf2Var2 = cf2Var;
                                switch (b2) {
                                    case 0:
                                        cf2Var2.b0(2, true);
                                        return;
                                    case 1:
                                        cf2Var2.b0(1, true);
                                        return;
                                    default:
                                        cf2Var2.b0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        am.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                cf2 cf2Var2 = cf2Var;
                                switch (b2) {
                                    case 0:
                                        cf2Var2.b0(2, true);
                                        return;
                                    case 1:
                                        cf2Var2.b0(1, true);
                                        return;
                                    default:
                                        cf2Var2.b0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        this.y.setOnClickListener(new View.OnClickListener(this) {
            public final cf2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final cf2 cf2Var = this.b;
                switch (b) {
                    case 0:
                        am.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                cf2 cf2Var2 = cf2Var;
                                switch (b2) {
                                    case 0:
                                        cf2Var2.b0(2, true);
                                        return;
                                    case 1:
                                        cf2Var2.b0(1, true);
                                        return;
                                    default:
                                        cf2Var2.b0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        am.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                cf2 cf2Var2 = cf2Var;
                                switch (b2) {
                                    case 0:
                                        cf2Var2.b0(2, true);
                                        return;
                                    case 1:
                                        cf2Var2.b0(1, true);
                                        return;
                                    default:
                                        cf2Var2.b0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        am.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                cf2 cf2Var2 = cf2Var;
                                switch (b2) {
                                    case 0:
                                        cf2Var2.b0(2, true);
                                        return;
                                    case 1:
                                        cf2Var2.b0(1, true);
                                        return;
                                    default:
                                        cf2Var2.b0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        this.E.setOnClickListener(new View.OnClickListener(this) {
            public final cf2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final cf2 cf2Var = this.b;
                switch (b) {
                    case 0:
                        am.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                cf2 cf2Var2 = cf2Var;
                                switch (b2) {
                                    case 0:
                                        cf2Var2.b0(2, true);
                                        return;
                                    case 1:
                                        cf2Var2.b0(1, true);
                                        return;
                                    default:
                                        cf2Var2.b0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        am.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                cf2 cf2Var2 = cf2Var;
                                switch (b2) {
                                    case 0:
                                        cf2Var2.b0(2, true);
                                        return;
                                    case 1:
                                        cf2Var2.b0(1, true);
                                        return;
                                    default:
                                        cf2Var2.b0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        am.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                cf2 cf2Var2 = cf2Var;
                                switch (b2) {
                                    case 0:
                                        cf2Var2.b0(2, true);
                                        return;
                                    case 1:
                                        cf2Var2.b0(1, true);
                                        return;
                                    default:
                                        cf2Var2.b0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        ga9 ga9Var4 = this.x;
        int i = jwb.d6;
        int x0 = jwb.x0(null, i, false);
        int i2 = jwb.i6;
        hxb.R(ga9Var4, jwb.g0(x0, jwb.x0(null, i2, false)), hxb.M(i), hxb.M(i2), null);
        hxb.R(this.y, jwb.g0(jwb.x0(null, i, false), jwb.x0(null, i2, false)), hxb.M(i), hxb.M(i2), null);
        hxb.R(this.E, jwb.g0(jwb.x0(null, i, false), jwb.x0(null, i2, false)), hxb.M(i), hxb.M(i2), null);
        b0(this.w, false);
        ye9 ye9Var = new ye9(context, null);
        this.f = ye9Var;
        ye9Var.setLayoutManager(new pa6());
        ye9 ye9Var2 = this.f;
        bf2 bf2Var = new bf2(this, context);
        this.h = bf2Var;
        ye9Var2.setAdapter(bf2Var);
        this.f.setOnItemClickListener(new u(this, (byte) 11));
        frameLayout.addView(this.f, b1f.g());
        this.f.y1();
        this.f.setSectionsDrawBackground(true);
        this.e = frameLayout;
        this.fragmentView = frameLayout;
        this.h.f();
        return this.e;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == ru7.a5) {
                ArrayList arrayList = this.n;
                arrayList.clear();
                arrayList.addAll(getMediaDataController().n);
                this.h.f();
            } else if (i == ru7.A1 && ((Long) objArr[0]).longValue() == (-this.c)) {
                iq5 iq5Var = this.parentLayout;
                if (iq5Var != null && iq5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    @Override
    public final ye9 getListViewForSimpleGlass() {
        return this.f;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return f8f.a(new b20(this, (byte) 4), jwb.d6, jwb.G6, jwb.z6, jwb.i6, jwb.a7, jwb.B6, jwb.p7, jwb.f6, jwb.g6, jwb.O6, jwb.P6, jwb.Q6, jwb.R6);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        li7 messagesController = getMessagesController();
        long j = this.c;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        this.a = M0;
        if (M0 == null) {
            TLRPC.Chat Q = zk7.a0(this.currentAccount).Q(j);
            this.a = Q;
            if (Q != null) {
                getMessagesController().b4(this.a, true);
                if (this.b == null) {
                    TLRPC.ChatFull F0 = zk7.a0(this.currentAccount).F0(this.c, ve2.T(this.a), new CountDownLatch(1), false, false, 0);
                    this.b = F0;
                    if (F0 == null) {
                        return false;
                    }
                }
            } else {
                return false;
            }
        }
        getNotificationCenter().b(this, ru7.a5);
        getNotificationCenter().b(this, ru7.A1);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        li7 messagesController = getMessagesController();
        int i = this.s;
        ArrayList arrayList = this.d;
        messagesController.getClass();
        TLRPC.TL_messages_setChatAvailableReactions tL_messages_setChatAvailableReactions = new TLRPC.TL_messages_setChatAvailableReactions();
        long j = this.c;
        tL_messages_setChatAvailableReactions.peer = messagesController.j1(-j);
        if (i == 2) {
            tL_messages_setChatAvailableReactions.available_reactions = new TLRPC.TL_chatReactionsNone();
        } else if (i == 0) {
            tL_messages_setChatAvailableReactions.available_reactions = new TLRPC.TL_chatReactionsAll();
        } else {
            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = new TLRPC.TL_chatReactionsSome();
            tL_messages_setChatAvailableReactions.available_reactions = tL_chatReactionsSome;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                tL_reactionEmoji.emoticon = (String) arrayList.get(i2);
                tL_chatReactionsSome.reactions.add(tL_reactionEmoji);
            }
        }
        messagesController.getConnectionsManager().sendRequest(tL_messages_setChatAvailableReactions, new de7(messagesController, j, tL_messages_setChatAvailableReactions, (byte) 5));
        getNotificationCenter().n(this, ru7.a5);
        getNotificationCenter().n(this, ru7.A1);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
