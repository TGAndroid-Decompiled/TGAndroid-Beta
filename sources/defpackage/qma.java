package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class qma implements hq7 {
    public boolean E;
    public final nca F;
    public boolean f;
    public boolean h;
    public final nma[] n;
    public final long r;
    public final long s;
    public long w;
    public final e x;
    public int[] a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public int[] b = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public final int[] c = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public final int[] d = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public final int[] e = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public final ArrayList y = new ArrayList();

    public qma(e eVar) {
        int i;
        TLRPC.ChatFull N0;
        this.x = eVar;
        if (eVar instanceof nz1) {
            nz1 nz1Var = (nz1) eVar;
            long a = nz1Var.a();
            this.r = a;
            this.w = nz1Var.L();
            this.s = nz1Var.c();
            if (a != eVar.getUserConfig().e()) {
                eVar.getMessagesController().F1().f(a, new ngc(this) {
                    public final qma b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        int i2 = 0;
                        qma qmaVar = this.b;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = qmaVar.y;
                                boolean booleanValue = bool.booleanValue();
                                qmaVar.f = booleanValue;
                                qmaVar.h = true;
                                if (booleanValue) {
                                    int size = arrayList.size();
                                    while (i2 < size) {
                                        ((rma) arrayList.get(i2)).P();
                                        i2++;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList2 = qmaVar.y;
                                boolean booleanValue2 = bool.booleanValue();
                                qmaVar.f = booleanValue2;
                                qmaVar.h = true;
                                if (booleanValue2) {
                                    int size2 = arrayList2.size();
                                    while (i2 < size2) {
                                        ((rma) arrayList2.get(i2)).P();
                                        i2++;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
        } else if (eVar instanceof ProfileActivity) {
            ProfileActivity profileActivity = (ProfileActivity) eVar;
            if (profileActivity.h1) {
                this.r = profileActivity.getUserConfig().e();
                this.s = profileActivity.a();
            } else {
                long a2 = profileActivity.a();
                this.r = a2;
                this.s = profileActivity.g1;
                TLRPC.ChatFull chatFull = profileActivity.v2;
                if (chatFull != null) {
                    c(chatFull);
                }
                if (a2 != eVar.getUserConfig().e()) {
                    eVar.getMessagesController().F1().f(a2, new ngc(this) {
                        public final qma b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(Object obj) {
                            byte b = r2;
                            int i2 = 0;
                            qma qmaVar = this.b;
                            Boolean bool = (Boolean) obj;
                            switch (b) {
                                case 0:
                                    ArrayList arrayList = qmaVar.y;
                                    boolean booleanValue = bool.booleanValue();
                                    qmaVar.f = booleanValue;
                                    qmaVar.h = true;
                                    if (booleanValue) {
                                        int size = arrayList.size();
                                        while (i2 < size) {
                                            ((rma) arrayList.get(i2)).P();
                                            i2++;
                                        }
                                        return;
                                    }
                                    return;
                                default:
                                    ArrayList arrayList2 = qmaVar.y;
                                    boolean booleanValue2 = bool.booleanValue();
                                    qmaVar.f = booleanValue2;
                                    qmaVar.h = true;
                                    if (booleanValue2) {
                                        int size2 = arrayList2.size();
                                        while (i2 < size2) {
                                            ((rma) arrayList2.get(i2)).P();
                                            i2++;
                                        }
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                }
            }
        } else if (eVar instanceof lo6) {
            this.r = ((lo6) eVar).e;
        } else if (eVar instanceof gk3) {
            this.r = eVar.getUserConfig().e();
        }
        if (this.w == 0 && ig3.y(this.r) && (N0 = eVar.getMessagesController().N0(-this.r)) != null) {
            long j = N0.migrated_from_chat_id;
            if (j != 0) {
                this.w = -j;
            }
        }
        this.n = new nma[9];
        int i2 = 0;
        while (true) {
            nma[] nmaVarArr = this.n;
            if (i2 >= nmaVarArr.length) {
                break;
            }
            nmaVarArr[i2] = new nma();
            nma nmaVar = this.n[i2];
            if (ig3.B(this.r)) {
                i = Integer.MIN_VALUE;
            } else {
                i = Integer.MAX_VALUE;
            }
            nmaVar.j[0] = i;
            this.n[i2].j[1] = Integer.MAX_VALUE;
            i2++;
        }
        a();
        e eVar2 = this.x;
        if (eVar2 == null) {
            this.F = null;
            return;
        }
        lq7 notificationCenter = eVar2.getNotificationCenter();
        notificationCenter.getClass();
        nca ncaVar = new nca(notificationCenter, this);
        ncaVar.b(lq7.X);
        ncaVar.b(lq7.W);
        ncaVar.b(1);
        ncaVar.b(lq7.J);
        ncaVar.b(lq7.V);
        ncaVar.b(lq7.v);
        ncaVar.b(lq7.m0);
        ncaVar.b(lq7.T);
        ncaVar.b(lq7.Y1);
        ncaVar.b(lq7.A5);
        ncaVar.b(lq7.h3);
        this.F = ncaVar;
    }

    public final void a() {
        e eVar = this.x;
        if (eVar != null) {
            qu6 mediaDataController = eVar.getMediaDataController();
            long j = this.s;
            mediaDataController.g0(this.r, eVar.getClassGuid(), j);
            if (this.w != 0) {
                eVar.getMediaDataController().g0(this.w, eVar.getClassGuid(), this.s);
            }
        }
    }

    public final void b(e eVar) {
        if (eVar == this.x) {
            this.y.clear();
            nca ncaVar = this.F;
            if (ncaVar != null) {
                ncaVar.a();
            }
        }
    }

    public final void c(TLRPC.ChatFull chatFull) {
        e eVar = this.x;
        if (eVar != null && chatFull != null) {
            long j = chatFull.migrated_from_chat_id;
            if (j != 0 && this.w == 0) {
                this.w = -j;
                eVar.getMediaDataController().g0(this.w, eVar.getClassGuid(), this.s);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int r27, int r28, java.lang.Object... r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qma.didReceivedNotification(int, int, java.lang.Object[]):void");
    }
}
