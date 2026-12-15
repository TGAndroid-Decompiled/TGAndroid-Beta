package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class isa implements nv7 {
    public boolean E;
    public final o9d F;
    public boolean f;
    public boolean h;
    public final fsa[] n;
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

    public isa(e eVar) {
        int i;
        TLRPC.ChatFull N0;
        this.x = eVar;
        if (eVar instanceof r02) {
            r02 r02Var = (r02) eVar;
            long a = r02Var.a();
            this.r = a;
            this.w = r02Var.N();
            this.s = r02Var.c();
            if (a != eVar.getUserConfig().e()) {
                eVar.getMessagesController().F1().f(a, new xmc(this) {
                    public final isa b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        int i2 = 0;
                        isa isaVar = this.b;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = isaVar.y;
                                boolean booleanValue = bool.booleanValue();
                                isaVar.f = booleanValue;
                                isaVar.h = true;
                                if (booleanValue) {
                                    int size = arrayList.size();
                                    while (i2 < size) {
                                        ((jsa) arrayList.get(i2)).R();
                                        i2++;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList2 = isaVar.y;
                                boolean booleanValue2 = bool.booleanValue();
                                isaVar.f = booleanValue2;
                                isaVar.h = true;
                                if (booleanValue2) {
                                    int size2 = arrayList2.size();
                                    while (i2 < size2) {
                                        ((jsa) arrayList2.get(i2)).R();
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
                    eVar.getMessagesController().F1().f(a2, new xmc(this) {
                        public final isa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(Object obj) {
                            byte b = r2;
                            int i2 = 0;
                            isa isaVar = this.b;
                            Boolean bool = (Boolean) obj;
                            switch (b) {
                                case 0:
                                    ArrayList arrayList = isaVar.y;
                                    boolean booleanValue = bool.booleanValue();
                                    isaVar.f = booleanValue;
                                    isaVar.h = true;
                                    if (booleanValue) {
                                        int size = arrayList.size();
                                        while (i2 < size) {
                                            ((jsa) arrayList.get(i2)).R();
                                            i2++;
                                        }
                                        return;
                                    }
                                    return;
                                default:
                                    ArrayList arrayList2 = isaVar.y;
                                    boolean booleanValue2 = bool.booleanValue();
                                    isaVar.f = booleanValue2;
                                    isaVar.h = true;
                                    if (booleanValue2) {
                                        int size2 = arrayList2.size();
                                        while (i2 < size2) {
                                            ((jsa) arrayList2.get(i2)).R();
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
        } else if (eVar instanceof ws6) {
            this.r = ((ws6) eVar).e;
        } else if (eVar instanceof om3) {
            this.r = eVar.getUserConfig().e();
        }
        if (this.w == 0 && si3.y(this.r) && (N0 = eVar.getMessagesController().N0(-this.r)) != null) {
            long j = N0.migrated_from_chat_id;
            if (j != 0) {
                this.w = -j;
            }
        }
        this.n = new fsa[9];
        int i2 = 0;
        while (true) {
            fsa[] fsaVarArr = this.n;
            if (i2 >= fsaVarArr.length) {
                break;
            }
            fsaVarArr[i2] = new fsa();
            fsa fsaVar = this.n[i2];
            if (si3.B(this.r)) {
                i = Integer.MIN_VALUE;
            } else {
                i = Integer.MAX_VALUE;
            }
            fsaVar.j[0] = i;
            this.n[i2].j[1] = Integer.MAX_VALUE;
            i2++;
        }
        a();
        e eVar2 = this.x;
        if (eVar2 == null) {
            this.F = null;
            return;
        }
        rv7 notificationCenter = eVar2.getNotificationCenter();
        notificationCenter.getClass();
        o9d o9dVar = new o9d(notificationCenter, this);
        o9dVar.b(rv7.Z);
        o9dVar.b(rv7.Y);
        o9dVar.b(1);
        o9dVar.b(rv7.J);
        o9dVar.b(rv7.X);
        o9dVar.b(rv7.v);
        o9dVar.b(rv7.o0);
        o9dVar.b(rv7.V);
        o9dVar.b(rv7.a2);
        o9dVar.b(rv7.C5);
        o9dVar.b(rv7.j3);
        this.F = o9dVar;
    }

    public final void a() {
        e eVar = this.x;
        if (eVar != null) {
            py6 mediaDataController = eVar.getMediaDataController();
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
            o9d o9dVar = this.F;
            if (o9dVar != null) {
                o9dVar.a();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.isa.didReceivedNotification(int, int, java.lang.Object[]):void");
    }
}
