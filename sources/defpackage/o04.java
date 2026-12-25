package defpackage;

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import org.telegram.messenger.a;
import org.telegram.ui.o;
public final class o04 implements ActionMode.Callback {
    public final byte a;
    public Object b;
    public final Object c;

    public o04(r5c r5cVar) {
        this.a = (byte) 1;
        this.c = r5cVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        boolean z;
        uo6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        if (((r5c) this.c).k0 != null && ((String) this.b) != null && !ru9.j0().contains((String) this.b)) {
            z = true;
        } else {
            z = false;
        }
        findItem.setVisible(z);
    }

    @Override
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        qh7 qh7Var;
        CharSequence r;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (((r04) obj).I(menuItem.getItemId())) {
                    actionMode.finish();
                    return true;
                }
                try {
                    return ((ActionMode.Callback) this.b).onActionItemClicked(actionMode, menuItem);
                } catch (Exception unused) {
                    return true;
                }
            default:
                r5c r5cVar = (r5c) obj;
                tsb tsbVar = r5cVar.m0;
                if (r5cVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (r5cVar.w() && r5cVar.a()) {
                            if (!r5cVar.B()) {
                                CharSequence q = r5cVar.q();
                                if (q != null) {
                                    cn.g(q);
                                }
                            }
                            r5cVar.t();
                            r5cVar.e(true);
                            hof hofVar = r5cVar.D;
                            if (hofVar != null) {
                                hofVar.b();
                            }
                        }
                    } else if (itemId == 16908319) {
                        if (!r5cVar.I() && (r = r5cVar.r(r5cVar.W, false)) != null) {
                            r5cVar.u = 0;
                            r5cVar.v = r.length();
                            r5cVar.t();
                            r5cVar.v();
                            cn.r(tsbVar);
                            cn.g3(tsbVar);
                        }
                    } else if (itemId == 3) {
                        if (r5cVar.k0 != null) {
                            String language = uo6.D0().y.getLanguage();
                            yu yuVar = r5cVar.k0;
                            CharSequence q2 = r5cVar.q();
                            tsb tsbVar2 = new tsb(this, (byte) 15);
                            o oVar = yuVar.a;
                            onc.N0(oVar.P, oVar.Q, (String) this.b, language, q2, null, tsbVar2);
                        }
                        r5cVar.t();
                    } else if (itemId == 2131296504) {
                        if (r5cVar.w()) {
                            m5c m5cVar = r5cVar.W;
                            if (m5cVar instanceof dg2) {
                                qh7Var = ((dg2) m5cVar).getMessageObject();
                            } else {
                                qh7Var = null;
                            }
                            if (qh7Var != null && r5cVar.q() != null) {
                                r5cVar.H(r5cVar.u, r5cVar.v, qh7Var);
                                r5cVar.e(true);
                            }
                        }
                        r5cVar.t();
                    } else if (itemId == 16908320) {
                        r5cVar.C();
                        r5cVar.t();
                    } else if (itemId == 16908322) {
                        r5cVar.G();
                        r5cVar.t();
                    } else {
                        r5cVar.e(false);
                    }
                }
                return true;
        }
    }

    @Override
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        switch (this.a) {
            case 0:
                ((r04) this.c).G();
                return ((ActionMode.Callback) this.b).onCreateActionMode(actionMode, menu);
            default:
                menu.add(0, 16908321, 0, 17039361);
                menu.add(0, 2131296504, 1, uo6.M0(2131746004, null));
                menu.add(0, 3, 2, uo6.M0(2131743405, null));
                menu.add(0, 16908320, 3, 17039363);
                menu.add(0, 16908322, 4, 17039371);
                menu.add(0, 16908319, 5, 17039373);
                return true;
        }
    }

    @Override
    public final void onDestroyActionMode(ActionMode actionMode) {
        switch (this.a) {
            case 0:
                ((r04) this.c).F();
                ((ActionMode.Callback) this.b).onDestroyActionMode(actionMode);
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        Context context;
        ClipboardManager clipboardManager;
        boolean z;
        r5c r5cVar;
        m5c m5cVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(2131296504);
                if (findItem != null) {
                    findItem.setVisible(((r5c) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(16908321);
                if (findItem2 != null) {
                    findItem2.setVisible(((r5c) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(16908319);
                if (findItem3 != null && (m5cVar = (r5cVar = (r5c) this.c).W) != null) {
                    CharSequence r = r5cVar.r(m5cVar, false);
                    if (!((r5c) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((r5c) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        r5c r5cVar2 = (r5c) this.c;
                        if (!r5cVar2.Z && (r5cVar2.u > 0 || r5cVar2.v < r.length() - 1)) {
                            findItem3.setVisible(true);
                        } else {
                            findItem3.setVisible(false);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(16908320);
                if (findItem4 != null) {
                    findItem4.setVisible(((r5c) this.c) instanceof ny9);
                }
                MenuItem findItem5 = menu.findItem(16908322);
                if (findItem5 != null) {
                    r5c r5cVar3 = (r5c) this.c;
                    if (r5cVar3 instanceof ny9) {
                        try {
                            q5c q5cVar = r5cVar3.C;
                            if (q5cVar != null) {
                                context = q5cVar.getContext();
                            } else {
                                context = a.b;
                            }
                        } catch (Exception unused) {
                        }
                        if (context != null && (clipboardManager = (ClipboardManager) context.getSystemService("clipboard")) != null) {
                            if (clipboardManager.hasPrimaryClip()) {
                                z = true;
                                findItem5.setVisible(z);
                            }
                        }
                    }
                    z = false;
                    findItem5.setVisible(z);
                }
                r5c r5cVar4 = (r5c) this.c;
                if (r5cVar4.k0 != null && r5cVar4.q() != null) {
                    yef.b(((r5c) this.c).q().toString(), new d5c(this, menu), new d5c(this, menu), false);
                } else {
                    this.b = null;
                    b(menu);
                }
                return true;
        }
    }

    public o04(r04 r04Var, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = r04Var;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}
