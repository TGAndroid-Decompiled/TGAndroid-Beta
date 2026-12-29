package defpackage;
public final class qbb {
    public rmc a;
    public dc7 b;

    public final int a() {
        rmc rmcVar = this.a;
        if (rmcVar instanceof smc) {
            return ((smc) rmcVar).forwards;
        }
        if (rmcVar instanceof tmc) {
            return ((tmc) rmcVar).forwards;
        }
        return 0;
    }

    public final int b() {
        rmc rmcVar = this.a;
        if (rmcVar instanceof smc) {
            return ((smc) rmcVar).msg_id;
        }
        if (rmcVar instanceof tmc) {
            return ((tmc) rmcVar).story_id;
        }
        return 0;
    }

    public final int c() {
        rmc rmcVar = this.a;
        if (rmcVar instanceof smc) {
            return ((smc) rmcVar).reactions;
        }
        if (rmcVar instanceof tmc) {
            return ((tmc) rmcVar).reactions;
        }
        return 0;
    }

    public final int d() {
        rmc rmcVar = this.a;
        if (rmcVar instanceof smc) {
            return ((smc) rmcVar).views;
        }
        if (rmcVar instanceof tmc) {
            return ((tmc) rmcVar).views;
        }
        return 0;
    }
}
