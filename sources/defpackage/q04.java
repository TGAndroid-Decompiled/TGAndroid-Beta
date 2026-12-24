package defpackage;

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import org.telegram.messenger.a;
import org.telegram.ui.o;
public final class q04 implements ActionMode.Callback {
    public final byte a;
    public Object b;
    public final Object c;

    public q04(y6c y6cVar) {
        this.a = (byte) 1;
        this.c = y6cVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        boolean z;
        xo6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        if (((y6c) this.c).k0 != null && ((String) this.b) != null && !rv9.j0().contains((String) this.b)) {
            z = true;
        } else {
            z = false;
        }
        findItem.setVisible(z);
    }

    @Override
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        fi7 fi7Var;
        CharSequence r;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (((t04) obj).I(menuItem.getItemId())) {
                    actionMode.finish();
                    return true;
                }
                try {
                    return ((ActionMode.Callback) this.b).onActionItemClicked(actionMode, menuItem);
                } catch (Exception unused) {
                    return true;
                }
            default:
                y6c y6cVar = (y6c) obj;
                vub vubVar = y6cVar.m0;
                if (y6cVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (y6cVar.w() && y6cVar.a()) {
                            if (!y6cVar.B()) {
                                CharSequence q = y6cVar.q();
                                if (q != null) {
                                    cn.g(q);
                                }
                            }
                            y6cVar.t();
                            y6cVar.e(true);
                            npf npfVar = y6cVar.D;
                            if (npfVar != null) {
                                npfVar.b();
                            }
                        }
                    } else if (itemId == 16908319) {
                        if (!y6cVar.I() && (r = y6cVar.r(y6cVar.W, false)) != null) {
                            y6cVar.u = 0;
                            y6cVar.v = r.length();
                            y6cVar.t();
                            y6cVar.v();
                            cn.r(vubVar);
                            cn.g3(vubVar);
                        }
                    } else if (itemId == 3) {
                        if (y6cVar.k0 != null) {
                            String language = xo6.D0().y.getLanguage();
                            yu yuVar = y6cVar.k0;
                            CharSequence q2 = y6cVar.q();
                            vub vubVar2 = new vub(this, (byte) 13);
                            o oVar = yuVar.a;
                            voc.N0(oVar.P, oVar.Q, (String) this.b, language, q2, null, vubVar2);
                        }
                        y6cVar.t();
                    } else if (itemId == 2131296504) {
                        if (y6cVar.w()) {
                            t6c t6cVar = y6cVar.W;
                            if (t6cVar instanceof eg2) {
                                fi7Var = ((eg2) t6cVar).getMessageObject();
                            } else {
                                fi7Var = null;
                            }
                            if (fi7Var != null && y6cVar.q() != null) {
                                y6cVar.H(y6cVar.u, y6cVar.v, fi7Var);
                                y6cVar.e(true);
                            }
                        }
                        y6cVar.t();
                    } else if (itemId == 16908320) {
                        y6cVar.C();
                        y6cVar.t();
                    } else if (itemId == 16908322) {
                        y6cVar.G();
                        y6cVar.t();
                    } else {
                        y6cVar.e(false);
                    }
                }
                return true;
        }
    }

    @Override
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        switch (this.a) {
            case 0:
                ((t04) this.c).G();
                return ((ActionMode.Callback) this.b).onCreateActionMode(actionMode, menu);
            default:
                menu.add(0, 16908321, 0, 17039361);
                menu.add(0, 2131296504, 1, xo6.M0(2131746001, null));
                menu.add(0, 3, 2, xo6.M0(2131743402, null));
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
                ((t04) this.c).F();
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
        y6c y6cVar;
        t6c t6cVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(2131296504);
                if (findItem != null) {
                    findItem.setVisible(((y6c) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(16908321);
                if (findItem2 != null) {
                    findItem2.setVisible(((y6c) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(16908319);
                if (findItem3 != null && (t6cVar = (y6cVar = (y6c) this.c).W) != null) {
                    CharSequence r = y6cVar.r(t6cVar, false);
                    if (!((y6c) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((y6c) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        y6c y6cVar2 = (y6c) this.c;
                        if (!y6cVar2.Z && (y6cVar2.u > 0 || y6cVar2.v < r.length() - 1)) {
                            findItem3.setVisible(true);
                        } else {
                            findItem3.setVisible(false);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(16908320);
                if (findItem4 != null) {
                    findItem4.setVisible(((y6c) this.c) instanceof pz9);
                }
                MenuItem findItem5 = menu.findItem(16908322);
                if (findItem5 != null) {
                    y6c y6cVar3 = (y6c) this.c;
                    if (y6cVar3 instanceof pz9) {
                        try {
                            x6c x6cVar = y6cVar3.C;
                            if (x6cVar != null) {
                                context = x6cVar.getContext();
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
                y6c y6cVar4 = (y6c) this.c;
                if (y6cVar4.k0 != null && y6cVar4.q() != null) {
                    ggf.b(((y6c) this.c).q().toString(), new k6c(this, menu), new k6c(this, menu), false);
                } else {
                    this.b = null;
                    b(menu);
                }
                return true;
        }
    }

    public q04(t04 t04Var, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = t04Var;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}
