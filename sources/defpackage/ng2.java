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
public final class ng2 extends e implements r18 {
    public ii9 H;
    public final ArrayList I;
    public TLRPC.Chat a;
    public TLRPC.ChatFull b;
    public final long c;
    public ArrayList d;
    public FrameLayout e;
    public bn9 f;
    public mg2 h;
    public final ArrayList n;
    public LinearLayout r;
    public int s;
    public byte w;
    public ii9 x;
    public ii9 y;

    public ng2(Bundle bundle) {
        super(bundle);
        this.d = new ArrayList();
        this.n = new ArrayList();
        this.s = -1;
        this.I = new ArrayList();
        this.c = bundle.getLong("chat_id", 0L);
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(on6.M0(2131745993, null));
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 27));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n.addAll(getMediaDataController().n);
        qq5 qq5Var = new qq5(context);
        qq5Var.setText(on6.M0(2131753745, null));
        LinearLayout linearLayout = new LinearLayout(context);
        this.r = linearLayout;
        linearLayout.setOrientation(1);
        this.r.setClickable(true);
        ii9 ii9Var = new ii9(context, null);
        this.x = ii9Var;
        ii9Var.c(on6.M0(2131754276, null), false, true);
        ii9 ii9Var2 = new ii9(context, null);
        this.y = ii9Var2;
        ii9Var2.c(on6.M0(2131744890, null), false, true);
        ii9 ii9Var3 = new ii9(context, null);
        this.H = ii9Var3;
        ii9Var3.c(on6.M0(2131747785, null), false, false);
        this.r.addView(qq5Var, zdf.o(-1, -2));
        this.r.addView(this.x, zdf.o(-1, -2));
        this.r.addView(this.y, zdf.o(-1, -2));
        this.r.addView(this.H, zdf.o(-1, -2));
        ArrayList arrayList = this.I;
        arrayList.clear();
        arrayList.add(this.x);
        arrayList.add(this.y);
        arrayList.add(this.H);
        this.x.setOnClickListener(new View.OnClickListener(this) {
            public final ng2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final ng2 ng2Var = this.b;
                switch (b) {
                    case 0:
                        cm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ng2 ng2Var2 = ng2Var;
                                switch (b2) {
                                    case 0:
                                        ng2Var2.h0(2, true);
                                        return;
                                    case 1:
                                        ng2Var2.h0(1, true);
                                        return;
                                    default:
                                        ng2Var2.h0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        cm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ng2 ng2Var2 = ng2Var;
                                switch (b2) {
                                    case 0:
                                        ng2Var2.h0(2, true);
                                        return;
                                    case 1:
                                        ng2Var2.h0(1, true);
                                        return;
                                    default:
                                        ng2Var2.h0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        cm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ng2 ng2Var2 = ng2Var;
                                switch (b2) {
                                    case 0:
                                        ng2Var2.h0(2, true);
                                        return;
                                    case 1:
                                        ng2Var2.h0(1, true);
                                        return;
                                    default:
                                        ng2Var2.h0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        this.y.setOnClickListener(new View.OnClickListener(this) {
            public final ng2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final ng2 ng2Var = this.b;
                switch (b) {
                    case 0:
                        cm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ng2 ng2Var2 = ng2Var;
                                switch (b2) {
                                    case 0:
                                        ng2Var2.h0(2, true);
                                        return;
                                    case 1:
                                        ng2Var2.h0(1, true);
                                        return;
                                    default:
                                        ng2Var2.h0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        cm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ng2 ng2Var2 = ng2Var;
                                switch (b2) {
                                    case 0:
                                        ng2Var2.h0(2, true);
                                        return;
                                    case 1:
                                        ng2Var2.h0(1, true);
                                        return;
                                    default:
                                        ng2Var2.h0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        cm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ng2 ng2Var2 = ng2Var;
                                switch (b2) {
                                    case 0:
                                        ng2Var2.h0(2, true);
                                        return;
                                    case 1:
                                        ng2Var2.h0(1, true);
                                        return;
                                    default:
                                        ng2Var2.h0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        this.H.setOnClickListener(new View.OnClickListener(this) {
            public final ng2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final ng2 ng2Var = this.b;
                switch (b) {
                    case 0:
                        cm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ng2 ng2Var2 = ng2Var;
                                switch (b2) {
                                    case 0:
                                        ng2Var2.h0(2, true);
                                        return;
                                    case 1:
                                        ng2Var2.h0(1, true);
                                        return;
                                    default:
                                        ng2Var2.h0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        cm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ng2 ng2Var2 = ng2Var;
                                switch (b2) {
                                    case 0:
                                        ng2Var2.h0(2, true);
                                        return;
                                    case 1:
                                        ng2Var2.h0(1, true);
                                        return;
                                    default:
                                        ng2Var2.h0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        cm.f3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ng2 ng2Var2 = ng2Var;
                                switch (b2) {
                                    case 0:
                                        ng2Var2.h0(2, true);
                                        return;
                                    case 1:
                                        ng2Var2.h0(1, true);
                                        return;
                                    default:
                                        ng2Var2.h0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        ii9 ii9Var4 = this.x;
        int i = j6c.X5;
        int v0 = j6c.v0(null, i, false);
        int i2 = j6c.c6;
        m7c.R(ii9Var4, j6c.d0(v0, j6c.v0(null, i2, false)), m7c.M(i), m7c.M(i2), null);
        m7c.R(this.y, j6c.d0(j6c.v0(null, i, false), j6c.v0(null, i2, false)), m7c.M(i), m7c.M(i2), null);
        m7c.R(this.H, j6c.d0(j6c.v0(null, i, false), j6c.v0(null, i2, false)), m7c.M(i), m7c.M(i2), null);
        h0(this.w, false);
        bn9 bn9Var = new bn9(context, null);
        this.f = bn9Var;
        bn9Var.setLayoutManager(new ug6());
        bn9 bn9Var2 = this.f;
        mg2 mg2Var = new mg2(this, context);
        this.h = mg2Var;
        bn9Var2.setAdapter(mg2Var);
        this.f.setOnItemClickListener(new t(this, (byte) 11));
        frameLayout.addView(this.f, zdf.g());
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
            if (i == v18.a5) {
                ArrayList arrayList = this.n;
                arrayList.clear();
                arrayList.addAll(getMediaDataController().n);
                this.h.f();
            } else if (i == v18.A1 && ((Long) objArr[0]).longValue() == (-this.c)) {
                aw5 aw5Var = this.parentLayout;
                if (aw5Var != null && aw5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.f;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return dlf.a(new l20(this, (byte) 4), j6c.X5, j6c.A6, j6c.t6, j6c.c6, j6c.U6, j6c.v6, j6c.j7, j6c.Z5, j6c.a6, j6c.I6, j6c.J6, j6c.K6, j6c.L6);
    }

    public final void h0(int i, boolean z) {
        if (this.s != i) {
            this.s = i;
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.I;
                boolean z2 = true;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ii9 ii9Var = (ii9) arrayList.get(i2);
                if (i != i2) {
                    z2 = false;
                }
                ii9Var.a(z2, z);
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
                mg2 mg2Var = this.h;
                if (mg2Var != null && z) {
                    mg2Var.p(2, arrayList2.size() + 1);
                }
            } else if (!this.d.isEmpty()) {
                this.d.clear();
                mg2 mg2Var2 = this.h;
                if (mg2Var2 != null && z) {
                    mg2Var2.q(2, arrayList2.size() + 1);
                }
            }
            mg2 mg2Var3 = this.h;
            if (mg2Var3 != null && z) {
                mg2Var3.g(1);
            }
            mg2 mg2Var4 = this.h;
            if (mg2Var4 != null && !z) {
                mg2Var4.f();
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        ep7 messagesController = getMessagesController();
        long j = this.c;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        this.a = M0;
        if (M0 == null) {
            TLRPC.Chat Q = sr7.a0(this.currentAccount).Q(j);
            this.a = Q;
            if (Q != null) {
                getMessagesController().b4(this.a, true);
                if (this.b == null) {
                    TLRPC.ChatFull H0 = sr7.a0(this.currentAccount).H0(this.c, dg2.T(this.a), new CountDownLatch(1), false, false, 0);
                    this.b = H0;
                    if (H0 == null) {
                        return false;
                    }
                }
            } else {
                return false;
            }
        }
        getNotificationCenter().b(this, v18.a5);
        getNotificationCenter().b(this, v18.A1);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ep7 messagesController = getMessagesController();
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
        messagesController.getConnectionsManager().sendRequest(tL_messages_setChatAvailableReactions, new vk7(messagesController, j, tL_messages_setChatAvailableReactions, (byte) 5));
        getNotificationCenter().n(this, v18.a5);
        getNotificationCenter().n(this, v18.A1);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
