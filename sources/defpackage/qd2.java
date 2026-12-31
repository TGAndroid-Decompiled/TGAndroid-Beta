package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class qd2 extends e implements ss7 {
    public h79 H;
    public final ArrayList I;
    public iqb a;
    public lqb b;
    public final long c;
    public ArrayList d;
    public FrameLayout e;
    public rb9 f;
    public pd2 h;
    public final ArrayList n;
    public LinearLayout r;
    public int s;
    public byte w;
    public h79 x;
    public h79 y;

    public qd2(Bundle bundle) {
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
        this.simpleActionBar.setTitle(rf6.M0(2131745918, null));
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 27));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n.addAll(getMediaDataController().n);
        xi5 xi5Var = new xi5(context);
        xi5Var.setText(rf6.M0(2131753713, null));
        LinearLayout linearLayout = new LinearLayout(context);
        this.r = linearLayout;
        linearLayout.setOrientation(1);
        this.r.setClickable(true);
        h79 h79Var = new h79(context, null);
        this.x = h79Var;
        h79Var.c(rf6.M0(2131754244, null), false, true);
        h79 h79Var2 = new h79(context, null);
        this.y = h79Var2;
        h79Var2.c(rf6.M0(2131744784, null), false, true);
        h79 h79Var3 = new h79(context, null);
        this.H = h79Var3;
        h79Var3.c(rf6.M0(2131747711, null), false, false);
        this.r.addView(xi5Var, g2i.o(-1, -2));
        this.r.addView(this.x, g2i.o(-1, -2));
        this.r.addView(this.y, g2i.o(-1, -2));
        this.r.addView(this.H, g2i.o(-1, -2));
        ArrayList arrayList = this.I;
        arrayList.clear();
        arrayList.add(this.x);
        arrayList.add(this.y);
        arrayList.add(this.H);
        this.x.setOnClickListener(new View.OnClickListener(this) {
            public final qd2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final qd2 qd2Var = this.b;
                switch (b) {
                    case 0:
                        pm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                qd2 qd2Var2 = qd2Var;
                                switch (b2) {
                                    case 0:
                                        qd2Var2.f0(2, true);
                                        return;
                                    case 1:
                                        qd2Var2.f0(1, true);
                                        return;
                                    default:
                                        qd2Var2.f0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        pm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                qd2 qd2Var2 = qd2Var;
                                switch (b2) {
                                    case 0:
                                        qd2Var2.f0(2, true);
                                        return;
                                    case 1:
                                        qd2Var2.f0(1, true);
                                        return;
                                    default:
                                        qd2Var2.f0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        pm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                qd2 qd2Var2 = qd2Var;
                                switch (b2) {
                                    case 0:
                                        qd2Var2.f0(2, true);
                                        return;
                                    case 1:
                                        qd2Var2.f0(1, true);
                                        return;
                                    default:
                                        qd2Var2.f0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        this.y.setOnClickListener(new View.OnClickListener(this) {
            public final qd2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final qd2 qd2Var = this.b;
                switch (b) {
                    case 0:
                        pm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                qd2 qd2Var2 = qd2Var;
                                switch (b2) {
                                    case 0:
                                        qd2Var2.f0(2, true);
                                        return;
                                    case 1:
                                        qd2Var2.f0(1, true);
                                        return;
                                    default:
                                        qd2Var2.f0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        pm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                qd2 qd2Var2 = qd2Var;
                                switch (b2) {
                                    case 0:
                                        qd2Var2.f0(2, true);
                                        return;
                                    case 1:
                                        qd2Var2.f0(1, true);
                                        return;
                                    default:
                                        qd2Var2.f0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        pm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                qd2 qd2Var2 = qd2Var;
                                switch (b2) {
                                    case 0:
                                        qd2Var2.f0(2, true);
                                        return;
                                    case 1:
                                        qd2Var2.f0(1, true);
                                        return;
                                    default:
                                        qd2Var2.f0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        this.H.setOnClickListener(new View.OnClickListener(this) {
            public final qd2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final qd2 qd2Var = this.b;
                switch (b) {
                    case 0:
                        pm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                qd2 qd2Var2 = qd2Var;
                                switch (b2) {
                                    case 0:
                                        qd2Var2.f0(2, true);
                                        return;
                                    case 1:
                                        qd2Var2.f0(1, true);
                                        return;
                                    default:
                                        qd2Var2.f0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        pm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                qd2 qd2Var2 = qd2Var;
                                switch (b2) {
                                    case 0:
                                        qd2Var2.f0(2, true);
                                        return;
                                    case 1:
                                        qd2Var2.f0(1, true);
                                        return;
                                    default:
                                        qd2Var2.f0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        pm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                qd2 qd2Var2 = qd2Var;
                                switch (b2) {
                                    case 0:
                                        qd2Var2.f0(2, true);
                                        return;
                                    case 1:
                                        qd2Var2.f0(1, true);
                                        return;
                                    default:
                                        qd2Var2.f0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        h79 h79Var4 = this.x;
        int i = ave.X5;
        int v0 = ave.v0(null, i, false);
        int i2 = ave.c6;
        bwe.R(h79Var4, ave.e0(v0, ave.v0(null, i2, false)), bwe.M(i), bwe.M(i2), null);
        bwe.R(this.y, ave.e0(ave.v0(null, i, false), ave.v0(null, i2, false)), bwe.M(i), bwe.M(i2), null);
        bwe.R(this.H, ave.e0(ave.v0(null, i, false), ave.v0(null, i2, false)), bwe.M(i), bwe.M(i2), null);
        f0(this.w, false);
        rb9 rb9Var = new rb9(context, null);
        this.f = rb9Var;
        rb9Var.setLayoutManager(new l86());
        rb9 rb9Var2 = this.f;
        pd2 pd2Var = new pd2((byte) 0, context, this);
        this.h = pd2Var;
        rb9Var2.setAdapter(pd2Var);
        this.f.setOnItemClickListener(new t(this, (byte) 12));
        frameLayout.addView(this.f, g2i.g());
        this.f.z1();
        this.f.setSectionsDrawBackground(true);
        this.e = frameLayout;
        this.fragmentView = frameLayout;
        this.h.f();
        return this.e;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == ws7.e5) {
                ArrayList arrayList = this.n;
                arrayList.clear();
                arrayList.addAll(getMediaDataController().n);
                this.h.f();
            } else if (i == ws7.A1 && ((Long) objArr[0]).longValue() == (-this.c)) {
                fo5 fo5Var = this.parentLayout;
                if (fo5Var != null && fo5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    public final void f0(int i, boolean z) {
        if (this.s != i) {
            this.s = i;
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.I;
                boolean z2 = true;
                if (i2 >= arrayList.size()) {
                    break;
                }
                h79 h79Var = (h79) arrayList.get(i2);
                if (i != i2) {
                    z2 = false;
                }
                h79Var.a(z2, z);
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
                        blb blbVar = (blb) obj;
                        if (blbVar.reaction.equals("👍") || blbVar.reaction.equals("👎")) {
                            this.d.add(blbVar.reaction);
                        }
                    }
                    if (this.d.isEmpty() && arrayList2.size() >= 2) {
                        this.d.add(((blb) arrayList2.get(0)).reaction);
                        this.d.add(((blb) arrayList2.get(1)).reaction);
                    }
                }
                pd2 pd2Var = this.h;
                if (pd2Var != null && z) {
                    pd2Var.p(2, arrayList2.size() + 1);
                }
            } else if (!this.d.isEmpty()) {
                this.d.clear();
                pd2 pd2Var2 = this.h;
                if (pd2Var2 != null && z) {
                    pd2Var2.q(2, arrayList2.size() + 1);
                }
            }
            pd2 pd2Var3 = this.h;
            if (pd2Var3 != null && z) {
                pd2Var3.g(1);
            }
            pd2 pd2Var4 = this.h;
            if (pd2Var4 != null && !z) {
                pd2Var4.f();
            }
        }
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.f;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return eai.a(new q20(this, (byte) 4), ave.X5, ave.A6, ave.t6, ave.c6, ave.U6, ave.v6, ave.j7, ave.Z5, ave.a6, ave.I6, ave.J6, ave.K6, ave.L6);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        gg7 messagesController = getMessagesController();
        long j = this.c;
        iqb O0 = messagesController.O0(Long.valueOf(j));
        this.a = O0;
        if (O0 == null) {
            iqb S = wi7.c0(this.currentAccount).S(j);
            this.a = S;
            if (S != null) {
                getMessagesController().f4(true, this.a);
                if (this.b == null) {
                    lqb J0 = wi7.c0(this.currentAccount).J0(this.c, gd2.T(this.a), new CountDownLatch(1), false, false, 0);
                    this.b = J0;
                    if (J0 == null) {
                        return false;
                    }
                }
            } else {
                return false;
            }
        }
        getNotificationCenter().b(this, ws7.e5);
        getNotificationCenter().b(this, ws7.A1);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        gg7 messagesController = getMessagesController();
        int i = this.s;
        ArrayList arrayList = this.d;
        messagesController.getClass();
        ?? tLMethod = new TLMethod();
        long j = this.c;
        tLMethod.peer = messagesController.n1(-j);
        if (i == 2) {
            tLMethod.available_reactions = new TLObject();
        } else if (i == 0) {
            tLMethod.available_reactions = new TLObject();
        } else {
            ctb ctbVar = new ctb();
            tLMethod.available_reactions = ctbVar;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ?? tLObject = new TLObject();
                tLObject.emoticon = (String) arrayList.get(i2);
                ctbVar.reactions.add(tLObject);
            }
        }
        messagesController.getConnectionsManager().sendRequest(tLMethod, new ec7(messagesController, j, (Object) tLMethod, (byte) 7));
        getNotificationCenter().n(this, ws7.e5);
        getNotificationCenter().n(this, ws7.A1);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
