package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class rla implements kp7 {
    public boolean E;
    public final nba F;
    public boolean f;
    public boolean h;
    public final ola[] n;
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

    public rla(e eVar) {
        int i;
        TLRPC.ChatFull O0;
        this.x = eVar;
        if (eVar instanceof j02) {
            j02 j02Var = (j02) eVar;
            long a = j02Var.a();
            this.r = a;
            this.w = j02Var.M();
            this.s = j02Var.c();
            if (a != eVar.getUserConfig().e()) {
                eVar.getMessagesController().G1().f(a, new rfc(this) {
                    public final rla b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        int i2 = 0;
                        rla rlaVar = this.b;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = rlaVar.y;
                                boolean booleanValue = bool.booleanValue();
                                rlaVar.f = booleanValue;
                                rlaVar.h = true;
                                if (booleanValue) {
                                    int size = arrayList.size();
                                    while (i2 < size) {
                                        ((sla) arrayList.get(i2)).Q();
                                        i2++;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList2 = rlaVar.y;
                                boolean booleanValue2 = bool.booleanValue();
                                rlaVar.f = booleanValue2;
                                rlaVar.h = true;
                                if (booleanValue2) {
                                    int size2 = arrayList2.size();
                                    while (i2 < size2) {
                                        ((sla) arrayList2.get(i2)).Q();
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
                    eVar.getMessagesController().G1().f(a2, new rfc(this) {
                        public final rla b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(Object obj) {
                            byte b = r2;
                            int i2 = 0;
                            rla rlaVar = this.b;
                            Boolean bool = (Boolean) obj;
                            switch (b) {
                                case 0:
                                    ArrayList arrayList = rlaVar.y;
                                    boolean booleanValue = bool.booleanValue();
                                    rlaVar.f = booleanValue;
                                    rlaVar.h = true;
                                    if (booleanValue) {
                                        int size = arrayList.size();
                                        while (i2 < size) {
                                            ((sla) arrayList.get(i2)).Q();
                                            i2++;
                                        }
                                        return;
                                    }
                                    return;
                                default:
                                    ArrayList arrayList2 = rlaVar.y;
                                    boolean booleanValue2 = bool.booleanValue();
                                    rlaVar.f = booleanValue2;
                                    rlaVar.h = true;
                                    if (booleanValue2) {
                                        int size2 = arrayList2.size();
                                        while (i2 < size2) {
                                            ((sla) arrayList2.get(i2)).Q();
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
        } else if (eVar instanceof co6) {
            this.r = ((co6) eVar).e;
        } else if (eVar instanceof bl3) {
            this.r = eVar.getUserConfig().e();
        }
        if (this.w == 0 && fh3.y(this.r) && (O0 = eVar.getMessagesController().O0(-this.r)) != null) {
            long j = O0.migrated_from_chat_id;
            if (j != 0) {
                this.w = -j;
            }
        }
        this.n = new ola[9];
        int i2 = 0;
        while (true) {
            ola[] olaVarArr = this.n;
            if (i2 >= olaVarArr.length) {
                break;
            }
            olaVarArr[i2] = new ola();
            ola olaVar = this.n[i2];
            if (fh3.B(this.r)) {
                i = Integer.MIN_VALUE;
            } else {
                i = Integer.MAX_VALUE;
            }
            olaVar.j[0] = i;
            this.n[i2].j[1] = Integer.MAX_VALUE;
            i2++;
        }
        a();
        e eVar2 = this.x;
        if (eVar2 == null) {
            this.F = null;
            return;
        }
        op7 notificationCenter = eVar2.getNotificationCenter();
        notificationCenter.getClass();
        nba nbaVar = new nba(notificationCenter, this);
        nbaVar.b(op7.X);
        nbaVar.b(op7.W);
        nbaVar.b(1);
        nbaVar.b(op7.J);
        nbaVar.b(op7.V);
        nbaVar.b(op7.v);
        nbaVar.b(op7.m0);
        nbaVar.b(op7.T);
        nbaVar.b(op7.Y1);
        nbaVar.b(op7.A5);
        nbaVar.b(op7.h3);
        this.F = nbaVar;
    }

    public final void a() {
        e eVar = this.x;
        if (eVar != null) {
            iu6 mediaDataController = eVar.getMediaDataController();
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
            nba nbaVar = this.F;
            if (nbaVar != null) {
                nbaVar.a();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rla.didReceivedNotification(int, int, java.lang.Object[]):void");
    }
}
