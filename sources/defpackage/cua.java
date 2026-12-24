package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class cua implements tw7 {
    public boolean E;
    public final xcd F;
    public boolean f;
    public boolean h;
    public final zta[] n;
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

    public cua(e eVar) {
        int i;
        TLRPC.ChatFull N0;
        this.x = eVar;
        if (eVar instanceof k02) {
            k02 k02Var = (k02) eVar;
            long a = k02Var.a();
            this.r = a;
            this.w = k02Var.M();
            this.s = k02Var.c();
            if (a != eVar.getUserConfig().e()) {
                eVar.getMessagesController().H1().f(a, new cqc(this) {
                    public final cua b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        int i2 = 0;
                        cua cuaVar = this.b;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = cuaVar.y;
                                boolean booleanValue = bool.booleanValue();
                                cuaVar.f = booleanValue;
                                cuaVar.h = true;
                                if (booleanValue) {
                                    int size = arrayList.size();
                                    while (i2 < size) {
                                        ((dua) arrayList.get(i2)).Q();
                                        i2++;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList2 = cuaVar.y;
                                boolean booleanValue2 = bool.booleanValue();
                                cuaVar.f = booleanValue2;
                                cuaVar.h = true;
                                if (booleanValue2) {
                                    int size2 = arrayList2.size();
                                    while (i2 < size2) {
                                        ((dua) arrayList2.get(i2)).Q();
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
                    eVar.getMessagesController().H1().f(a2, new cqc(this) {
                        public final cua b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(Object obj) {
                            byte b = r2;
                            int i2 = 0;
                            cua cuaVar = this.b;
                            Boolean bool = (Boolean) obj;
                            switch (b) {
                                case 0:
                                    ArrayList arrayList = cuaVar.y;
                                    boolean booleanValue = bool.booleanValue();
                                    cuaVar.f = booleanValue;
                                    cuaVar.h = true;
                                    if (booleanValue) {
                                        int size = arrayList.size();
                                        while (i2 < size) {
                                            ((dua) arrayList.get(i2)).Q();
                                            i2++;
                                        }
                                        return;
                                    }
                                    return;
                                default:
                                    ArrayList arrayList2 = cuaVar.y;
                                    boolean booleanValue2 = bool.booleanValue();
                                    cuaVar.f = booleanValue2;
                                    cuaVar.h = true;
                                    if (booleanValue2) {
                                        int size2 = arrayList2.size();
                                        while (i2 < size2) {
                                            ((dua) arrayList2.get(i2)).Q();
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
        } else if (eVar instanceof bu6) {
            this.r = ((bu6) eVar).e;
        } else if (eVar instanceof om3) {
            this.r = eVar.getUserConfig().e();
        }
        if (this.w == 0 && qi3.y(this.r) && (N0 = eVar.getMessagesController().N0(-this.r)) != null) {
            long j = N0.migrated_from_chat_id;
            if (j != 0) {
                this.w = -j;
            }
        }
        this.n = new zta[9];
        int i2 = 0;
        while (true) {
            zta[] ztaVarArr = this.n;
            if (i2 >= ztaVarArr.length) {
                break;
            }
            ztaVarArr[i2] = new zta();
            zta ztaVar = this.n[i2];
            if (qi3.B(this.r)) {
                i = Integer.MIN_VALUE;
            } else {
                i = Integer.MAX_VALUE;
            }
            ztaVar.j[0] = i;
            this.n[i2].j[1] = Integer.MAX_VALUE;
            i2++;
        }
        a();
        e eVar2 = this.x;
        if (eVar2 == null) {
            this.F = null;
            return;
        }
        xw7 notificationCenter = eVar2.getNotificationCenter();
        notificationCenter.getClass();
        xcd xcdVar = new xcd(notificationCenter, this);
        xcdVar.b(xw7.Z);
        xcdVar.b(xw7.Y);
        xcdVar.b(1);
        xcdVar.b(xw7.J);
        xcdVar.b(xw7.X);
        xcdVar.b(xw7.v);
        xcdVar.b(xw7.o0);
        xcdVar.b(xw7.V);
        xcdVar.b(xw7.a2);
        xcdVar.b(xw7.F5);
        xcdVar.b(xw7.m3);
        this.F = xcdVar;
    }

    public final void a() {
        e eVar = this.x;
        if (eVar != null) {
            uz6 mediaDataController = eVar.getMediaDataController();
            long j = this.s;
            mediaDataController.h0(this.r, eVar.getClassGuid(), j);
            if (this.w != 0) {
                eVar.getMediaDataController().h0(this.w, eVar.getClassGuid(), this.s);
            }
        }
    }

    public final void b(e eVar) {
        if (eVar == this.x) {
            this.y.clear();
            xcd xcdVar = this.F;
            if (xcdVar != null) {
                xcdVar.a();
            }
        }
    }

    public final void c(TLRPC.ChatFull chatFull) {
        e eVar = this.x;
        if (eVar != null && chatFull != null) {
            long j = chatFull.migrated_from_chat_id;
            if (j != 0 && this.w == 0) {
                this.w = -j;
                eVar.getMediaDataController().h0(this.w, eVar.getClassGuid(), this.s);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int r27, int r28, java.lang.Object... r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cua.didReceivedNotification(int, int, java.lang.Object[]):void");
    }
}
