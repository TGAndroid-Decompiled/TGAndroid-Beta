package defpackage;

import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public class hqb {
    public int A;
    public boolean D;
    public final boolean E;
    public float G;
    public v71 H;
    public h8c J;
    public float K;
    public boolean L;
    public float M;
    public boolean N;
    public float O;
    public float P;
    public rpb Q;
    public View R;
    public int c;
    public TL_stories.StoryItem d;
    public boolean l;
    public boolean m;
    public byte n;
    public boolean o;
    public boolean p;
    public int q;
    public boolean r;
    public long s;
    public float t;
    public boolean v;
    public boolean w;
    public long x;
    public int y;
    public int z;
    public boolean a = true;
    public boolean b = true;
    public float e = 1.0f;
    public float f = 0.0f;
    public float g = 0.0f;
    public float h = 0.0f;
    public float i = 0.0f;
    public float j = 0.0f;
    public boolean k = true;
    public float u = 1.0f;
    public float B = 1.0f;
    public boolean C = false;
    public final RectF F = new RectF();
    public boolean I = false;

    public hqb(h8c h8cVar, boolean z) {
        this.E = z;
        this.J = h8cVar;
    }

    public final boolean a(View view, MotionEvent motionEvent) {
        TLRPC.TL_recentStory tL_recentStory;
        TLRPC.TL_recentStory tL_recentStory2;
        TLRPC.User user;
        TLRPC.TL_recentStory tL_recentStory3;
        boolean z;
        TLRPC.TL_recentStory tL_recentStory4;
        this.R = view;
        upb R1 = pq7.v1(hwc.w0).R1();
        boolean z2 = false;
        if (motionEvent.getAction() == 0) {
            if (this.F.contains(motionEvent.getX(), motionEvent.getY())) {
                int i = (this.x > 0L ? 1 : (this.x == 0L ? 0 : -1));
                int i2 = hwc.w0;
                TLRPC.Chat chat = null;
                if (i > 0) {
                    user = pq7.v1(i2).a2(Long.valueOf(this.x));
                } else {
                    chat = pq7.v1(i2).N0(Long.valueOf(-this.x));
                    user = null;
                }
                if (c(chat, user)) {
                    z = true;
                } else if (this.r) {
                    z = !R1.h.isEmpty();
                } else {
                    int i3 = (this.x > 0L ? 1 : (this.x == 0L ? 0 : -1));
                    int i4 = hwc.w0;
                    if (i3 <= 0 ? pq7.v1(i4).R1().J(this.x) || (chat != null && !chat.stories_unavailable && (tL_recentStory3 = chat.stories_max_id) != null && tL_recentStory3.max_id > 0) : pq7.v1(i4).R1().J(this.x) || (user != null && !user.stories_unavailable && (tL_recentStory4 = user.stories_max_id) != null && tL_recentStory4.max_id > 0)) {
                        z2 = true;
                    }
                    z = z2;
                }
                if (this.x != hwc.h(hwc.w0).n && z) {
                    v71 v71Var = this.H;
                    if (v71Var == null) {
                        this.H = new v71(view, 1.5f, 5.0f);
                    } else {
                        v71Var.a = view;
                    }
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    this.H.c(true);
                    this.N = true;
                    this.O = motionEvent.getX();
                    this.P = motionEvent.getY();
                    if (this.I) {
                        rpb rpbVar = this.Q;
                        if (rpbVar != null) {
                            cn.r(rpbVar);
                        }
                        rpb rpbVar2 = new rpb(this, view, (byte) 11);
                        this.Q = rpbVar2;
                        cn.h3(rpbVar2, ViewConfiguration.getLongPressTimeout());
                    }
                }
                return this.N;
            }
        }
        if (motionEvent.getAction() == 2 && this.N) {
            if (Math.abs(this.O - motionEvent.getX()) > cn.e || Math.abs(this.P - motionEvent.getY()) > cn.e) {
                v71 v71Var2 = this.H;
                if (v71Var2 != null) {
                    v71Var2.a = view;
                    v71Var2.c(false);
                }
                rpb rpbVar3 = this.Q;
                if (rpbVar3 != null) {
                    cn.r(rpbVar3);
                }
                view.getParent().requestDisallowInterceptTouchEvent(false);
                this.N = false;
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            v71 v71Var3 = this.H;
            if (v71Var3 != null) {
                v71Var3.a = view;
                v71Var3.c(false);
            }
            if (this.N && motionEvent.getAction() == 1 && !d(this.x)) {
                pq7 v1 = pq7.v1(hwc.w0);
                upb R12 = v1.R1();
                if (this.r) {
                    f(0L);
                } else if (this.x != hwc.h(hwc.w0).e()) {
                    boolean J = R12.J(this.x);
                    long j = this.x;
                    if (J) {
                        f(j);
                    } else if (j > 0) {
                        TLRPC.User a2 = v1.a2(Long.valueOf(j));
                        if (a2 != null && !a2.stories_unavailable && (tL_recentStory2 = a2.stories_max_id) != null && tL_recentStory2.max_id > 0) {
                            new jqb().a(this.x, view, this);
                        }
                    } else {
                        TLRPC.Chat N0 = v1.N0(Long.valueOf(-j));
                        if (N0 != null && !N0.stories_unavailable && (tL_recentStory = N0.stories_max_id) != null && tL_recentStory.max_id > 0) {
                            new jqb().a(this.x, view, this);
                        }
                    }
                }
            }
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).requestDisallowInterceptTouchEvent(false);
            }
            this.N = false;
            rpb rpbVar4 = this.Q;
            if (rpbVar4 != null) {
                cn.r(rpbVar4);
            }
        }
        return this.N;
    }

    public final float b() {
        v71 v71Var = this.H;
        if (v71Var == null) {
            return 1.0f;
        }
        return v71Var.a(0.08f);
    }

    public boolean c(TLRPC.Chat chat, TLRPC.User user) {
        return false;
    }

    public boolean d(long j) {
        return false;
    }

    public void f(long j) {
        cqb cqbVar;
        e R = LaunchActivity.R();
        if (R != null && this.R != null) {
            R.getOrCreateStoryViewer().getClass();
            ViewParent parent = this.R.getParent();
            if (parent instanceof RecyclerView) {
                cqbVar = cqb.a((uo9) parent);
            } else {
                cqbVar = null;
            }
            R.getOrCreateStoryViewer().H(R.getContext(), j, cqbVar);
        }
    }

    public final void g() {
        this.H = null;
        this.N = false;
    }

    public void e() {
    }
}
