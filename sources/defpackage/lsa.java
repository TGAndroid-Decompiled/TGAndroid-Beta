package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class lsa implements qv7 {
    public boolean E;
    public final s9d F;
    public boolean f;
    public boolean h;
    public final isa[] n;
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

    public lsa(e eVar) {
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
                eVar.getMessagesController().F1().f(a, new cnc(this) {
                    public final lsa b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        int i2 = 0;
                        lsa lsaVar = this.b;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = lsaVar.y;
                                boolean booleanValue = bool.booleanValue();
                                lsaVar.f = booleanValue;
                                lsaVar.h = true;
                                if (booleanValue) {
                                    int size = arrayList.size();
                                    while (i2 < size) {
                                        ((msa) arrayList.get(i2)).R();
                                        i2++;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList2 = lsaVar.y;
                                boolean booleanValue2 = bool.booleanValue();
                                lsaVar.f = booleanValue2;
                                lsaVar.h = true;
                                if (booleanValue2) {
                                    int size2 = arrayList2.size();
                                    while (i2 < size2) {
                                        ((msa) arrayList2.get(i2)).R();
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
                    eVar.getMessagesController().F1().f(a2, new cnc(this) {
                        public final lsa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(Object obj) {
                            byte b = r2;
                            int i2 = 0;
                            lsa lsaVar = this.b;
                            Boolean bool = (Boolean) obj;
                            switch (b) {
                                case 0:
                                    ArrayList arrayList = lsaVar.y;
                                    boolean booleanValue = bool.booleanValue();
                                    lsaVar.f = booleanValue;
                                    lsaVar.h = true;
                                    if (booleanValue) {
                                        int size = arrayList.size();
                                        while (i2 < size) {
                                            ((msa) arrayList.get(i2)).R();
                                            i2++;
                                        }
                                        return;
                                    }
                                    return;
                                default:
                                    ArrayList arrayList2 = lsaVar.y;
                                    boolean booleanValue2 = bool.booleanValue();
                                    lsaVar.f = booleanValue2;
                                    lsaVar.h = true;
                                    if (booleanValue2) {
                                        int size2 = arrayList2.size();
                                        while (i2 < size2) {
                                            ((msa) arrayList2.get(i2)).R();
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
        } else if (eVar instanceof zs6) {
            this.r = ((zs6) eVar).e;
        } else if (eVar instanceof om3) {
            this.r = eVar.getUserConfig().e();
        }
        if (this.w == 0 && si3.y(this.r) && (N0 = eVar.getMessagesController().N0(-this.r)) != null) {
            long j = N0.migrated_from_chat_id;
            if (j != 0) {
                this.w = -j;
            }
        }
        this.n = new isa[9];
        int i2 = 0;
        while (true) {
            isa[] isaVarArr = this.n;
            if (i2 >= isaVarArr.length) {
                break;
            }
            isaVarArr[i2] = new isa();
            isa isaVar = this.n[i2];
            if (si3.B(this.r)) {
                i = Integer.MIN_VALUE;
            } else {
                i = Integer.MAX_VALUE;
            }
            isaVar.j[0] = i;
            this.n[i2].j[1] = Integer.MAX_VALUE;
            i2++;
        }
        a();
        e eVar2 = this.x;
        if (eVar2 == null) {
            this.F = null;
            return;
        }
        uv7 notificationCenter = eVar2.getNotificationCenter();
        notificationCenter.getClass();
        s9d s9dVar = new s9d(notificationCenter, this);
        s9dVar.b(uv7.Z);
        s9dVar.b(uv7.Y);
        s9dVar.b(1);
        s9dVar.b(uv7.J);
        s9dVar.b(uv7.X);
        s9dVar.b(uv7.v);
        s9dVar.b(uv7.o0);
        s9dVar.b(uv7.V);
        s9dVar.b(uv7.a2);
        s9dVar.b(uv7.C5);
        s9dVar.b(uv7.j3);
        this.F = s9dVar;
    }

    public final void a() {
        e eVar = this.x;
        if (eVar != null) {
            sy6 mediaDataController = eVar.getMediaDataController();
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
            s9d s9dVar = this.F;
            if (s9dVar != null) {
                s9dVar.a();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lsa.didReceivedNotification(int, int, java.lang.Object[]):void");
    }
}
