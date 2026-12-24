package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class s1b implements f38 {
    public boolean H;
    public final qra I;
    public boolean f;
    public boolean h;
    public final p1b[] n;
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

    public s1b(e eVar) {
        int i;
        TLRPC.ChatFull O0;
        this.x = eVar;
        if (eVar instanceof q22) {
            q22 q22Var = (q22) eVar;
            long a = q22Var.a();
            this.r = a;
            this.w = q22Var.R();
            this.s = q22Var.c();
            if (a != eVar.getUserConfig().e()) {
                eVar.getMessagesController().I1().f(a, new kyc(this) {
                    public final s1b b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        int i2 = 0;
                        s1b s1bVar = this.b;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = s1bVar.y;
                                boolean booleanValue = bool.booleanValue();
                                s1bVar.f = booleanValue;
                                s1bVar.h = true;
                                if (booleanValue) {
                                    int size = arrayList.size();
                                    while (i2 < size) {
                                        ((t1b) arrayList.get(i2)).W();
                                        i2++;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList2 = s1bVar.y;
                                boolean booleanValue2 = bool.booleanValue();
                                s1bVar.f = booleanValue2;
                                s1bVar.h = true;
                                if (booleanValue2) {
                                    int size2 = arrayList2.size();
                                    while (i2 < size2) {
                                        ((t1b) arrayList2.get(i2)).W();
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
            if (profileActivity.k1) {
                this.r = profileActivity.getUserConfig().e();
                this.s = profileActivity.a();
            } else {
                long a2 = profileActivity.a();
                this.r = a2;
                this.s = profileActivity.j1;
                TLRPC.ChatFull chatFull = profileActivity.y2;
                if (chatFull != null) {
                    c(chatFull);
                }
                if (a2 != eVar.getUserConfig().e()) {
                    eVar.getMessagesController().I1().f(a2, new kyc(this) {
                        public final s1b b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(Object obj) {
                            byte b = r2;
                            int i2 = 0;
                            s1b s1bVar = this.b;
                            Boolean bool = (Boolean) obj;
                            switch (b) {
                                case 0:
                                    ArrayList arrayList = s1bVar.y;
                                    boolean booleanValue = bool.booleanValue();
                                    s1bVar.f = booleanValue;
                                    s1bVar.h = true;
                                    if (booleanValue) {
                                        int size = arrayList.size();
                                        while (i2 < size) {
                                            ((t1b) arrayList.get(i2)).W();
                                            i2++;
                                        }
                                        return;
                                    }
                                    return;
                                default:
                                    ArrayList arrayList2 = s1bVar.y;
                                    boolean booleanValue2 = bool.booleanValue();
                                    s1bVar.f = booleanValue2;
                                    s1bVar.h = true;
                                    if (booleanValue2) {
                                        int size2 = arrayList2.size();
                                        while (i2 < size2) {
                                            ((t1b) arrayList2.get(i2)).W();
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
        } else if (eVar instanceof f07) {
            this.r = ((f07) eVar).e;
        } else if (eVar instanceof gq3) {
            this.r = eVar.getUserConfig().e();
        }
        if (this.w == 0 && km3.y(this.r) && (O0 = eVar.getMessagesController().O0(-this.r)) != null) {
            long j = O0.migrated_from_chat_id;
            if (j != 0) {
                this.w = -j;
            }
        }
        this.n = new p1b[9];
        int i2 = 0;
        while (true) {
            p1b[] p1bVarArr = this.n;
            if (i2 >= p1bVarArr.length) {
                break;
            }
            p1bVarArr[i2] = new p1b();
            p1b p1bVar = this.n[i2];
            if (km3.B(this.r)) {
                i = Integer.MIN_VALUE;
            } else {
                i = Integer.MAX_VALUE;
            }
            p1bVar.j[0] = i;
            this.n[i2].j[1] = Integer.MAX_VALUE;
            i2++;
        }
        a();
        e eVar2 = this.x;
        if (eVar2 == null) {
            this.I = null;
            return;
        }
        j38 notificationCenter = eVar2.getNotificationCenter();
        notificationCenter.getClass();
        qra qraVar = new qra(notificationCenter, this);
        qraVar.b(j38.Z);
        qraVar.b(j38.Y);
        qraVar.b(1);
        qraVar.b(j38.J);
        qraVar.b(j38.X);
        qraVar.b(j38.v);
        qraVar.b(j38.o0);
        qraVar.b(j38.V);
        qraVar.b(j38.a2);
        qraVar.b(j38.G5);
        qraVar.b(j38.m3);
        this.I = qraVar;
    }

    public final void a() {
        e eVar = this.x;
        if (eVar != null) {
            x57 mediaDataController = eVar.getMediaDataController();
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
            qra qraVar = this.I;
            if (qraVar != null) {
                qraVar.a();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s1b.didReceivedNotification(int, int, java.lang.Object[]):void");
    }
}
