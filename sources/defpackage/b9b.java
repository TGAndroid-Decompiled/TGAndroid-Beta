package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
public final class b9b implements afb {
    public final rb9 a;
    public final nw8 b;
    public final int[] c;
    public final boolean d;
    public a9b e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public int s;

    public b9b(rb9 rb9Var, boolean z) {
        this.c = new int[2];
        this.a = rb9Var;
        this.d = z;
        this.b = null;
    }

    public static b9b a(rb9 rb9Var) {
        return new b9b(rb9Var, false);
    }

    public final void b(bfb bfbVar) {
        View view = bfbVar.g;
        if (view == null) {
            return;
        }
        if (view instanceof z8b) {
            int[] iArr = this.c;
            ((z8b) view).b(iArr);
            bfbVar.h = iArr[0];
            bfbVar.i = iArr[1] - this.s;
        } else if (view instanceof mn0) {
            bfbVar.h = ((mn0) view).i3;
            bfbVar.i = (view.getMeasuredHeight() - bfbVar.g.getPaddingBottom()) - this.s;
        } else {
            bfbVar.h = view.getPaddingTop();
            bfbVar.i = (bfbVar.g.getMeasuredHeight() - bfbVar.g.getPaddingBottom()) - this.s;
        }
    }

    @Override
    public final void c(boolean z) {
        a9b a9bVar = this.e;
        if (a9bVar != null) {
            a9bVar.c(z);
        }
    }

    @Override
    public final boolean g(long j, int i, int i2, int i3, bfb bfbVar) {
        ji3 ji3Var;
        ViewGroup viewGroup;
        boolean z;
        yeb yebVar = null;
        bfbVar.a = null;
        bfbVar.b = null;
        bfbVar.c = null;
        bfbVar.e = null;
        rb9 rb9Var = this.a;
        if (rb9Var != null && (rb9Var.getParent() instanceof ji3)) {
            ji3Var = (ji3) rb9Var.getParent();
        } else {
            ji3Var = null;
        }
        if (ji3Var != null && !ji3Var.g()) {
            viewGroup = ji3Var.r;
        } else {
            viewGroup = rb9Var;
        }
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        }
        if (viewGroup != null) {
            int i4 = 0;
            while (i4 < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i4);
                if (childAt instanceof ii3) {
                    ii3 ii3Var = (ii3) childAt;
                    if (ii3Var.I == j) {
                        bfbVar.a = childAt;
                        bfbVar.b = ii3Var.r;
                        bfbVar.m = ii3Var.S;
                        bfbVar.d = ii3Var.V;
                        ji3 ji3Var2 = (ji3) ii3Var.getParent().getParent();
                        bfbVar.g = ji3Var2;
                        bfbVar.i = 0.0f;
                        bfbVar.h = 0.0f;
                        bfbVar.k = 1.0f;
                        if (ii3Var.K && ji3Var2.g()) {
                            bfbVar.f = new uv9(new Path(), (byte) 29);
                            return true;
                        }
                        bfbVar.f = yebVar;
                        return true;
                    }
                } else if (childAt instanceof hh3) {
                    hh3 hh3Var = (hh3) childAt;
                    ImageReceiver imageReceiver = hh3Var.c2;
                    k82 k82Var = hh3Var.x0;
                    int i5 = (hh3Var.getDialogId() > j ? 1 : (hh3Var.getDialogId() == j ? 0 : -1));
                    boolean z2 = this.d;
                    if ((i5 == 0 && !z2) || (z2 && hh3Var.R())) {
                        bfbVar.a = childAt;
                        bfbVar.m = k82Var;
                        bfbVar.b = imageReceiver;
                        bfbVar.g = (View) hh3Var.getParent();
                        if (z2) {
                            bfbVar.l = imageReceiver;
                            boolean z3 = k82Var.w;
                        }
                        bfbVar.k = 1.0f;
                        b(bfbVar);
                        return true;
                    }
                } else if (childAt instanceof hc2) {
                    hc2 hc2Var = (hc2) childAt;
                    if (hc2Var.getMessageObject().j1() == i) {
                        bfbVar.a = childAt;
                        if (i3 != 1 && i3 != 2) {
                            bfbVar.c = hc2Var.b8;
                        } else {
                            bfbVar.c = hc2Var.getPhotoImage();
                        }
                        bfbVar.g = (View) hc2Var.getParent();
                        bfbVar.k = 1.0f;
                        b(bfbVar);
                        return true;
                    }
                } else if (childAt instanceof wl1) {
                    wl1 wl1Var = (wl1) childAt;
                    if (wl1Var.getMessageObject().j1() == i) {
                        bfbVar.a = childAt;
                        if (wl1Var.getMessageObject().k.media.storyItem.noforwards) {
                            bfbVar.b = wl1Var.getPhotoImage();
                        } else {
                            bfbVar.c = wl1Var.getPhotoImage();
                        }
                        bfbVar.g = (View) wl1Var.getParent();
                        bfbVar.k = 1.0f;
                        b(bfbVar);
                        return true;
                    }
                } else if ((childAt instanceof wla) && rb9Var != null) {
                    wla wlaVar = (wla) childAt;
                    z77 messageObject = wlaVar.getMessageObject();
                    if ((wlaVar.getStyle() == 1 && i2 == 0) || (messageObject != null && messageObject.K4() && messageObject.j1() == i2 && messageObject.l.dialogId == j)) {
                        ya9 fastScroll = rb9Var.getFastScroll();
                        int[] iArr = new int[2];
                        if (fastScroll != null) {
                            fastScroll.getLocationInWindow(iArr);
                        }
                        bfbVar.a = childAt;
                        bfbVar.c = wlaVar.c;
                        bfbVar.e = new da8(wlaVar, fastScroll, iArr, (byte) 15);
                        bfbVar.g = (View) wlaVar.getParent();
                        bfbVar.k = 1.0f;
                        b(bfbVar);
                        return true;
                    }
                } else if (childAt instanceof whf) {
                    whf whfVar = (whf) childAt;
                    if (whfVar.getDialogId() == j) {
                        jd0 jd0Var = whfVar.a;
                        bfbVar.a = jd0Var;
                        bfbVar.m = whfVar.a0;
                        bfbVar.b = jd0Var.getImageReceiver();
                        bfbVar.g = (View) whfVar.getParent();
                        bfbVar.k = 1.0f;
                        b(bfbVar);
                        return true;
                    }
                } else if (childAt instanceof d89) {
                    d89 d89Var = (d89) childAt;
                    wf0 wf0Var = d89Var.h;
                    if (d89Var.H != j) {
                        continue;
                    } else {
                        if (wf0Var != null && wf0Var.getImageReceiver() != null && wf0Var.getImageReceiver().W != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (d89Var.n == i2 && z) {
                            bfbVar.a = wf0Var;
                            bfbVar.c = wf0Var.getImageReceiver();
                            bfbVar.g = (View) d89Var.getParent();
                            float alphaInternal = d89Var.getAlphaInternal() * d89Var.getAlpha();
                            bfbVar.k = alphaInternal;
                            if (alphaInternal < 1.0f) {
                                Paint paint = new Paint(1);
                                bfbVar.j = paint;
                                paint.setColor(ave.u0(ave.b5, d89Var.getResourcesProvider()));
                            }
                            b(bfbVar);
                            return true;
                        } else if (!z) {
                            c89 c89Var = d89Var.c;
                            bfbVar.a = c89Var;
                            bfbVar.m = d89Var.I;
                            bfbVar.b = c89Var.getImageReceiver();
                            bfbVar.g = (View) d89Var.getParent();
                            float alphaInternal2 = d89Var.getAlphaInternal() * d89Var.getAlpha();
                            bfbVar.k = alphaInternal2;
                            if (alphaInternal2 < 1.0f) {
                                Paint paint2 = new Paint(1);
                                bfbVar.j = paint2;
                                paint2.setColor(ave.u0(ave.b5, d89Var.getResourcesProvider()));
                            }
                            b(bfbVar);
                            return true;
                        }
                    }
                } else if (childAt instanceof f09) {
                    f09 f09Var = (f09) childAt;
                    if (f09Var.getDialogId() == j) {
                        bfbVar.a = f09Var;
                        bfbVar.m = f09Var.y0;
                        bfbVar.b = f09Var.n;
                        bfbVar.g = (View) f09Var.getParent();
                        bfbVar.k = 1.0f;
                        b(bfbVar);
                        return true;
                    }
                } else if (childAt instanceof u4b) {
                    u4b u4bVar = (u4b) childAt;
                    if (u4bVar.getPostInfo().b() == i2) {
                        bfbVar.a = u4bVar.getImageView();
                        bfbVar.m = u4bVar.getStoryAvatarParams();
                        bfbVar.c = u4bVar.getImageView().getImageReceiver();
                        bfbVar.g = (View) u4bVar.getParent();
                        bfbVar.k = 1.0f;
                        b(bfbVar);
                        return true;
                    }
                } else if (childAt instanceof nn6) {
                    nn6 nn6Var = (nn6) childAt;
                    if (nn6Var.getStoryItem() != null && nn6Var.getStoryItem().dialogId == j && nn6Var.getStoryItem().messageId == i) {
                        bfbVar.a = nn6Var.getAvatarImageView();
                        bfbVar.m = nn6Var.getStoryAvatarParams();
                        bfbVar.b = nn6Var.getAvatarImageView().getImageReceiver();
                        bfbVar.g = (View) nn6Var.getParent();
                        bfbVar.k = 1.0f;
                        b(bfbVar);
                        return true;
                    }
                } else {
                    continue;
                }
                i4++;
                yebVar = null;
            }
        }
        return false;
    }

    @Override
    public final void z(long j, int i, hb8 hb8Var) {
        ArrayList arrayList;
        int i2 = 0;
        rb9 rb9Var = this.a;
        if (rb9Var != null) {
            if (rb9Var.getParent() instanceof ji3) {
                ji3 ji3Var = (ji3) rb9Var.getParent();
                if (ji3Var.k(j)) {
                    ji3Var.f0.add(hb8Var);
                    return;
                } else {
                    hb8Var.run();
                    return;
                }
            } else if (rb9Var.getParent() instanceof u7a) {
                u7a u7aVar = (u7a) rb9Var.getParent();
                jg4 jg4Var = u7aVar.y;
                st stVar = u7aVar.x;
                if (stVar != null && (arrayList = (ArrayList) stVar.d) != null && jg4Var != null) {
                    while (true) {
                        if (i2 < arrayList.size()) {
                            o7a o7aVar = (o7a) arrayList.get(i2);
                            if (o7aVar != null) {
                                o0d o0dVar = o7aVar.c;
                                if (o0dVar instanceof r0d) {
                                    r0d r0dVar = (r0d) o0dVar;
                                    if (r0dVar.story != null && nth.n(r0dVar.peer_id) == j && r0dVar.story.id == i) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i2++;
                        } else {
                            i2 = -1;
                            break;
                        }
                    }
                    if (i2 >= 0) {
                        int K0 = jg4Var.K0();
                        int M0 = jg4Var.M0();
                        if (i2 < K0 || i2 > M0) {
                            jg4Var.g1(i2, pm.M(60.0f));
                            rb9Var.post(hb8Var);
                            return;
                        }
                    }
                }
                hb8Var.run();
                return;
            }
        }
        if (this.d) {
            t8b S1 = gg7.w1(zhf.w0).S1();
            ArrayList arrayList2 = S1.h;
            S1.u(arrayList2);
            Collections.sort(arrayList2, S1.J);
            ws7.f(S1.a).k(ws7.E5, new Object[0]);
        }
        hb8Var.run();
    }

    public b9b(nw8 nw8Var) {
        this.c = new int[2];
        this.b = nw8Var;
        this.a = null;
    }
}
